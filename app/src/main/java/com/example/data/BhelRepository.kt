package com.example.data

import com.example.data.local.BhelDatabase
import com.example.data.local.UserPreferencesRepository
import com.example.data.model.BhelSubjects
import com.example.data.model.MockTestBlueprint
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PlannerRevisionStatus
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.PracticeQuestion
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudyBlockType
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

    val studyBlocksFlow: Flow<List<StudyBlockEntity>> = studyBlockDao.observeAllBlocks()
    val syllabusTopicsFlow: Flow<List<SyllabusTopicEntity>> = syllabusDao.observeAllTopics()
    val syllabusSubtopicsFlow: Flow<List<SyllabusSubtopicEntity>> = subtopicDao.observeAllSubtopics()
    val practiceAttemptsFlow: Flow<List<PracticeAttemptEntity>> = practiceAttemptDao.observeAllAttempts()
    val mockTestResultsFlow: Flow<List<MockTestResultEntity>> = mockTestResultDao.observeAllResults()
    val plannerTasksFlow: Flow<List<PlannerTaskEntity>> = plannerTaskDao.observeAllTasks()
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

    suspend fun toggleStudyBlock(blockId: Int, completed: Boolean) {
        studyBlockDao.setBlockCompleted(blockId, completed)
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
    }

    suspend fun resetTodayStudyPlan() {
        studyBlockDao.resetAllCompletions()
    }

    // --- Personalised Study Planner Operations ---
    // Note: Never mark any syllabus topic or planner task complete automatically.

    suspend fun togglePlannerTaskCompleted(task: PlannerTaskEntity) {
        val now = System.currentTimeMillis()
        val nextCompleted = !task.isCompleted
        plannerTaskDao.setTaskCompleted(task.id, nextCompleted, now)
        if (nextCompleted && task.revisionStatusEnum == PlannerRevisionStatus.NOT_STARTED) {
            plannerTaskDao.updateRevisionStatus(task.id, PlannerRevisionStatus.FIRST_PASS.name, now)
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

    suspend fun setSubtopicWeak(
        subtopic: SyllabusSubtopicEntity,
        isWeak: Boolean,
        currentStudyDay: Int = 1
    ) {
        val now = System.currentTimeMillis()
        subtopicDao.setSubtopicWeak(subtopic.id, isWeak, now)
        recalculateTopicFromSubtopics(subtopic.topicId, now)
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

    private suspend fun recalculateTopicFromSubtopics(topicId: String, timestamp: Long) {
        val list = subtopicDao.getSubtopicsForTopic(topicId)
        if (list.isEmpty()) return
        val completed = list.count { it.isCompleted }
        val pct = ((completed.toFloat() / list.size.toFloat()) * 100f).roundToInt().coerceIn(0, 100)
        syllabusDao.updateProgress(topicId, pct, timestamp)
        val anyRevDue = list.any { it.needsRevision }
        syllabusDao.updateRevisionFlag(topicId, anyRevDue)
        if (list.any { it.isWeak }) {
            syllabusDao.updateWeakFlag(topicId, true)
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
        currentStudyDay: Int = 1
    ) {
        val isCorrect = selectedIndex == question.correctIndex
        practiceAttemptDao.insertAttempt(
            PracticeAttemptEntity(
                questionId = question.id,
                topicId = question.topicId,
                subject = question.subject,
                selectedOptionIndex = selectedIndex,
                isCorrect = isCorrect
            )
        )
        prefsRepo.setLastTopicId(question.topicId)
        if (!isCorrect) {
            syllabusDao.updateRevisionFlag(question.topicId, true)
            syllabusDao.updateWeakFlag(question.topicId, true)
            ensureAutoWeakRevisionForTopic(topicId = question.topicId, targetDay = currentStudyDay)
        }
    }

    suspend fun saveMockTestResult(
        result: MockTestResultEntity,
        wrongTopicIds: Set<String>,
        currentStudyDay: Int = 1
    ) {
        mockTestResultDao.insertResult(result)
        wrongTopicIds.forEach { topicId ->
            syllabusDao.updateRevisionFlag(topicId, true)
            syllabusDao.updateWeakFlag(topicId, true)
            ensureAutoWeakRevisionForTopic(topicId = topicId, targetDay = currentStudyDay)
        }
    }

    suspend fun setThemeMode(mode: ThemeMode) = prefsRepo.setThemeMode(mode)

    suspend fun setCandidateName(name: String) = prefsRepo.setCandidateName(name)

    suspend fun setTargetExamEpochDay(epochDay: Long) = prefsRepo.setTargetExamEpochDay(epochDay)

    suspend fun setDailyTargetMinutes(minutes: Int) = prefsRepo.setDailyTargetMinutes(minutes)

    suspend fun setLastTopicId(topicId: String) = prefsRepo.setLastTopicId(topicId)

    suspend fun resetAllUserProgress(todayEpochDay: Long) {
        studyBlockDao.resetAllCompletions()
        syllabusDao.resetAllProgress()
        subtopicDao.resetAllSubtopicProgress()
        practiceAttemptDao.clearAllAttempts()
        mockTestResultDao.clearAllResults()
        prefsRepo.setPlannerStartEpochDay(todayEpochDay)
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
