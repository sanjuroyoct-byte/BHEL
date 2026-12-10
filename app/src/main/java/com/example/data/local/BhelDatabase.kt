package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.StudyBlockEntity
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity

@Database(
    entities = [
        StudyBlockEntity::class,
        SyllabusTopicEntity::class,
        SyllabusSubtopicEntity::class,
        PracticeAttemptEntity::class,
        MockTestResultEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class BhelDatabase : RoomDatabase() {
    abstract fun studyBlockDao(): StudyBlockDao
    abstract fun syllabusTopicDao(): SyllabusTopicDao
    abstract fun syllabusSubtopicDao(): SyllabusSubtopicDao
    abstract fun practiceAttemptDao(): PracticeAttemptDao
    abstract fun mockTestResultDao(): MockTestResultDao

    companion object {
        @Volatile
        private var INSTANCE: BhelDatabase? = null

        fun getInstance(context: Context): BhelDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    BhelDatabase::class.java,
                    "bhel_st_2027_prep.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
