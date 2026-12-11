package com.example.data

import androidx.room.withTransaction
import com.example.data.backup.BackupRestoreManager
import com.example.data.backup.BhelBackupPayload
import com.example.data.cloud.CloudFullSnapshot
import com.example.data.local.BhelDatabase
import com.example.data.local.UserPreferencesRepository
import com.example.data.model.BhelSubjects
import com.example.data.model.MistakeNoteEntity
import com.example.data.model.MockTestBlueprint
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PlannerRevisionStatus
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.PracticeQuestion
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudyBlockType
import com.example.data.model.StudySessionLogEntity
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import com.example.data.model.ThemeMode
import com.example.data.model.UserPreferences
import com.example.data.planner.StudyPlannerEngine
import com.example.data.seed.BhelSeedContent
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlin.math.max
import kotlin.math.roundToInt

class BhelRepository(
    private val database: BhelDatabase,
    private val prefsRepo: UserPreferencesRepository
) {
    private val studyBlockDao = database.studyBlockDao()
    private val syllabusDao = database.syllabusTopicDao()
    private val subtopicDao = database.syllabusSubtopicDao()
    private val practiceAttemptDao = database.practiceAttemptDao()
    private val mockTestResultDao = database.mockTestResultDao()
    private val plannerTaskDao = database.plannerTaskDao()
    private val studySessionLogDao = database.studySessionLogDao()
    private val mistakeNoteDao = database.mistakeNoteDao()

    val studyBlocksFlow: Flow<List<StudyBlockEntity>> = studyBlockDao.observeAllBlocks()
    val syllabusTopicsFlow: Flow<List<SyllabusTopicEntity>> = syllabusDao.observeAllTopics()
    val syllabusSubtopicsFlow: Flow<List<SyllabusSubtopicEntity>> = subtopicDao.observeAllSubtopics()
    val practiceAttemptsFlow: Flow<List<PracticeAttemptEntity>> = practiceAttemptDao.observeAllAttempts()
    val mockTestResultsFlow: Flow<List<MockTestResultEntity>> = mockTestResultDao.observeAllResults()
    val plannerTasksFlow: Flow<List<PlannerTaskEntity>> = plannerTaskDao.observeAllTasks()
    val studySessionLogsFlow: Flow<List<StudySessionLogEntity>> = studySessionLogDao.observeAllLogs()
    val mistakeNotesFlow: Flow<List<MistakeNoteEntity>> = mistakeNoteDao.observeAllMistakes()
    val preferencesFlow: Flow<UserPreferences> = prefsRepo.preferencesFlow

    val allQuestions: List<PracticeQuestion> = BhelSeedContent.questionBank
    val mockBlueprints: List<MockTestBlueprint> = BhelSeedContent.mockTestBlueprints

    suspend fun ensureSeeded(todayEpochDay: Long) {
        if (studyBlockDao.countBlocks() == 0) {
            studyBlockDao.insertAll(BhelSeedContent.defaultStudyBlocks)
        }
        if (syllabusDao.countTopics() == 0) {
            syllabusDao.insertAll(BhelSeedContent.defaultSyllabusTopics)
        }
        if (subtopicDao.countSubtopics() == 0) {
            subtopicDao.insertAll(BhelSeedContent.defaultSyllabusSubtopics)
        }
        val prefs = prefsRepo.preferencesFlow.first()
        if (prefs.plannerStartEpochDay <= 0L) {
            prefsRepo.setPlannerStartEpochDay(todayEpochDay)
        }
        if (plannerTaskDao.countTasks() == 0) {
            val topics = syllabusDao.observeAllTopics().first()
            val subtopics = subtopicDao.observeAllSubtopics().first()
            val generated = StudyPlannerEngine.generateFullTimetable(
                topics = topics,
                subtopics = subtopics,
                dailyMinutes = prefs.dailyTargetMinutes
            )
            plannerTaskDao.insertAll(generated)
        }
    }

    suspend fun toggleStudyBlock(
        block: StudyBlockEntity,
        completed: Boolean,
        dayKey: String,
        epochDay: Long
    ) {
        studyBlockDao.setBlockCompleted(block.id, completed)
        val refId = "block_${block.id}"
        studySessionLogDao.deleteByReference(refId, "STUDY_BLOCK")
        if (completed) {
            studySessionLogDao.insertLog(
                StudySessionLogEntity(
                    dayKey = dayKey,
                    epochDay = epochDay,
                    minutesStudied = block.durationMinutes,
                    subject = block.subject,
                    topicId = block.topicId,
                    source = "STUDY_BLOCK",
                    referenceId = refId
                )
            )
        }
    }

    suspend fun toggleStudyBlockById(blockId: Int, completed: Boolean) {
        studyBlockDao.setBlockCompleted(blockId, completed)
    }

    suspend fun logManualStudySession(
        minutes: Int,
        subject: String,
        dayKey: String,
        epochDay: Long,
        source: String = "MANUAL_LOG"
    ) {
        val safeMins = minutes.coerceIn(1, 720)
        studySessionLogDao.insertLog(
            StudySessionLogEntity(
                dayKey = dayKey,
                epochDay = epochDay,
                minutesStudied = safeMins,
                subject = subject,
                source = source
            )
        )
    }

    suspend fun addCustomStudyBlock(
        timeSlot: String,
        title: String,
        subject: String,
        durationMinutes: Int,
        blockType: StudyBlockType
    ) {
        val block = StudyBlockEntity(
            timeSlot = timeSlot.ifBlank { "Custom Slot" },
            title = title.trim(),
            subject = subject.ifBlank { BhelSubjects.ELECTRICAL_ENGINEERING },
            topicId = "ee_05_machines",
            durationMinutes = durationMinutes.coerceIn(15, 240),
            blockType = blockType.name,
            isCompleted = false,
            sortOrder = 99
        )
        studyBlockDao.insertBlock(block)
    }

    suspend fun deleteStudyBlock(blockId: Int) {
        studyBlockDao.deleteBlockById(blockId)
        studySessionLogDao.deleteByReference("block_$blockId", "STUDY_BLOCK")
    }

    suspend fun resetTodayStudyPlan() {
        studyBlockDao.resetAllCompletions()
    }

    // --- Personalised Study Planner Operations ---
    // Note: Never mark any syllabus topic or planner task complete automatically.

    suspend fun togglePlannerTaskCompleted(
        task: PlannerTaskEntity,
        dayKey: String,
        epochDay: Long
    ) {
        val now = System.currentTimeMillis()
        val nextCompleted = !task.isCompleted
        plannerTaskDao.setTaskCompleted(task.id, nextCompleted, now)
        if (nextCompleted && task.revisionStatusEnum == PlannerRevisionStatus.NOT_STARTED) {
            plannerTaskDao.updateRevisionStatus(task.id, PlannerRevisionStatus.FIRST_PASS.name, now)
        }
        studySessionLogDao.deleteByReference(task.id, "PLANNER_TASK")
        if (nextCompleted) {
            studySessionLogDao.insertLog(
                StudySessionLogEntity(
                    dayKey = dayKey,
                    epochDay = epochDay,
                    minutesStudied = task.durationMinutes,
                    subject = task.subject,
                    topicId = task.topicId,
                    source = "PLANNER_TASK",
                    referenceId = task.id,
                    timestampMillis = now
                )
            )
        }
        prefsRepo.setLastTopicId(task.topicId)
    }

    suspend fun recordPlannerTaskScore(
        task: PlannerTaskEntity,
        correct: Int,
        total: Int,
        currentStudyDay: Int
    ) {
        val safeTotal = total.coerceAtLeast(1)
        val safeCorrect = correct.coerceIn(0, safeTotal)
        val now = System.currentTimeMillis()
        plannerTaskDao.updateTaskScore(task.id, safeCorrect, safeTotal, now)
        prefsRepo.setLastTopicId(task.topicId)

        val percent = ((safeCorrect.toFloat() / safeTotal.toFloat()) * 100f).roundToInt()
        if (percent < 60) {
            // Weak score (<60%): automatically schedule a weak-topic revision (never auto-completes!)
            plannerTaskDao.updateRevisionStatus(task.id, PlannerRevisionStatus.WEAK_REVISION.name, now)
            syllabusDao.updateWeakFlag(task.topicId, true)
            syllabusDao.updateRevisionFlag(task.topicId, true)
            subtopicDao.setSubtopicWeak(task.subtopicId, true, now)
            subtopicDao.setSubtopicRevisionDue(task.subtopicId, true, now)
            ensureAutoWeakRevisionForTopic(
                topicId = task.topicId,
                preferredSubtopicId = task.subtopicId,
                targetDay = max(currentStudyDay, task.dayNumber + 1)
            )
        }
    }

    suspend fun setPlannerTaskRevisionStatus(task: PlannerTaskEntity, status: PlannerRevisionStatus) {
        val now = System.currentTimeMillis()
        plannerTaskDao.updateRevisionStatus(task.id, status.name, now)
        when (status) {
            PlannerRevisionStatus.SPACED_DUE -> {
                subtopicDao.setSubtopicRevisionDue(task.subtopicId, true, now)
                recalculateTopicFromSubtopics(task.topicId, now)
            }
            PlannerRevisionStatus.WEAK_REVISION -> {
                subtopicDao.setSubtopicWeak(task.subtopicId, true, now)
                subtopicDao.setSubtopicRevisionDue(task.subtopicId, true, now)
                recalculateTopicFromSubtopics(task.topicId, now)
            }
            PlannerRevisionStatus.REVISED -> {
                subtopicDao.setSubtopicRevisionDue(task.subtopicId, false, now)
                recalculateTopicFromSubtopics(task.topicId, now)
            }
            else -> Unit
        }
    }

    suspend fun updateDailyStudyTimeAndRebalance(newDailyMinutes: Int, currentStudyDay: Int) {
        val clamped = newDailyMinutes.coerceIn(120, 720)
        prefsRepo.setDailyTargetMinutes(clamped)
        val existing = plannerTaskDao.getAllTasksSnapshot()
        val topics = syllabusDao.observeAllTopics().first()
        val subtopics = subtopicDao.observeAllSubtopics().first()
        val rebalanced = StudyPlannerEngine.rebalanceForDailyMinutes(
            existingTasks = existing,
            topics = topics,
            subtopics = subtopics,
            newDailyMinutes = clamped,
            currentStudyDay = currentStudyDay
        )
        plannerTaskDao.clearAllTasks()
        plannerTaskDao.insertAll(rebalanced)
    }

    suspend fun rescheduleMissedDays(currentStudyDay: Int) {
        val existing = plannerTaskDao.getAllTasksSnapshot()
        val updated = StudyPlannerEngine.rescheduleMissedTasks(
            existingTasks = existing,
            currentStudyDay = currentStudyDay
        )
        plannerTaskDao.clearAllTasks()
        plannerTaskDao.insertAll(updated)
    }

    suspend fun shiftSelectedDayForward(fromDayNumber: Int) {
        val existing = plannerTaskDao.getAllTasksSnapshot()
        val updated = StudyPlannerEngine.shiftUncompletedFromDayForward(
            existingTasks = existing,
            fromDayNumber = fromDayNumber
        )
        plannerTaskDao.clearAllTasks()
        plannerTaskDao.insertAll(updated)
    }

    suspend fun syncAllWeakTopicRevisions(currentStudyDay: Int) {
        val topics = syllabusDao.observeAllTopics().first()
        val subtopics = subtopicDao.observeAllSubtopics().first()
        val subtopicsByTopic = subtopics.groupBy { it.topicId }
        val existing = plannerTaskDao.getAllTasksSnapshot().toMutableList()
        val toInsert = mutableListOf<PlannerTaskEntity>()

        val weakTopics = topics.filter { t ->
            t.isWeak || subtopicsByTopic[t.id].orEmpty().any { it.isWeak }
        }
        weakTopics.forEach { topic ->
            val targetSub = subtopicsByTopic[topic.id].orEmpty().firstOrNull { it.isWeak }
                ?: subtopicsByTopic[topic.id].orEmpty().firstOrNull()
                ?: return@forEach
            val created = StudyPlannerEngine.createAutoWeakRevisionTask(
                topic = topic,
                subtopic = targetSub,
                targetDay = max(1, currentStudyDay),
                existingTasks = existing
            )
            if (created != null) {
                existing.add(created)
                toInsert.add(created)
            }
        }
        if (toInsert.isNotEmpty()) {
            plannerTaskDao.insertAll(toInsert)
        }
    }

    suspend fun ensureAutoWeakRevisionForTopic(
        topicId: String,
        preferredSubtopicId: String? = null,
        targetDay: Int
    ) {
        val topics = syllabusDao.observeAllTopics().first()
        val topic = topics.firstOrNull { it.id == topicId } ?: return
        val topicSubs = subtopicDao.getSubtopicsForTopic(topicId)
        val sub = topicSubs.firstOrNull { it.id == preferredSubtopicId }
            ?: topicSubs.firstOrNull { it.isWeak }
            ?: topicSubs.firstOrNull()
            ?: return
        val existing = plannerTaskDao.getAllTasksSnapshot()
        val created = StudyPlannerEngine.createAutoWeakRevisionTask(
            topic = topic,
            subtopic = sub,
            targetDay = max(1, targetDay),
            existingTasks = existing
        )
        if (created != null) {
            plannerTaskDao.upsertTask(created)
        }
    }

    // --- Syllabus & Subtopic Progress ---

    suspend fun toggleSubtopicCompleted(subtopic: SyllabusSubtopicEntity) {
        val now = System.currentTimeMillis()
        val nextCompleted = !subtopic.isCompleted
        subtopicDao.setSubtopicCompleted(subtopic.id, nextCompleted, now)
        if (nextCompleted && subtopic.needsRevision) {
            subtopicDao.setSubtopicRevisionDue(subtopic.id, false, now)
        }
        recalculateTopicFromSubtopics(subtopic.topicId, now)
        prefsRepo.setLastTopicId(subtopic.topicId)
    }

    suspend fun setSubtopicRevisionDue(subtopic: SyllabusSubtopicEntity, needsRevision: Boolean) {
        val now = System.currentTimeMillis()
        subtopicDao.setSubtopicRevisionDue(subtopic.id, needsRevision, now)
        recalculateTopicFromSubtopics(subtopic.topicId, now)
    }

    suspend fun markSubtopicRevised(subtopic: SyllabusSubtopicEntity) {
        val now = System.currentTimeMillis()
        subtopicDao.setSubtopicRevisionDue(subtopic.id, false, now)
        subtopicDao.setSubtopicWeak(subtopic.id, false, now)
        recalculateTopicFromSubtopics(subtopic.topicId, now, clearWeakIfNoWeakSubtopics = true)
    }

    suspend fun setSubtopicWeak(
        subtopic: SyllabusSubtopicEntity,
        isWeak: Boolean,
        currentStudyDay: Int = 1
    ) {
        val now = System.currentTimeMillis()
        subtopicDao.setSubtopicWeak(subtopic.id, isWeak, now)
        recalculateTopicFromSubtopics(
            topicId = subtopic.topicId,
            timestamp = now,
            clearWeakIfNoWeakSubtopics = !isWeak
        )
        if (isWeak) {
            ensureAutoWeakRevisionForTopic(
                topicId = subtopic.topicId,
                preferredSubtopicId = subtopic.id,
                targetDay = currentStudyDay
            )
        }
    }

    suspend fun setSubtopicBookmarked(subtopic: SyllabusSubtopicEntity, bookmarked: Boolean) {
        subtopicDao.setSubtopicBookmarked(subtopic.id, bookmarked, System.currentTimeMillis())
    }

    suspend fun saveSubtopicNotes(subtopicId: String, notes: String) {
        subtopicDao.updateSubtopicNotes(subtopicId, notes, System.currentTimeMillis())
    }

    suspend fun toggleWholeTopicCompleted(topicId: String, markCompleted: Boolean) {
        val now = System.currentTimeMillis()
        subtopicDao.setAllSubtopicsCompletedForTopic(topicId, markCompleted, now)
        syllabusDao.updateProgress(topicId, if (markCompleted) 100 else 0, now)
        if (markCompleted) {
            syllabusDao.updateRevisionFlag(topicId, false)
        }
        prefsRepo.setLastTopicId(topicId)
    }

    private suspend fun recalculateTopicFromSubtopics(
        topicId: String,
        timestamp: Long,
        clearWeakIfNoWeakSubtopics: Boolean = false
    ) {
        val list = subtopicDao.getSubtopicsForTopic(topicId)
        if (list.isEmpty()) return
        val completed = list.count { it.isCompleted }
        val pct = ((completed.toFloat() / list.size.toFloat()) * 100f).roundToInt().coerceIn(0, 100)
        syllabusDao.updateProgress(topicId, pct, timestamp)
        val anyRevDue = list.any { it.needsRevision }
        syllabusDao.updateRevisionFlag(topicId, anyRevDue)
        val anyWeak = list.any { it.isWeak }
        if (anyWeak) {
            syllabusDao.updateWeakFlag(topicId, true)
        } else if (clearWeakIfNoWeakSubtopics) {
            syllabusDao.updateWeakFlag(topicId, false)
        }
    }

    suspend fun updateTopicProgress(topicId: String, progressPercent: Int) {
        val clamped = progressPercent.coerceIn(0, 100)
        val now = System.currentTimeMillis()
        syllabusDao.updateProgress(topicId, clamped, now)
        if (clamped == 100) {
            subtopicDao.setAllSubtopicsCompletedForTopic(topicId, true, now)
            syllabusDao.updateRevisionFlag(topicId, false)
        } else if (clamped == 0) {
            subtopicDao.setAllSubtopicsCompletedForTopic(topicId, false, now)
        }
        prefsRepo.setLastTopicId(topicId)
    }

    suspend fun setTopicWeakFlag(topicId: String, isWeak: Boolean, currentStudyDay: Int = 1) {
        syllabusDao.updateWeakFlag(topicId, isWeak)
        if (isWeak) {
            ensureAutoWeakRevisionForTopic(topicId = topicId, targetDay = currentStudyDay)
        }
    }

    suspend fun setTopicRevisionFlag(topicId: String, needsRevision: Boolean) {
        syllabusDao.updateRevisionFlag(topicId, needsRevision)
    }

    suspend fun recordPracticeAttempt(
        question: PracticeQuestion,
        selectedIndex: Int,
        responseTimeSeconds: Int = 0,
        dayKey: String = "",
        source: String = "PRACTICE",
        currentStudyDay: Int = 1
    ) {
        val now = System.currentTimeMillis()
        val isCorrect = selectedIndex == question.correctIndex
        practiceAttemptDao.insertAttempt(
            PracticeAttemptEntity(
                questionId = question.id,
                topicId = question.topicId,
                subject = question.subject,
                selectedOptionIndex = selectedIndex,
                isCorrect = isCorrect,
                timestampMillis = now,
                responseTimeSeconds = responseTimeSeconds.coerceAtLeast(0),
                dayKey = dayKey,
                source = source
            )
        )
        prefsRepo.setLastTopicId(question.topicId)

        if (!isCorrect) {
            recordIncorrectQuestionInNotebook(
                question = question,
                wrongOptionIndex = selectedIndex,
                dayKey = dayKey,
                nowMillis = now
            )
            syllabusDao.updateRevisionFlag(question.topicId, true)
            syllabusDao.updateWeakFlag(question.topicId, true)
            ensureAutoWeakRevisionForTopic(topicId = question.topicId, targetDay = currentStudyDay)
        } else if (source == "MISTAKE_RETEST") {
            val existing = mistakeNoteDao.getByQuestionId(question.id)
            if (existing != null) {
                mistakeNoteDao.upsert(
                    existing.copy(
                        retestCorrectCount = existing.retestCorrectCount + 1,
                        isResolved = true,
                        lastRetestedMillis = now
                    )
                )
            }
        }
    }

    private suspend fun recordIncorrectQuestionInNotebook(
        question: PracticeQuestion,
        wrongOptionIndex: Int,
        dayKey: String,
        nowMillis: Long
    ) {
        val existing = mistakeNoteDao.getByQuestionId(question.id)
        if (existing == null) {
            mistakeNoteDao.upsert(
                MistakeNoteEntity(
                    questionId = question.id,
                    topicId = question.topicId,
                    subject = question.subject,
                    wrongCount = 1,
                    retestCorrectCount = 0,
                    lastWrongOptionIndex = wrongOptionIndex,
                    isResolved = false,
                    personalNote = "",
                    lastMistakeDayKey = dayKey,
                    lastMistakeMillis = nowMillis,
                    lastRetestedMillis = 0L
                )
            )
        } else {
            mistakeNoteDao.upsert(
                existing.copy(
                    wrongCount = existing.wrongCount + 1,
                    lastWrongOptionIndex = wrongOptionIndex,
                    isResolved = false,
                    lastMistakeDayKey = dayKey,
                    lastMistakeMillis = nowMillis
                )
            )
        }
    }

    suspend fun saveMistakePersonalNote(questionId: String, note: String) {
        mistakeNoteDao.updatePersonalNote(questionId, note.trim())
    }

    /**
     * Persists a submitted mock exam result idempotently.
     * Returns false if an entry with the same attemptKey already exists (preventing duplicate submissions).
     */
    suspend fun saveMockTestResult(
        result: MockTestResultEntity,
        questions: List<PracticeQuestion>,
        answers: Map<String, Int>,
        questionTimesSeconds: Map<String, Int>,
        wrongTopicIds: Set<String>,
        epochDay: Long,
        currentStudyDay: Int = 1
    ): Boolean {
        val now = System.currentTimeMillis()
        val inserted = database.withTransaction {
            if (result.attemptKey.isNotBlank() && mockTestResultDao.countByAttemptKey(result.attemptKey) > 0) {
                return@withTransaction false
            }
            mockTestResultDao.insertResult(result)

            // Log real elapsed mock test time into study_session_logs
            val elapsedMinutes = max(1, (result.durationSeconds / 60f).roundToInt())
            val logRefId = if (result.attemptKey.isNotBlank()) "mock_${result.attemptKey}" else "mock_${result.testId}_$now"
            studySessionLogDao.deleteByReference(logRefId, "MOCK_TEST")
            studySessionLogDao.insertLog(
                StudySessionLogEntity(
                    dayKey = result.dayKey,
                    epochDay = epochDay,
                    minutesStudied = elapsedMinutes,
                    subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                    source = "MOCK_TEST",
                    referenceId = logRefId,
                    timestampMillis = now
                )
            )

            // Persist per-question attempts (with real response time) and populate Mistake Notebook
            val mockAttempts = mutableListOf<PracticeAttemptEntity>()
            questions.forEach { q ->
                val picked = answers[q.id] ?: return@forEach
                val isCorrect = picked == q.correctIndex
                val respSec = questionTimesSeconds[q.id] ?: 0
                mockAttempts.add(
                    PracticeAttemptEntity(
                        questionId = q.id,
                        topicId = q.topicId,
                        subject = q.subject,
                        selectedOptionIndex = picked,
                        isCorrect = isCorrect,
                        timestampMillis = now,
                        responseTimeSeconds = respSec,
                        dayKey = result.dayKey,
                        source = "MOCK"
                    )
                )
                if (!isCorrect) {
                    recordIncorrectQuestionInNotebook(
                        question = q,
                        wrongOptionIndex = picked,
                        dayKey = result.dayKey,
                        nowMillis = now
                    )
                }
            }
            if (mockAttempts.isNotEmpty()) {
                practiceAttemptDao.insertAttempts(mockAttempts)
            }
            true
        }

        if (!inserted) return false

        wrongTopicIds.forEach { topicId ->
            syllabusDao.updateRevisionFlag(topicId, true)
            syllabusDao.updateWeakFlag(topicId, true)
            ensureAutoWeakRevisionForTopic(topicId = topicId, targetDay = currentStudyDay)
        }
        return true
    }

    suspend fun setThemeMode(mode: ThemeMode) = prefsRepo.setThemeMode(mode)

    suspend fun setCandidateName(name: String) = prefsRepo.setCandidateName(name)

    suspend fun setTargetExamEpochDay(epochDay: Long) = prefsRepo.setTargetExamEpochDay(epochDay)

    suspend fun setDailyTargetMinutes(minutes: Int) = prefsRepo.setDailyTargetMinutes(minutes)

    suspend fun setLastTopicId(topicId: String) = prefsRepo.setLastTopicId(topicId)

    suspend fun setLastSyncedEpochMillis(millis: Long) = prefsRepo.setLastSyncedEpochMillis(millis)

    // --- Stage 7 Backup, Restore & Offline-First Cloud Sync Snapshots ---

    suspend fun getLocalSnapshotForCloud(): LocalSyncSnapshot {
        return LocalSyncSnapshot(
            preferences = prefsRepo.preferencesFlow.first(),
            subtopics = subtopicDao.getAllSubtopicsSnapshot(),
            plannerTasks = plannerTaskDao.getAllTasksSnapshot(),
            mockResults = mockTestResultDao.getAllResultsSnapshot(),
            mistakeNotes = mistakeNoteDao.getAllMistakesSnapshot(),
            studyLogs = studySessionLogDao.getAllLogsSnapshot()
        )
    }

    suspend fun exportBackupPayload(): BhelBackupPayload {
        return BackupRestoreManager.buildPayload(
            preferences = prefsRepo.preferencesFlow.first(),
            topics = syllabusDao.getAllTopicsSnapshot(),
            subtopics = subtopicDao.getAllSubtopicsSnapshot(),
            studyBlocks = studyBlockDao.getAllBlocksSnapshot(),
            plannerTasks = plannerTaskDao.getAllTasksSnapshot(),
            practiceAttempts = practiceAttemptDao.getAllAttemptsSnapshot(),
            mockResults = mockTestResultDao.getAllResultsSnapshot(),
            studyLogs = studySessionLogDao.getAllLogsSnapshot(),
            mistakeNotes = mistakeNoteDao.getAllMistakesSnapshot()
        )
    }

    suspend fun restoreBackupPayload(payload: BhelBackupPayload, todayEpochDay: Long) {
        ensureSeeded(todayEpochDay)
        val now = System.currentTimeMillis()
        database.withTransaction {
            // Reset and restore subtopic progress while keeping official 169-subtopic catalog intact
            subtopicDao.resetAllSubtopicProgress()
            val validSubtopicIds = subtopicDao.getAllSubtopicsSnapshot().map { it.id }.toSet()
            payload.subtopicProgress.forEach { sp ->
                if (sp.id in validSubtopicIds) {
                    subtopicDao.updateSubtopicState(
                        subtopicId = sp.id,
                        completed = sp.isCompleted,
                        needsRevision = sp.needsRevision,
                        isWeak = sp.isWeak,
                        bookmarked = sp.isBookmarked,
                        notes = sp.personalNotes,
                        timestamp = sp.lastUpdatedMillis
                    )
                }
            }

            // Recalculate every topic from restored subtopics and apply explicit topic flags
            val allTopics = syllabusDao.getAllTopicsSnapshot()
            val topicBackupById = payload.topicProgress.associateBy { it.id }
            allTopics.forEach { topic ->
                syllabusDao.updateWeakFlag(topic.id, false)
                syllabusDao.updateRevisionFlag(topic.id, false)
                recalculateTopicFromSubtopics(topic.id, now)
                val tb = topicBackupById[topic.id]
                if (tb != null) {
                    if (tb.isWeak) syllabusDao.updateWeakFlag(topic.id, true)
                    if (tb.needsRevision) syllabusDao.updateRevisionFlag(topic.id, true)
                }
            }

            // Restore study blocks if present
            if (payload.studyBlocks.isNotEmpty()) {
                studyBlockDao.clearAllBlocks()
                studyBlockDao.insertAll(payload.studyBlocks.map { it.copy(id = 0) })
            }

            // Restore planner tasks if present
            if (payload.plannerTasks.isNotEmpty()) {
                plannerTaskDao.clearAllTasks()
                plannerTaskDao.insertAll(payload.plannerTasks)
            }

            // Restore practice attempts, mock results, logs, and mistakes
            practiceAttemptDao.clearAllAttempts()
            if (payload.practiceAttempts.isNotEmpty()) {
                practiceAttemptDao.insertAttempts(payload.practiceAttempts.map { it.copy(id = 0) })
            }

            mockTestResultDao.clearAllResults()
            if (payload.mockTestResults.isNotEmpty()) {
                mockTestResultDao.insertResults(payload.mockTestResults.map { it.copy(id = 0) })
            }

            studySessionLogDao.clearAllLogs()
            if (payload.studySessionLogs.isNotEmpty()) {
                studySessionLogDao.insertLogs(payload.studySessionLogs.map { it.copy(id = 0) })
            }

            mistakeNoteDao.clearAllMistakes()
            if (payload.mistakeNotes.isNotEmpty()) {
                mistakeNoteDao.insertAll(payload.mistakeNotes)
            }
        }
        prefsRepo.restorePreferences(payload.preferences)
    }

    /**
     * Merges a cloud snapshot into local Room storage using conflict-safe rules:
     * - Newer clientUpdatedAt wins for subtopics & planner tasks
     * - Immutable mock test results & study logs are unioned without duplicates
     * - Mistake notes take higher mistake/retest counters and preserve personal notes
     * Returns number of merged/updated local records.
     */
    suspend fun mergeCloudSnapshot(snapshot: CloudFullSnapshot): Int {
        var mergedCount = 0
        val now = System.currentTimeMillis()
        val localPrefs = prefsRepo.preferencesFlow.first()

        // 1. Merge profile preferences if cloud profile is newer than local last sync
        snapshot.profile?.let { cloudProfile ->
            if (cloudProfile.lastSyncedEpochMillis > localPrefs.lastSyncedEpochMillis) {
                prefsRepo.restorePreferences(
                    localPrefs.copy(
                        candidateName = cloudProfile.candidateName.ifBlank { localPrefs.candidateName },
                        themeMode = ThemeMode.fromKey(cloudProfile.themeMode),
                        targetExamEpochDay = cloudProfile.targetExamEpochDay.coerceIn(19000L, 30000L),
                        dailyTargetMinutes = cloudProfile.dailyTargetMinutes.toInt().coerceIn(120, 720),
                        lastTopicId = cloudProfile.lastTopicId.ifBlank { localPrefs.lastTopicId },
                        plannerStartEpochDay = if (cloudProfile.plannerStartEpochDay > 0L) {
                            cloudProfile.plannerStartEpochDay
                        } else localPrefs.plannerStartEpochDay
                    )
                )
                mergedCount++
            }
        }

        database.withTransaction {
            // 2. Merge subtopic progress (newer timestamp wins)
            val localSubsById = subtopicDao.getAllSubtopicsSnapshot().associateBy { it.id }
            val touchedTopics = mutableSetOf<String>()
            snapshot.subtopics.forEach { cloudSub ->
                val local = localSubsById[cloudSub.id] ?: return@forEach
                if (cloudSub.clientUpdatedAt > local.lastUpdatedMillis) {
                    subtopicDao.updateSubtopicState(
                        subtopicId = local.id,
                        completed = cloudSub.completed,
                        needsRevision = cloudSub.needsRevision,
                        isWeak = cloudSub.weak,
                        bookmarked = cloudSub.bookmarked,
                        notes = cloudSub.personalNotes,
                        timestamp = cloudSub.clientUpdatedAt
                    )
                    touchedTopics.add(local.topicId)
                    mergedCount++
                }
            }
            touchedTopics.forEach { topicId ->
                recalculateTopicFromSubtopics(topicId, now)
            }

            // 3. Merge planner tasks (newer timestamp wins; insert missing weak-revision tasks)
            val localTasksById = plannerTaskDao.getAllTasksSnapshot().associateBy { it.id }
            snapshot.plannerTasks.forEach { cloudTask ->
                val local = localTasksById[cloudTask.id]
                if (local == null || cloudTask.clientUpdatedAt > local.lastUpdatedMillis) {
                    plannerTaskDao.upsertTask(
                        PlannerTaskEntity(
                            id = cloudTask.id,
                            dayNumber = cloudTask.dayNumber.toInt().coerceIn(1, 500),
                            sortOrder = cloudTask.sortOrder.toInt().coerceIn(0, 200),
                            subject = cloudTask.subject,
                            topicId = cloudTask.topicId,
                            topicTitle = cloudTask.topicTitle,
                            subtopicId = cloudTask.subtopicId,
                            subtopicTitle = cloudTask.subtopicTitle,
                            durationMinutes = cloudTask.durationMinutes.toInt().coerceIn(5, 360),
                            taskType = cloudTask.taskType,
                            spacedLabel = cloudTask.spacedLabel,
                            isCompleted = cloudTask.completed,
                            testScoreCorrect = cloudTask.testScoreCorrect?.toInt(),
                            testScoreTotal = cloudTask.testScoreTotal?.toInt(),
                            revisionStatus = cloudTask.revisionStatus,
                            isRescheduled = cloudTask.rescheduled,
                            lastUpdatedMillis = cloudTask.clientUpdatedAt
                        )
                    )
                    mergedCount++
                }
            }

            // 4. Union immutable mock test results (idempotent by attemptKey)
            val existingLocalKeys = mockTestResultDao.getAllResultsSnapshot()
                .map { it.attemptKey.ifBlank { "legacy_${it.testId}_${it.timestampMillis}" } }
                .toSet()
            snapshot.mockResults.forEach { cm ->
                if (cm.id.isBlank() || cm.id in existingLocalKeys) return@forEach
                mockTestResultDao.insertResult(
                    MockTestResultEntity(
                        id = 0,
                        attemptKey = cm.id,
                        testId = cm.testId,
                        testTitle = cm.testTitle,
                        totalQuestions = cm.totalQuestions.toInt().coerceIn(1, 250),
                        correctCount = cm.correctCount.toInt().coerceIn(0, 250),
                        wrongCount = cm.wrongCount.toInt().coerceIn(0, 250),
                        unattemptedCount = cm.unattemptedCount.toInt().coerceIn(0, 250),
                        netScore = cm.netScore.toFloat(),
                        maxScore = cm.maxScore.toFloat(),
                        accuracyPercent = cm.accuracyPercent.toInt().coerceIn(0, 100),
                        durationSeconds = cm.durationSeconds.toInt().coerceAtLeast(0),
                        dayKey = cm.dayKey,
                        timestampMillis = cm.clientTimestampMillis,
                        negativeMarksDeducted = cm.negativeMarksDeducted.toFloat(),
                        questionIdsSerialized = cm.questionIdsSerialized,
                        answersSerialized = cm.answersSerialized,
                        markedForReviewSerialized = cm.markedForReviewSerialized,
                        autoSubmitted = cm.autoSubmitted
                    )
                )
                mergedCount++
            }

            // 5. Merge mistake notebook entries
            val localMistakesById = mistakeNoteDao.getAllMistakesSnapshot().associateBy { it.questionId }
            snapshot.mistakeNotes.forEach { cm ->
                val local = localMistakesById[cm.id]
                if (local == null) {
                    mistakeNoteDao.upsert(
                        MistakeNoteEntity(
                            questionId = cm.id,
                            topicId = cm.topicId,
                            subject = cm.subject,
                            wrongCount = cm.wrongCount.toInt().coerceAtLeast(1),
                            retestCorrectCount = cm.retestCorrectCount.toInt().coerceAtLeast(0),
                            lastWrongOptionIndex = cm.lastWrongOptionIndex.toInt().coerceIn(0, 10),
                            isResolved = cm.resolved,
                            personalNote = cm.personalNote,
                            lastMistakeDayKey = cm.lastMistakeDayKey,
                            lastMistakeMillis = cm.lastMistakeMillis,
                            lastRetestedMillis = cm.lastRetestedMillis
                        )
                    )
                    mergedCount++
                } else {
                    val cloudNewer = max(cm.lastMistakeMillis, cm.lastRetestedMillis) >
                        max(local.lastMistakeMillis, local.lastRetestedMillis)
                    if (cloudNewer || (local.personalNote.isBlank() && cm.personalNote.isNotBlank())) {
                        mistakeNoteDao.upsert(
                            local.copy(
                                wrongCount = max(local.wrongCount, cm.wrongCount.toInt()),
                                retestCorrectCount = max(local.retestCorrectCount, cm.retestCorrectCount.toInt()),
                                isResolved = if (cloudNewer) cm.resolved else local.isResolved,
                                personalNote = if (cloudNewer && cm.personalNote.isNotBlank()) cm.personalNote else local.personalNote.ifBlank { cm.personalNote },
                                lastMistakeDayKey = if (cloudNewer) cm.lastMistakeDayKey else local.lastMistakeDayKey,
                                lastMistakeMillis = max(local.lastMistakeMillis, cm.lastMistakeMillis),
                                lastRetestedMillis = max(local.lastRetestedMillis, cm.lastRetestedMillis)
                            )
                        )
                        mergedCount++
                    }
                }
            }

            // 6. Union study session logs (deduplicated by epochDay + source + timestamp)
            val localLogKeys = studySessionLogDao.getAllLogsSnapshot()
                .map { "${it.epochDay}_${it.source}_${it.timestampMillis}" }
                .toSet()
            snapshot.studyLogs.forEach { cl ->
                val key = "${cl.epochDay}_${cl.source}_${cl.clientTimestampMillis}"
                if (key !in localLogKeys) {
                    studySessionLogDao.insertLog(
                        StudySessionLogEntity(
                            id = 0,
                            dayKey = cl.dayKey,
                            epochDay = cl.epochDay,
                            minutesStudied = cl.minutesStudied.toInt().coerceIn(1, 720),
                            subject = cl.subject,
                            topicId = cl.topicId,
                            source = cl.source,
                            referenceId = cl.referenceId,
                            timestampMillis = cl.clientTimestampMillis
                        )
                    )
                    mergedCount++
                }
            }
        }

        return mergedCount
    }

    suspend fun resetAllUserProgress(todayEpochDay: Long) {
        studyBlockDao.resetAllCompletions()
        syllabusDao.resetAllProgress()
        subtopicDao.resetAllSubtopicProgress()
        practiceAttemptDao.clearAllAttempts()
        mockTestResultDao.clearAllResults()
        studySessionLogDao.clearAllLogs()
        mistakeNoteDao.clearAllMistakes()
        prefsRepo.setPlannerStartEpochDay(todayEpochDay)
        prefsRepo.setLastTopicId("ee_01_basic_ee")
        val prefs = prefsRepo.preferencesFlow.first()
        val topics = syllabusDao.observeAllTopics().first()
        val subtopics = subtopicDao.observeAllSubtopics().first()
        val fresh = StudyPlannerEngine.generateFullTimetable(
            topics = topics,
            subtopics = subtopics,
            dailyMinutes = prefs.dailyTargetMinutes
        )
        plannerTaskDao.clearAllTasks()
        plannerTaskDao.insertAll(fresh)
    }
}

data class LocalSyncSnapshot(
    val preferences: UserPreferences,
    val subtopics: List<SyllabusSubtopicEntity>,
    val plannerTasks: List<PlannerTaskEntity>,
    val mockResults: List<MockTestResultEntity>,
    val mistakeNotes: List<MistakeNoteEntity>,
    val studyLogs: List<StudySessionLogEntity>
)
