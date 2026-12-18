package com.example.data

import androidx.room.withTransaction
import com.example.data.backup.BackupRestoreManager
import com.example.data.backup.BhelBackupPayload
import com.example.data.cloud.CloudFullSnapshot
import com.example.data.exam.TopicTestPapersRepository
import com.example.data.local.BhelDatabase
import com.example.data.local.UserPreferencesRepository
import com.example.data.mastery.TopicMasteryEngine
import com.example.data.mastery.UniqueTestEvaluation
import com.example.data.model.AiTeacherMasteryRules
import com.example.data.model.AiTeacherProgressEntity
import com.example.data.model.AiWeakConceptEntity
import com.example.data.model.BhelSubjects
import com.example.data.model.CurrentAffairsEntity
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
import com.example.data.previouspaper.OfficialPaper2025Repository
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
    private val aiTeacherProgressDao = database.aiTeacherProgressDao()
    private val aiWeakConceptDao = database.aiWeakConceptDao()
    private val currentAffairsDao = database.currentAffairsDao()

    val studyBlocksFlow: Flow<List<StudyBlockEntity>> = studyBlockDao.observeAllBlocks()
    val syllabusTopicsFlow: Flow<List<SyllabusTopicEntity>> = syllabusDao.observeAllTopics()
    val syllabusSubtopicsFlow: Flow<List<SyllabusSubtopicEntity>> = subtopicDao.observeAllSubtopics()
    val practiceAttemptsFlow: Flow<List<PracticeAttemptEntity>> = practiceAttemptDao.observeAllAttempts()
    val mockTestResultsFlow: Flow<List<MockTestResultEntity>> = mockTestResultDao.observeAllResults()
    val plannerTasksFlow: Flow<List<PlannerTaskEntity>> = plannerTaskDao.observeAllTasks()
    val studySessionLogsFlow: Flow<List<StudySessionLogEntity>> = studySessionLogDao.observeAllLogs()
    val mistakeNotesFlow: Flow<List<MistakeNoteEntity>> = mistakeNoteDao.observeAllMistakes()
    val aiTeacherProgressFlow: Flow<List<AiTeacherProgressEntity>> = aiTeacherProgressDao.observeAllProgress()
    val aiWeakConceptsFlow: Flow<List<AiWeakConceptEntity>> = aiWeakConceptDao.observeAllWeakConcepts()
    val currentAffairsFlow: Flow<List<CurrentAffairsEntity>> = currentAffairsDao.observeAll()
    val preferencesFlow: Flow<UserPreferences> = prefsRepo.preferencesFlow

    val allQuestions: List<PracticeQuestion> = BhelSeedContent.questionBank
    val allCombinedQuestionsForLookup: List<PracticeQuestion> by lazy {
        BhelSeedContent.questionBank +
            OfficialPaper2025Repository.practiceQuestionsForMock +
            TopicTestPapersRepository.allQuestions
    }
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
        if (currentAffairsDao.count() == 0) {
            currentAffairsDao.insertAll(defaultDatedCurrentAffairs)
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

    suspend fun setExamConfiguration(
        durationMinutes: Int,
        positiveMark: Float,
        negativeMark: Float,
        dailyQuestionTarget: Int
    ) = prefsRepo.setExamConfiguration(
        durationMinutes = durationMinutes,
        positiveMark = positiveMark,
        negativeMark = negativeMark,
        dailyQuestionTarget = dailyQuestionTarget
    )

    suspend fun upsertCurrentAffair(
        title: String,
        summary: String,
        category: String,
        dateLabel: String,
        sourceTag: String
    ) {
        val cleanTitle = title.trim()
        val cleanSummary = summary.trim()
        if (cleanTitle.isBlank() || cleanSummary.isBlank()) return
        val fullSummary = if (sourceTag.isNotBlank()) {
            "$cleanSummary\nSource: ${sourceTag.trim()}"
        } else {
            cleanSummary
        }
        val now = System.currentTimeMillis()
        currentAffairsDao.upsert(
            CurrentAffairsEntity(
                id = "ca_user_$now",
                dateLabel = dateLabel.ifBlank { "Updated Note" },
                category = category.ifBlank { "National & PSU" },
                headline = cleanTitle.take(160),
                summary = fullSummary.take(1200),
                isUserAdded = true,
                updatedAtMillis = now
            )
        )
    }

    suspend fun deleteCurrentAffair(id: String) {
        currentAffairsDao.deleteById(id)
    }

    suspend fun flagSubtopicRevisionFromLesson(
        subtopicId: String,
        topicId: String,
        currentStudyDay: Int
    ) {
        val now = System.currentTimeMillis()
        subtopicDao.setSubtopicRevisionDue(subtopicId, true, now)
        subtopicDao.setSubtopicWeak(subtopicId, true, now)
        recalculateTopicFromSubtopics(topicId, now)
        ensureAutoWeakRevisionForTopic(
            topicId = topicId,
            preferredSubtopicId = subtopicId,
            targetDay = currentStudyDay
        )
    }

    companion object {
        private val defaultDatedCurrentAffairs: List<CurrentAffairsEntity> = listOf(
            CurrentAffairsEntity(
                id = "ca_seed_1",
                dateLabel = "Notification · 2026–27",
                category = "BHEL & PSU",
                headline = "BHEL ST 2027 Recruitment (Advt. No. 03/2026) Key Facts",
                summary = "Electrical Engineering vacancies: 30 (out of 300 Engineering ST posts). Tentative CBT date: 27 Jan 2027. Minimum qualifying cut-off: 40% (UR/EWS), 30% (SC/ST/OBC-NCL); DV shortlisting ratio 1:3. BHEL operates under the Ministry of Heavy Industries (Maharatna PSU, est. 1964, 15 manufacturing units).\nSource: Official Advt. 03/2026 (Verify latest corrigendum)",
                isUserAdded = false
            ),
            CurrentAffairsEntity(
                id = "ca_seed_2",
                dateLabel = "Reference · 2026",
                category = "Power & Energy",
                headline = "Indian Power Sector & Grid-India Essentials",
                summary = "India operates a single synchronized 50 Hz national grid ('One Nation, One Grid, One Frequency') overseen by Grid-India (formerly POSOCO) and PGCIL (CTU). Key PSUs: NTPC (Thermal/Power), NHPC (Hydro), NPCIL (Nuclear), PGCIL (EHV Transmission), BHEL (Heavy Electrical Equipment).\nSource: Ministry of Power / Static + Current Baseline",
                isUserAdded = false
            ),
            CurrentAffairsEntity(
                id = "ca_seed_3",
                dateLabel = "Benchmark · 2025–26",
                category = "Polity & Governance",
                headline = "Constitution & Polity High-Frequency Articles (Observed in 2025 Paper)",
                summary = "2025 Shift 1 GK tested Indian polity & legal landmarks (Art. 14–32 Fundamental Rights, Art. 44 UCC, Art. 324 Election Commission, Art. 280 Finance Commission, 42nd & 73rd/74th Amendments). Revise constitutional bodies, Parliament sessions, and recent major Acts.\nSource: Aligned to 11 Apr 2025 Shift 1 GK Pattern",
                isUserAdded = false
            ),
            CurrentAffairsEntity(
                id = "ca_seed_4",
                dateLabel = "Reference · 2026",
                category = "Science & Space",
                headline = "Science, Space (ISRO) & Defence Milestones",
                summary = "Track latest ISRO launches (Gaganyaan, Aditya-L1, Chandrayaan-3, SSLV/LVM3), DRDO indigenous systems, and Nobel Prizes in Physics/Chemistry/Medicine. Add your own monthly dated updates here using '+ Add Current Affair Note' as the 2027 exam approaches.\nSource: ISRO / DRDO — Keep updated 6 months pre-exam",
                isUserAdded = false
            ),
            CurrentAffairsEntity(
                id = "ca_seed_5",
                dateLabel = "Reference · 2026",
                category = "Economy & Schemes",
                headline = "Major National Schemes, Economy & RBI Indicators",
                summary = "Revise PM-Surya Ghar Muft Bijli Yojana (rooftop solar), Revamped Distribution Sector Scheme (RDSS), National Green Hydrogen Mission, Union Budget capital expenditure focus, and RBI monetary policy tools (Repo, Reverse Repo, CRR, SLR).\nSource: PIB / Union Budget — Add latest 2026–27 updates",
                isUserAdded = false
            ),
            CurrentAffairsEntity(
                id = "ca_seed_6",
                dateLabel = "Static + Current · 2026",
                category = "Sports & Awards",
                headline = "Sports Trophies, Awards & International Headquarters",
                summary = "Core quick-recall bank: Thomas/Uber Cup (Badminton), Santosh/Durand Cup (Football), Davis Cup (Tennis), Ranji/Deodhar Trophy (Cricket). HQ: UN (New York), WHO/WTO/ILO (Geneva), UNESCO (Paris), ICJ (The Hague), IAEA (Vienna).\nSource: Standard PSU GK Checklist",
                isUserAdded = false
            )
        )
    }

    // --- Personal AI Teacher Persistence (Offline-First + Weak Concept Integration) ---

    suspend fun saveAiTeacherStepProgress(
        subtopic: SyllabusSubtopicEntity,
        stepNumber: Int,
        markStepCompleted: Boolean,
        dayKey: String,
        epochDay: Long,
        studyMinutesToLog: Int = 0
    ): AiTeacherProgressEntity {
        val now = System.currentTimeMillis()
        val safeStep = stepNumber.coerceIn(1, AiTeacherMasteryRules.TOTAL_STEPS)
        val existing = aiTeacherProgressDao.getBySubtopicId(subtopic.id)
        val updatedCsv = if (markStepCompleted) {
            AiTeacherMasteryRules.addCompletedStep(existing?.completedStepsCsv.orEmpty(), safeStep)
        } else {
            existing?.completedStepsCsv.orEmpty()
        }
        val parsedSteps = AiTeacherMasteryRules.parseCompletedSteps(updatedCsv)
        val lessonNowDone = (existing?.lessonCompleted == true) ||
            (markStepCompleted && safeStep == 8) ||
            (parsedSteps.count { it in 1..8 } >= 8)
        val updated = (existing ?: AiTeacherProgressEntity(
            subtopicId = subtopic.id,
            topicId = subtopic.topicId,
            subject = subtopic.subject
        )).copy(
            currentStep = safeStep,
            completedStepsCsv = updatedCsv,
            lessonCompleted = lessonNowDone,
            lastStudiedMillis = now
        )
        aiTeacherProgressDao.upsert(updated)
        prefsRepo.setLastTopicId(subtopic.topicId)
        if (studyMinutesToLog > 0) {
            studySessionLogDao.insertLog(
                StudySessionLogEntity(
                    dayKey = dayKey,
                    epochDay = epochDay,
                    minutesStudied = studyMinutesToLog.coerceIn(1, 120),
                    subject = subtopic.subject,
                    topicId = subtopic.topicId,
                    source = "AI_TEACHER",
                    referenceId = "ai_${subtopic.id}_s$safeStep",
                    timestampMillis = now
                )
            )
        }
        return updated
    }

    suspend fun recordAiQuizQuestionOutcome(
        subtopic: SyllabusSubtopicEntity,
        isExamLevel: Boolean,
        isCorrect: Boolean,
        questionIndex: Int,
        conceptTitle: String,
        mistakeSummary: String,
        remedialTip: String,
        currentStudyDay: Int
    ): AiTeacherProgressEntity {
        val now = System.currentTimeMillis()
        val existing = aiTeacherProgressDao.getBySubtopicId(subtopic.id) ?: AiTeacherProgressEntity(
            subtopicId = subtopic.id,
            topicId = subtopic.topicId,
            subject = subtopic.subject
        )
        val stepNum = if (isExamLevel) 10 else 9
        val nextAttempted = (questionIndex + 1).coerceIn(1, AiTeacherMasteryRules.QUESTIONS_PER_QUIZ_STEP)
        val nextEasyAttempted = if (!isExamLevel) max(existing.easyAttemptedCount, nextAttempted) else existing.easyAttemptedCount
        val nextEasyCorrect = if (!isExamLevel && isCorrect) (existing.easyCorrectCount + 1).coerceAtMost(5) else existing.easyCorrectCount
        val nextExamAttempted = if (isExamLevel) max(existing.examAttemptedCount, nextAttempted) else existing.examAttemptedCount
        val nextExamCorrect = if (isExamLevel && isCorrect) (existing.examCorrectCount + 1).coerceAtMost(5) else existing.examCorrectCount
        val nextWrongCount = if (!isCorrect) existing.wrongAnswerCount + 1 else existing.wrongAnswerCount
        val completedCsv = if (nextAttempted >= AiTeacherMasteryRules.QUESTIONS_PER_QUIZ_STEP) {
            AiTeacherMasteryRules.addCompletedStep(existing.completedStepsCsv, stepNum)
        } else {
            existing.completedStepsCsv
        }

        // Never mark mastered automatically; any wrong answer immediately clears mastered status.
        val updated = existing.copy(
            currentStep = stepNum,
            completedStepsCsv = completedCsv,
            easyAttemptedCount = nextEasyAttempted,
            easyCorrectCount = nextEasyCorrect,
            examAttemptedCount = nextExamAttempted,
            examCorrectCount = nextExamCorrect,
            wrongAnswerCount = nextWrongCount,
            isMastered = if (!isCorrect) false else existing.isMastered,
            understandingConfirmed = if (!isCorrect) false else existing.understandingConfirmed,
            lastStudiedMillis = now
        )
        aiTeacherProgressDao.upsert(updated)

        if (!isCorrect) {
            val cleanConcept = conceptTitle.trim().ifBlank { subtopic.title }.take(160)
            val weakId = AiTeacherMasteryRules.buildWeakConceptId(subtopic.id, cleanConcept)
            val existingWeak = aiWeakConceptDao.getById(weakId)
            aiWeakConceptDao.upsert(
                AiWeakConceptEntity(
                    id = weakId,
                    subtopicId = subtopic.id,
                    topicId = subtopic.topicId,
                    subject = subtopic.subject,
                    conceptTitle = cleanConcept,
                    mistakeSummary = mistakeSummary.trim().take(1000),
                    remedialTip = remedialTip.trim().take(1500),
                    mistakeCount = (existingWeak?.mistakeCount ?: 0) + 1,
                    isResolved = false,
                    lastUpdatedMillis = now
                )
            )
            // Surface weak concept in existing syllabus + planner revision system (never auto-completes!)
            subtopicDao.setSubtopicWeak(subtopic.id, true, now)
            subtopicDao.setSubtopicRevisionDue(subtopic.id, true, now)
            recalculateTopicFromSubtopics(subtopic.topicId, now)
            ensureAutoWeakRevisionForTopic(
                topicId = subtopic.topicId,
                preferredSubtopicId = subtopic.id,
                targetDay = currentStudyDay
            )
        }
        return updated
    }

    suspend fun recordAiRemedialResolved(
        subtopic: SyllabusSubtopicEntity,
        weakConceptTitle: String,
        remedialTip: String
    ): AiTeacherProgressEntity {
        val now = System.currentTimeMillis()
        val cleanConcept = weakConceptTitle.trim().ifBlank { subtopic.title }.take(160)
        val weakId = AiTeacherMasteryRules.buildWeakConceptId(subtopic.id, cleanConcept)
        val existingWeak = aiWeakConceptDao.getById(weakId)
        if (existingWeak != null) {
            aiWeakConceptDao.upsert(
                existingWeak.copy(
                    remedialTip = remedialTip.trim().ifBlank { existingWeak.remedialTip }.take(1500),
                    isResolved = true,
                    lastUpdatedMillis = now
                )
            )
        }
        val existingProg = aiTeacherProgressDao.getBySubtopicId(subtopic.id) ?: AiTeacherProgressEntity(
            subtopicId = subtopic.id,
            topicId = subtopic.topicId,
            subject = subtopic.subject
        )
        val updated = existingProg.copy(
            remedialSolvedCount = existingProg.remedialSolvedCount + 1,
            lastStudiedMillis = now
        )
        aiTeacherProgressDao.upsert(updated)
        return updated
    }

    suspend fun resetAiQuizProgressForRetake(subtopic: SyllabusSubtopicEntity, isExamLevel: Boolean) {
        val now = System.currentTimeMillis()
        val existing = aiTeacherProgressDao.getBySubtopicId(subtopic.id) ?: return
        val updated = if (isExamLevel) {
            existing.copy(examCorrectCount = 0, examAttemptedCount = 0, lastStudiedMillis = now)
        } else {
            existing.copy(easyCorrectCount = 0, easyAttemptedCount = 0, lastStudiedMillis = now)
        }
        aiTeacherProgressDao.upsert(updated)
    }

    /**
     * Evaluates a completed Concept Test (Step 9) or Mastery Test (Step 10) strictly on
     * NON-REPEATED questions using TopicMasteryEngine.evaluateUniqueTest().
     *
     * - Repeated identical questions are excluded from mastery calculation.
     * - Passing requires >= 80% on at least 4 unique fresh questions.
     * - On failure (< 80%): identifies weak concept(s), flags Revision Due + needsReteachBeforeRetest.
     * - On pass (>= 80% in Mastery Test after Lesson + Concept Test): schedules spaced retention review.
     */
    suspend fun finalizeAiMasteryTestAttempt(
        subtopic: SyllabusSubtopicEntity,
        isMasteryTest: Boolean,
        questionOutcomes: List<Triple<String, String, Boolean>>, // Triple(questionText, conceptTag, isCorrect)
        currentStudyDay: Int
    ): Pair<UniqueTestEvaluation, AiTeacherProgressEntity> {
        val now = System.currentTimeMillis()
        val existing = aiTeacherProgressDao.getBySubtopicId(subtopic.id) ?: AiTeacherProgressEntity(
            subtopicId = subtopic.id,
            topicId = subtopic.topicId,
            subject = subtopic.subject
        )

        val previouslySeen = TopicMasteryEngine.parseHashSet(existing.seenQuestionHashesCsv)
        val evaluation = TopicMasteryEngine.evaluateUniqueTest(
            questionTextsAndTags = questionOutcomes,
            previouslySeenHashes = previouslySeen,
            passThresholdPercent = if (isMasteryTest) {
                TopicMasteryEngine.MASTERY_TEST_PASS_PERCENT
            } else {
                TopicMasteryEngine.CONCEPT_TEST_PASS_PERCENT
            }
        )

        val updatedHashesCsv = TopicMasteryEngine.serializeHashSet(previouslySeen + evaluation.newlySeenHashes)
        val updatedStems = TopicMasteryEngine.mergeRecentStems(
            existing.recentQuestionStemsSerialized,
            evaluation.newlySeenStems
        )

        val lessonDone = existing.lessonCompleted ||
            existing.completedSteps.count { it in 1..8 } >= 8 ||
            subtopic.isCompleted

        val nextConceptAttempts = if (!isMasteryTest) existing.conceptTestAttempts + 1 else existing.conceptTestAttempts
        val nextConceptBest = if (!isMasteryTest) {
            max(existing.conceptTestBestScorePercent, evaluation.scorePercent)
        } else {
            existing.conceptTestBestScorePercent
        }
        val nextConceptPassed = if (!isMasteryTest) {
            existing.conceptTestPassed || evaluation.passed
        } else {
            existing.conceptTestPassed
        }

        val nextMasteryAttempts = if (isMasteryTest) existing.masteryTestAttempts + 1 else existing.masteryTestAttempts
        val nextMasteryBest = if (isMasteryTest) {
            max(existing.masteryTestBestScorePercent, evaluation.scorePercent)
        } else {
            existing.masteryTestBestScorePercent
        }
        val nextMasteryPassed = if (isMasteryTest) {
            evaluation.passed && lessonDone && nextConceptPassed
        } else {
            existing.masteryTestPassed
        }

        val unresolvedWeakCount = aiWeakConceptDao.countUnresolvedForSubtopic(subtopic.id)
        val failedConcept = evaluation.missedConceptTags.firstOrNull().orEmpty()
            .ifBlank { subtopic.title }

        val didFail = !evaluation.passed
        val qualifiesMasteredNow = isMasteryTest &&
            evaluation.passed &&
            lessonDone &&
            nextConceptPassed &&
            unresolvedWeakCount == 0

        val nextRetentionCount = if (qualifiesMasteredNow) {
            if (existing.masteredAtMillis > 0L) existing.retentionCheckCount + 1 else 0
        } else {
            existing.retentionCheckCount
        }
        val nextMasteredAt = if (qualifiesMasteredNow) now else if (didFail) 0L else existing.masteredAtMillis
        val nextRetentionReview = if (qualifiesMasteredNow) {
            TopicMasteryEngine.computeNextRetentionReviewMillis(now, nextRetentionCount)
        } else if (didFail) {
            0L
        } else {
            existing.nextRetentionReviewMillis
        }

        val updated = existing.copy(
            lessonCompleted = lessonDone,
            conceptTestPassed = nextConceptPassed,
            conceptTestBestScorePercent = nextConceptBest,
            conceptTestAttempts = nextConceptAttempts,
            masteryTestPassed = if (didFail && isMasteryTest) false else nextMasteryPassed,
            masteryTestBestScorePercent = nextMasteryBest,
            masteryTestAttempts = nextMasteryAttempts,
            seenQuestionHashesCsv = updatedHashesCsv,
            recentQuestionStemsSerialized = updatedStems,
            masteredAtMillis = nextMasteredAt,
            nextRetentionReviewMillis = nextRetentionReview,
            retentionCheckCount = nextRetentionCount,
            lastFailedConcept = if (didFail) failedConcept.take(160) else "",
            needsReteachBeforeRetest = didFail,
            isMastered = if (didFail) false else existing.isMastered,
            understandingConfirmed = if (didFail) false else existing.understandingConfirmed,
            lastStudiedMillis = now
        )
        aiTeacherProgressDao.upsert(updated)

        if (didFail) {
            evaluation.missedConceptTags.ifEmpty { listOf(failedConcept) }.forEach { tag ->
                val clean = tag.trim().ifBlank { subtopic.title }.take(160)
                val weakId = AiTeacherMasteryRules.buildWeakConceptId(subtopic.id, clean)
                val prev = aiWeakConceptDao.getById(weakId)
                aiWeakConceptDao.upsert(
                    AiWeakConceptEntity(
                        id = weakId,
                        subtopicId = subtopic.id,
                        topicId = subtopic.topicId,
                        subject = subtopic.subject,
                        conceptTitle = clean,
                        mistakeSummary = "Scored ${evaluation.scorePercent}% on ${if (isMasteryTest) "Mastery Test" else "Concept Test"} (need ≥80% on unique questions).",
                        remedialTip = "Re-learn $clean with a new analogy, then pass a brand-new test.",
                        mistakeCount = (prev?.mistakeCount ?: 0) + 1,
                        isResolved = false,
                        lastUpdatedMillis = now
                    )
                )
            }
            subtopicDao.setSubtopicWeak(subtopic.id, true, now)
            subtopicDao.setSubtopicRevisionDue(subtopic.id, true, now)
            recalculateTopicFromSubtopics(subtopic.topicId, now)
            ensureAutoWeakRevisionForTopic(
                topicId = subtopic.topicId,
                preferredSubtopicId = subtopic.id,
                targetDay = currentStudyDay
            )
        } else if (qualifiesMasteredNow) {
            // Clear Revision Due / Weak flags once student passes Mastery Test on fresh questions
            subtopicDao.setSubtopicRevisionDue(subtopic.id, false, now)
            subtopicDao.setSubtopicWeak(subtopic.id, false, now)
            recalculateTopicFromSubtopics(subtopic.topicId, now, clearWeakIfNoWeakSubtopics = true)
        }

        return evaluation to updated
    }

    suspend fun markAiReteachCompleted(subtopic: SyllabusSubtopicEntity) {
        val now = System.currentTimeMillis()
        val existing = aiTeacherProgressDao.getBySubtopicId(subtopic.id) ?: return
        aiTeacherProgressDao.upsert(
            existing.copy(
                needsReteachBeforeRetest = false,
                lastStudiedMillis = now
            )
        )
    }

    /**
     * Handles the student's response to "Did you understand this lesson?".
     * Strictly enforces AiTeacherMasteryRules: cannot mark mastered unless understanding
     * has actually been demonstrated in Step 9 & Step 10 with zero unresolved weak concepts.
     */
    suspend fun submitAiLessonUnderstandingCheck(
        subtopic: SyllabusSubtopicEntity,
        understood: Boolean,
        currentStudyDay: Int
    ): Pair<Boolean, String> {
        val now = System.currentTimeMillis()
        val existing = aiTeacherProgressDao.getBySubtopicId(subtopic.id) ?: AiTeacherProgressEntity(
            subtopicId = subtopic.id,
            topicId = subtopic.topicId,
            subject = subtopic.subject
        )
        val unresolvedCount = aiWeakConceptDao.countUnresolvedForSubtopic(subtopic.id)

        if (!understood) {
            aiTeacherProgressDao.upsert(
                existing.copy(
                    understandingConfirmed = false,
                    isMastered = false,
                    lastStudiedMillis = now
                )
            )
            val weakId = AiTeacherMasteryRules.buildWeakConceptId(subtopic.id, "Needs Re-Explanation")
            val prevWeak = aiWeakConceptDao.getById(weakId)
            aiWeakConceptDao.upsert(
                AiWeakConceptEntity(
                    id = weakId,
                    subtopicId = subtopic.id,
                    topicId = subtopic.topicId,
                    subject = subtopic.subject,
                    conceptTitle = "${subtopic.title} — Needs Re-Explanation".take(160),
                    mistakeSummary = "Student requested another explanation after lesson check.",
                    remedialTip = "Re-learn with fresh analogy and solve 5 easy checks first.",
                    mistakeCount = (prevWeak?.mistakeCount ?: 0) + 1,
                    isResolved = false,
                    lastUpdatedMillis = now
                )
            )
            subtopicDao.setSubtopicWeak(subtopic.id, true, now)
            subtopicDao.setSubtopicRevisionDue(subtopic.id, true, now)
            recalculateTopicFromSubtopics(subtopic.topicId, now)
            ensureAutoWeakRevisionForTopic(
                topicId = subtopic.topicId,
                preferredSubtopicId = subtopic.id,
                targetDay = currentStudyDay
            )
            return false to "Saved to Weak Concepts & Revision. Teaching it again differently now!"
        }

        val allowed = AiTeacherMasteryRules.canMarkMastered(
            progress = existing,
            unresolvedWeakConceptsCount = unresolvedCount,
            studentConfirmedUnderstanding = true
        )
        if (!allowed) {
            val reason = AiTeacherMasteryRules.masteryGateMessage(existing, unresolvedCount)
                ?: "Demonstrate understanding in Step 9 & Step 10 before marking mastered."
            aiTeacherProgressDao.upsert(
                existing.copy(
                    understandingConfirmed = false,
                    isMastered = false,
                    lastStudiedMillis = now
                )
            )
            return false to reason
        }

        val nextRetentionCount = if (existing.masteredAtMillis > 0L) existing.retentionCheckCount + 1 else 0
        val nextReviewAt = TopicMasteryEngine.computeNextRetentionReviewMillis(now, nextRetentionCount)
        aiTeacherProgressDao.upsert(
            existing.copy(
                understandingConfirmed = true,
                isMastered = true,
                lessonCompleted = true,
                masteredAtMillis = now,
                nextRetentionReviewMillis = nextReviewAt,
                retentionCheckCount = nextRetentionCount,
                needsReteachBeforeRetest = false,
                completedStepsCsv = AiTeacherMasteryRules.serializeCompletedSteps((1..10).toSet()),
                lastStudiedMillis = now
            )
        )
        // Student explicitly demonstrated mastery & confirmed understanding: update subtopic status
        subtopicDao.setSubtopicCompleted(subtopic.id, true, now)
        subtopicDao.setSubtopicRevisionDue(subtopic.id, false, now)
        subtopicDao.setSubtopicWeak(subtopic.id, false, now)
        recalculateTopicFromSubtopics(subtopic.topicId, now, clearWeakIfNoWeakSubtopics = true)
        return true to "Mastery confirmed! Spaced retention tracking active (next check in 3 days)."
    }

    // --- Stage 7 Backup, Restore & Offline-First Cloud Sync Snapshots ---

    suspend fun getLocalSnapshotForCloud(): LocalSyncSnapshot {
        return LocalSyncSnapshot(
            preferences = prefsRepo.preferencesFlow.first(),
            subtopics = subtopicDao.getAllSubtopicsSnapshot(),
            plannerTasks = plannerTaskDao.getAllTasksSnapshot(),
            mockResults = mockTestResultDao.getAllResultsSnapshot(),
            mistakeNotes = mistakeNoteDao.getAllMistakesSnapshot(),
            studyLogs = studySessionLogDao.getAllLogsSnapshot(),
            aiTeacherProgress = aiTeacherProgressDao.getAllProgressSnapshot(),
            aiWeakConcepts = aiWeakConceptDao.getAllWeakConceptsSnapshot()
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
            mistakeNotes = mistakeNoteDao.getAllMistakesSnapshot(),
            aiTeacherProgress = aiTeacherProgressDao.getAllProgressSnapshot(),
            aiWeakConcepts = aiWeakConceptDao.getAllWeakConceptsSnapshot()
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

            aiTeacherProgressDao.clearAll()
            if (payload.aiTeacherProgress.isNotEmpty()) {
                aiTeacherProgressDao.insertAll(payload.aiTeacherProgress)
            }

            aiWeakConceptDao.clearAll()
            if (payload.aiWeakConcepts.isNotEmpty()) {
                aiWeakConceptDao.insertAll(payload.aiWeakConcepts)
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
            // 7. Merge Personal AI Teacher & Topic Mastery progress
            val localAiProgById = aiTeacherProgressDao.getAllProgressSnapshot().associateBy { it.subtopicId }
            snapshot.aiTeacherProgress.forEach { cp ->
                val local = localAiProgById[cp.id]
                if (local == null || cp.clientUpdatedAt > local.lastStudiedMillis) {
                    val unionHashes = TopicMasteryEngine.serializeHashSet(
                        TopicMasteryEngine.parseHashSet(local?.seenQuestionHashesCsv.orEmpty()) +
                            TopicMasteryEngine.parseHashSet(cp.seenQuestionHashesCsv)
                    )
                    val mergedStems = TopicMasteryEngine.mergeRecentStems(
                        local?.recentQuestionStemsSerialized.orEmpty(),
                        TopicMasteryEngine.parseRecentStems(cp.recentQuestionStemsSerialized)
                    )
                    aiTeacherProgressDao.upsert(
                        AiTeacherProgressEntity(
                            subtopicId = cp.id,
                            topicId = cp.topicId,
                            subject = cp.subject,
                            currentStep = cp.currentStep.toInt().coerceIn(1, 10),
                            completedStepsCsv = cp.completedStepsCsv,
                            easyCorrectCount = cp.easyCorrectCount.toInt().coerceIn(0, 20),
                            easyAttemptedCount = cp.easyAttemptedCount.toInt().coerceIn(0, 20),
                            examCorrectCount = cp.examCorrectCount.toInt().coerceIn(0, 20),
                            examAttemptedCount = cp.examAttemptedCount.toInt().coerceIn(0, 20),
                            wrongAnswerCount = cp.wrongAnswerCount.toInt().coerceAtLeast(0),
                            remedialSolvedCount = cp.remedialSolvedCount.toInt().coerceAtLeast(0),
                            understandingConfirmed = cp.understandingConfirmed,
                            isMastered = cp.mastered,
                            lastStudiedMillis = cp.clientUpdatedAt,
                            lessonCompleted = cp.lessonCompleted || (local?.lessonCompleted == true),
                            conceptTestPassed = cp.conceptTestPassed || (local?.conceptTestPassed == true),
                            conceptTestBestScorePercent = max(local?.conceptTestBestScorePercent ?: 0, cp.conceptTestBestScorePercent.toInt().coerceIn(0, 100)),
                            conceptTestAttempts = max(local?.conceptTestAttempts ?: 0, cp.conceptTestAttempts.toInt().coerceAtLeast(0)),
                            masteryTestPassed = cp.masteryTestPassed,
                            masteryTestBestScorePercent = max(local?.masteryTestBestScorePercent ?: 0, cp.masteryTestBestScorePercent.toInt().coerceIn(0, 100)),
                            masteryTestAttempts = max(local?.masteryTestAttempts ?: 0, cp.masteryTestAttempts.toInt().coerceAtLeast(0)),
                            seenQuestionHashesCsv = unionHashes,
                            recentQuestionStemsSerialized = mergedStems,
                            masteredAtMillis = max(local?.masteredAtMillis ?: 0L, cp.masteredAtMillis),
                            nextRetentionReviewMillis = cp.nextRetentionReviewMillis,
                            retentionCheckCount = max(local?.retentionCheckCount ?: 0, cp.retentionCheckCount.toInt().coerceAtLeast(0)),
                            lastFailedConcept = cp.lastFailedConcept,
                            needsReteachBeforeRetest = cp.needsReteachBeforeRetest
                        )
                    )
                    mergedCount++
                }
            }

            // 8. Merge Personal AI Teacher weak concepts
            val localAiWeakById = aiWeakConceptDao.getAllWeakConceptsSnapshot().associateBy { it.id }
            snapshot.aiWeakConcepts.forEach { cw ->
                val local = localAiWeakById[cw.id]
                if (local == null || cw.clientUpdatedAt > local.lastUpdatedMillis) {
                    aiWeakConceptDao.upsert(
                        AiWeakConceptEntity(
                            id = cw.id,
                            subtopicId = cw.subtopicId,
                            topicId = cw.topicId,
                            subject = cw.subject,
                            conceptTitle = cw.conceptTitle,
                            mistakeSummary = cw.mistakeSummary,
                            remedialTip = cw.remedialTip,
                            mistakeCount = max(local?.mistakeCount ?: 1, cw.mistakeCount.toInt()),
                            isResolved = cw.resolved,
                            lastUpdatedMillis = cw.clientUpdatedAt
                        )
                    )
                    mergedCount++
                }
            }
        }

        return mergedCount
    }

    suspend fun toggleSprintItemCompleted(sprintId: String): Boolean {
        return prefsRepo.toggleSprintItemCompleted(sprintId)
    }

    suspend fun resetAllUserProgress(todayEpochDay: Long) {
        studyBlockDao.resetAllCompletions()
        syllabusDao.resetAllProgress()
        subtopicDao.resetAllSubtopicProgress()
        practiceAttemptDao.clearAllAttempts()
        mockTestResultDao.clearAllResults()
        studySessionLogDao.clearAllLogs()
        mistakeNoteDao.clearAllMistakes()
        aiTeacherProgressDao.clearAll()
        aiWeakConceptDao.clearAll()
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
    val studyLogs: List<StudySessionLogEntity>,
    val aiTeacherProgress: List<AiTeacherProgressEntity> = emptyList(),
    val aiWeakConcepts: List<AiWeakConceptEntity> = emptyList()
)
