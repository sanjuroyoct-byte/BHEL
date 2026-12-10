package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.StudyBlockEntity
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
}

@Dao
interface SyllabusTopicDao {
    @Query("SELECT * FROM syllabus_topics ORDER BY isTechnical DESC, weightagePercent DESC, title ASC")
    fun observeAllTopics(): Flow<List<SyllabusTopicEntity>>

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
interface PracticeAttemptDao {
    @Query("SELECT * FROM practice_attempts ORDER BY timestampMillis DESC")
    fun observeAllAttempts(): Flow<List<PracticeAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttempt(attempt: PracticeAttemptEntity)

    @Query("DELETE FROM practice_attempts")
    suspend fun clearAllAttempts()
}

@Dao
interface MockTestResultDao {
    @Query("SELECT * FROM mock_test_results ORDER BY timestampMillis DESC")
    fun observeAllResults(): Flow<List<MockTestResultEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResult(result: MockTestResultEntity)

    @Query("DELETE FROM mock_test_results")
    suspend fun clearAllResults()
}
