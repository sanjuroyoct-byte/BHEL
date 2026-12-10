package com.example.data

import com.example.data.local.BhelDatabase
import com.example.data.local.UserPreferencesRepository
import com.example.data.model.MockTestBlueprint
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.PracticeQuestion
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudyBlockType
import com.example.data.model.SyllabusTopicEntity
import com.example.data.model.ThemeMode
import com.example.data.model.UserPreferences
import com.example.data.seed.BhelSeedContent
import kotlinx.coroutines.flow.Flow

class BhelRepository(
    private val database: BhelDatabase,
    private val prefsRepo: UserPreferencesRepository
) {
    private val studyBlockDao = database.studyBlockDao()
    private val syllabusDao = database.syllabusTopicDao()
    private val practiceAttemptDao = database.practiceAttemptDao()
    private val mockTestResultDao = database.mockTestResultDao()

    val studyBlocksFlow: Flow<List<StudyBlockEntity>> = studyBlockDao.observeAllBlocks()
    val syllabusTopicsFlow: Flow<List<SyllabusTopicEntity>> = syllabusDao.observeAllTopics()
    val practiceAttemptsFlow: Flow<List<PracticeAttemptEntity>> = practiceAttemptDao.observeAllAttempts()
    val mockTestResultsFlow: Flow<List<MockTestResultEntity>> = mockTestResultDao.observeAllResults()
    val preferencesFlow: Flow<UserPreferences> = prefsRepo.preferencesFlow

    val allQuestions: List<PracticeQuestion> = BhelSeedContent.questionBank
    val mockBlueprints: List<MockTestBlueprint> = BhelSeedContent.mockTestBlueprints

    suspend fun ensureSeeded() {
        if (studyBlockDao.countBlocks() == 0) {
            studyBlockDao.insertAll(BhelSeedContent.defaultStudyBlocks)
        }
        if (syllabusDao.countTopics() == 0) {
            syllabusDao.insertAll(BhelSeedContent.defaultSyllabusTopics)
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
            subject = subject.ifBlank { "Electrical Machines" },
            topicId = "em_induction",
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

    suspend fun updateTopicProgress(topicId: String, progressPercent: Int) {
        val clamped = progressPercent.coerceIn(0, 100)
        syllabusDao.updateProgress(topicId, clamped, System.currentTimeMillis())
        prefsRepo.setLastTopicId(topicId)
        if (clamped >= 80) {
            syllabusDao.updateRevisionFlag(topicId, false)
        }
    }

    suspend fun setTopicWeakFlag(topicId: String, isWeak: Boolean) {
        syllabusDao.updateWeakFlag(topicId, isWeak)
    }

    suspend fun setTopicRevisionFlag(topicId: String, needsRevision: Boolean) {
        syllabusDao.updateRevisionFlag(topicId, needsRevision)
    }

    suspend fun recordPracticeAttempt(question: PracticeQuestion, selectedIndex: Int) {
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
        }
    }

    suspend fun saveMockTestResult(result: MockTestResultEntity, wrongTopicIds: Set<String>) {
        mockTestResultDao.insertResult(result)
        wrongTopicIds.forEach { topicId ->
            syllabusDao.updateRevisionFlag(topicId, true)
        }
    }

    suspend fun setThemeMode(mode: ThemeMode) = prefsRepo.setThemeMode(mode)

    suspend fun setCandidateName(name: String) = prefsRepo.setCandidateName(name)

    suspend fun setTargetExamEpochDay(epochDay: Long) = prefsRepo.setTargetExamEpochDay(epochDay)

    suspend fun setDailyTargetMinutes(minutes: Int) = prefsRepo.setDailyTargetMinutes(minutes)

    suspend fun setLastTopicId(topicId: String) = prefsRepo.setLastTopicId(topicId)

    suspend fun resetAllUserProgress() {
        studyBlockDao.resetAllCompletions()
        syllabusDao.resetAllProgress()
        practiceAttemptDao.clearAllAttempts()
        mockTestResultDao.clearAllResults()
    }
}
