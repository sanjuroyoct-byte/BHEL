package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.AiTeacherProgressEntity
import com.example.data.model.AiWeakConceptEntity
import com.example.data.model.CurrentAffairsEntity
import com.example.data.model.MistakeNoteEntity
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudySessionLogEntity
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyBlockDao {
    @Query("SELECT * FROM study_blocks ORDER BY sortOrder ASC, id ASC")
    fun observeAllBlocks(): Flow<List<StudyBlockEntity>>

    @Query("SELECT COUNT(*) FROM study_blocks")
    suspend fun countBlocks(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(blocks: List<StudyBlockEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBlock(block: StudyBlockEntity)

    @Query("UPDATE study_blocks SET isCompleted = :completed WHERE id = :id")
    suspend fun setBlockCompleted(id: Int, completed: Boolean)

    @Query("UPDATE study_blocks SET isCompleted = 0")
    suspend fun resetAllCompletions()

    @Query("DELETE FROM study_blocks WHERE id = :id")
    suspend fun deleteBlockById(id: Int)

    @Query("SELECT * FROM study_blocks ORDER BY sortOrder ASC, id ASC")
    suspend fun getAllBlocksSnapshot(): List<StudyBlockEntity>

    @Query("DELETE FROM study_blocks")
    suspend fun clearAllBlocks()
}

@Dao
interface SyllabusTopicDao {
    @Query("SELECT * FROM syllabus_topics ORDER BY isTechnical DESC, subject ASC, topicNumber ASC")
    fun observeAllTopics(): Flow<List<SyllabusTopicEntity>>

    @Query("SELECT * FROM syllabus_topics ORDER BY isTechnical DESC, subject ASC, topicNumber ASC")
    suspend fun getAllTopicsSnapshot(): List<SyllabusTopicEntity>

    @Query("SELECT COUNT(*) FROM syllabus_topics")
    suspend fun countTopics(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(topics: List<SyllabusTopicEntity>)

    @Update
    suspend fun updateTopic(topic: SyllabusTopicEntity)

    @Query("UPDATE syllabus_topics SET progressPercent = :progress, lastStudiedMillis = :timestamp WHERE id = :topicId")
    suspend fun updateProgress(topicId: String, progress: Int, timestamp: Long)

    @Query("UPDATE syllabus_topics SET isWeak = :isWeak WHERE id = :topicId")
    suspend fun updateWeakFlag(topicId: String, isWeak: Boolean)

    @Query("UPDATE syllabus_topics SET needsRevision = :needsRevision WHERE id = :topicId")
    suspend fun updateRevisionFlag(topicId: String, needsRevision: Boolean)

    @Query("UPDATE syllabus_topics SET progressPercent = 0, lastStudiedMillis = 0")
    suspend fun resetAllProgress()
}

@Dao
interface SyllabusSubtopicDao {
    @Query("SELECT * FROM syllabus_subtopics ORDER BY topicId ASC, sortOrder ASC")
    fun observeAllSubtopics(): Flow<List<SyllabusSubtopicEntity>>

    @Query("SELECT * FROM syllabus_subtopics ORDER BY topicId ASC, sortOrder ASC")
    suspend fun getAllSubtopicsSnapshot(): List<SyllabusSubtopicEntity>

    @Query("SELECT * FROM syllabus_subtopics WHERE topicId = :topicId ORDER BY sortOrder ASC")
    suspend fun getSubtopicsForTopic(topicId: String): List<SyllabusSubtopicEntity>

    @Query("SELECT COUNT(*) FROM syllabus_subtopics")
    suspend fun countSubtopics(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(subtopics: List<SyllabusSubtopicEntity>)

    @Query("UPDATE syllabus_subtopics SET isCompleted = :completed, lastUpdatedMillis = :timestamp WHERE id = :subtopicId")
    suspend fun setSubtopicCompleted(subtopicId: String, completed: Boolean, timestamp: Long)

    @Query("UPDATE syllabus_subtopics SET needsRevision = :needsRevision, lastUpdatedMillis = :timestamp WHERE id = :subtopicId")
    suspend fun setSubtopicRevisionDue(subtopicId: String, needsRevision: Boolean, timestamp: Long)

    @Query("UPDATE syllabus_subtopics SET isWeak = :isWeak, lastUpdatedMillis = :timestamp WHERE id = :subtopicId")
    suspend fun setSubtopicWeak(subtopicId: String, isWeak: Boolean, timestamp: Long)

    @Query("UPDATE syllabus_subtopics SET isBookmarked = :bookmarked, lastUpdatedMillis = :timestamp WHERE id = :subtopicId")
    suspend fun setSubtopicBookmarked(subtopicId: String, bookmarked: Boolean, timestamp: Long)

    @Query("UPDATE syllabus_subtopics SET personalNotes = :notes, lastUpdatedMillis = :timestamp WHERE id = :subtopicId")
    suspend fun updateSubtopicNotes(subtopicId: String, notes: String, timestamp: Long)

    @Query("UPDATE syllabus_subtopics SET isCompleted = :completed, lastUpdatedMillis = :timestamp WHERE topicId = :topicId")
    suspend fun setAllSubtopicsCompletedForTopic(topicId: String, completed: Boolean, timestamp: Long)

    @Query(
        "UPDATE syllabus_subtopics SET isCompleted = :completed, needsRevision = :needsRevision, isWeak = :isWeak, isBookmarked = :bookmarked, personalNotes = :notes, lastUpdatedMillis = :timestamp WHERE id = :subtopicId"
    )
    suspend fun updateSubtopicState(
        subtopicId: String,
        completed: Boolean,
        needsRevision: Boolean,
        isWeak: Boolean,
        bookmarked: Boolean,
        notes: String,
        timestamp: Long
    )

    @Query("UPDATE syllabus_subtopics SET isCompleted = 0, needsRevision = 0, isWeak = 0, isBookmarked = 0, personalNotes = '', lastUpdatedMillis = 0")
    suspend fun resetAllSubtopicProgress()
}

@Dao
interface PracticeAttemptDao {
    @Query("SELECT * FROM practice_attempts ORDER BY timestampMillis DESC")
    fun observeAllAttempts(): Flow<List<PracticeAttemptEntity>>

    @Query("SELECT * FROM practice_attempts ORDER BY timestampMillis DESC")
    suspend fun getAllAttemptsSnapshot(): List<PracticeAttemptEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttempt(attempt: PracticeAttemptEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttempts(attempts: List<PracticeAttemptEntity>)

    @Query("DELETE FROM practice_attempts")
    suspend fun clearAllAttempts()
}

@Dao
interface MockTestResultDao {
    @Query("SELECT * FROM mock_test_results ORDER BY timestampMillis DESC")
    fun observeAllResults(): Flow<List<MockTestResultEntity>>

    @Query("SELECT * FROM mock_test_results ORDER BY timestampMillis DESC")
    suspend fun getAllResultsSnapshot(): List<MockTestResultEntity>

    @Query("SELECT COUNT(*) FROM mock_test_results WHERE attemptKey = :attemptKey AND attemptKey != ''")
    suspend fun countByAttemptKey(attemptKey: String): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResult(result: MockTestResultEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResults(results: List<MockTestResultEntity>)

    @Query("DELETE FROM mock_test_results")
    suspend fun clearAllResults()
}

@Dao
interface PlannerTaskDao {
    @Query("SELECT * FROM planner_tasks ORDER BY dayNumber ASC, sortOrder ASC")
    fun observeAllTasks(): Flow<List<PlannerTaskEntity>>

    @Query("SELECT * FROM planner_tasks ORDER BY dayNumber ASC, sortOrder ASC")
    suspend fun getAllTasksSnapshot(): List<PlannerTaskEntity>

    @Query("SELECT COUNT(*) FROM planner_tasks")
    suspend fun countTasks(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tasks: List<PlannerTaskEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTask(task: PlannerTaskEntity)

    @Query("UPDATE planner_tasks SET isCompleted = :completed, lastUpdatedMillis = :timestamp WHERE id = :taskId")
    suspend fun setTaskCompleted(taskId: String, completed: Boolean, timestamp: Long)

    @Query(
        "UPDATE planner_tasks SET testScoreCorrect = :correct, testScoreTotal = :total, lastUpdatedMillis = :timestamp WHERE id = :taskId"
    )
    suspend fun updateTaskScore(taskId: String, correct: Int, total: Int, timestamp: Long)

    @Query("UPDATE planner_tasks SET revisionStatus = :status, lastUpdatedMillis = :timestamp WHERE id = :taskId")
    suspend fun updateRevisionStatus(taskId: String, status: String, timestamp: Long)

    @Query("DELETE FROM planner_tasks")
    suspend fun clearAllTasks()
}

@Dao
interface StudySessionLogDao {
    @Query("SELECT * FROM study_session_logs ORDER BY epochDay DESC, timestampMillis DESC")
    fun observeAllLogs(): Flow<List<StudySessionLogEntity>>

    @Query("SELECT * FROM study_session_logs ORDER BY epochDay DESC, timestampMillis DESC")
    suspend fun getAllLogsSnapshot(): List<StudySessionLogEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: StudySessionLogEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLogs(logs: List<StudySessionLogEntity>)

    @Query("DELETE FROM study_session_logs WHERE referenceId = :referenceId AND source = :source")
    suspend fun deleteByReference(referenceId: String, source: String)

    @Query("DELETE FROM study_session_logs")
    suspend fun clearAllLogs()
}

@Dao
interface MistakeNoteDao {
    @Query("SELECT * FROM mistake_notebook ORDER BY isResolved ASC, wrongCount DESC, lastMistakeMillis DESC")
    fun observeAllMistakes(): Flow<List<MistakeNoteEntity>>

    @Query("SELECT * FROM mistake_notebook ORDER BY isResolved ASC, wrongCount DESC, lastMistakeMillis DESC")
    suspend fun getAllMistakesSnapshot(): List<MistakeNoteEntity>

    @Query("SELECT * FROM mistake_notebook WHERE questionId = :questionId LIMIT 1")
    suspend fun getByQuestionId(questionId: String): MistakeNoteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(mistake: MistakeNoteEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(mistakes: List<MistakeNoteEntity>)

    @Query("UPDATE mistake_notebook SET personalNote = :note WHERE questionId = :questionId")
    suspend fun updatePersonalNote(questionId: String, note: String)

    @Query("DELETE FROM mistake_notebook")
    suspend fun clearAllMistakes()
}

@Dao
interface AiTeacherProgressDao {
    @Query("SELECT * FROM ai_teacher_progress ORDER BY lastStudiedMillis DESC")
    fun observeAllProgress(): Flow<List<AiTeacherProgressEntity>>

    @Query("SELECT * FROM ai_teacher_progress ORDER BY lastStudiedMillis DESC")
    suspend fun getAllProgressSnapshot(): List<AiTeacherProgressEntity>

    @Query("SELECT * FROM ai_teacher_progress WHERE subtopicId = :subtopicId LIMIT 1")
    suspend fun getBySubtopicId(subtopicId: String): AiTeacherProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(progress: AiTeacherProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<AiTeacherProgressEntity>)

    @Query("DELETE FROM ai_teacher_progress")
    suspend fun clearAll()
}

@Dao
interface AiWeakConceptDao {
    @Query("SELECT * FROM ai_weak_concepts ORDER BY isResolved ASC, mistakeCount DESC, lastUpdatedMillis DESC")
    fun observeAllWeakConcepts(): Flow<List<AiWeakConceptEntity>>

    @Query("SELECT * FROM ai_weak_concepts ORDER BY isResolved ASC, mistakeCount DESC, lastUpdatedMillis DESC")
    suspend fun getAllWeakConceptsSnapshot(): List<AiWeakConceptEntity>

    @Query("SELECT * FROM ai_weak_concepts WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): AiWeakConceptEntity?

    @Query("SELECT COUNT(*) FROM ai_weak_concepts WHERE subtopicId = :subtopicId AND isResolved = 0")
    suspend fun countUnresolvedForSubtopic(subtopicId: String): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(concept: AiWeakConceptEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<AiWeakConceptEntity>)

    @Query("UPDATE ai_weak_concepts SET isResolved = 1, lastUpdatedMillis = :timestamp WHERE id = :id")
    suspend fun markResolved(id: String, timestamp: Long)

    @Query("DELETE FROM ai_weak_concepts")
    suspend fun clearAll()
}

@Dao
interface CurrentAffairsDao {
    @Query("SELECT * FROM current_affairs_notes ORDER BY updatedAtMillis DESC")
    fun observeAll(): Flow<List<CurrentAffairsEntity>>

    @Query("SELECT COUNT(*) FROM current_affairs_notes")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<CurrentAffairsEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: CurrentAffairsEntity)

    @Query("DELETE FROM current_affairs_notes WHERE id = :id")
    suspend fun deleteById(id: String)
}
