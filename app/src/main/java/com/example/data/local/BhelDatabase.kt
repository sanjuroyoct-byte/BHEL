package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.model.MistakeNoteEntity
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudySessionLogEntity
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity

@Database(
    entities = [
        StudyBlockEntity::class,
        SyllabusTopicEntity::class,
        SyllabusSubtopicEntity::class,
        PracticeAttemptEntity::class,
        MockTestResultEntity::class,
        PlannerTaskEntity::class,
        StudySessionLogEntity::class,
        MistakeNoteEntity::class
    ],
    version = 7,
    exportSchema = false
)
abstract class BhelDatabase : RoomDatabase() {
    abstract fun studyBlockDao(): StudyBlockDao
    abstract fun syllabusTopicDao(): SyllabusTopicDao
    abstract fun syllabusSubtopicDao(): SyllabusSubtopicDao
    abstract fun practiceAttemptDao(): PracticeAttemptDao
    abstract fun mockTestResultDao(): MockTestResultDao
    abstract fun plannerTaskDao(): PlannerTaskDao
    abstract fun studySessionLogDao(): StudySessionLogDao
    abstract fun mistakeNoteDao(): MistakeNoteDao

    companion object {
        @Volatile
        private var INSTANCE: BhelDatabase? = null

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE syllabus_subtopics ADD COLUMN isBookmarked INTEGER NOT NULL DEFAULT 0")
            }
        }

        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `planner_tasks` (
                        `id` TEXT NOT NULL,
                        `dayNumber` INTEGER NOT NULL,
                        `sortOrder` INTEGER NOT NULL,
                        `subject` TEXT NOT NULL,
                        `topicId` TEXT NOT NULL,
                        `topicTitle` TEXT NOT NULL,
                        `subtopicId` TEXT NOT NULL,
                        `subtopicTitle` TEXT NOT NULL,
                        `durationMinutes` INTEGER NOT NULL,
                        `taskType` TEXT NOT NULL,
                        `spacedLabel` TEXT NOT NULL,
                        `isCompleted` INTEGER NOT NULL,
                        `testScoreCorrect` INTEGER,
                        `testScoreTotal` INTEGER,
                        `revisionStatus` TEXT NOT NULL,
                        `isRescheduled` INTEGER NOT NULL,
                        `lastUpdatedMillis` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent()
                )
            }
        }

        private val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE mock_test_results ADD COLUMN negativeMarksDeducted REAL NOT NULL DEFAULT 0.0")
                db.execSQL("ALTER TABLE mock_test_results ADD COLUMN questionIdsSerialized TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE mock_test_results ADD COLUMN answersSerialized TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE mock_test_results ADD COLUMN markedForReviewSerialized TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE mock_test_results ADD COLUMN autoSubmitted INTEGER NOT NULL DEFAULT 0")
            }
        }

        private val MIGRATION_5_6 = object : Migration(5, 6) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE practice_attempts ADD COLUMN responseTimeSeconds INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE practice_attempts ADD COLUMN dayKey TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE practice_attempts ADD COLUMN source TEXT NOT NULL DEFAULT 'PRACTICE'")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `study_session_logs` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `dayKey` TEXT NOT NULL,
                        `epochDay` INTEGER NOT NULL,
                        `minutesStudied` INTEGER NOT NULL,
                        `subject` TEXT NOT NULL,
                        `topicId` TEXT NOT NULL,
                        `source` TEXT NOT NULL,
                        `referenceId` TEXT NOT NULL,
                        `timestampMillis` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `mistake_notebook` (
                        `questionId` TEXT NOT NULL,
                        `topicId` TEXT NOT NULL,
                        `subject` TEXT NOT NULL,
                        `wrongCount` INTEGER NOT NULL,
                        `retestCorrectCount` INTEGER NOT NULL,
                        `lastWrongOptionIndex` INTEGER NOT NULL,
                        `isResolved` INTEGER NOT NULL,
                        `personalNote` TEXT NOT NULL,
                        `lastMistakeDayKey` TEXT NOT NULL,
                        `lastMistakeMillis` INTEGER NOT NULL,
                        `lastRetestedMillis` INTEGER NOT NULL,
                        PRIMARY KEY(`questionId`)
                    )
                    """.trimIndent()
                )
            }
        }

        private val MIGRATION_6_7 = object : Migration(6, 7) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE mock_test_results ADD COLUMN attemptKey TEXT NOT NULL DEFAULT ''")
            }
        }

        fun getInstance(context: Context): BhelDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    BhelDatabase::class.java,
                    "bhel_st_2027_prep.db"
                )
                    .addMigrations(
                        MIGRATION_2_3,
                        MIGRATION_3_4,
                        MIGRATION_4_5,
                        MIGRATION_5_6,
                        MIGRATION_6_7
                    )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
