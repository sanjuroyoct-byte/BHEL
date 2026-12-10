package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class ThemeMode(val key: String, val label: String) {
    SYSTEM("system", "System Default"),
    LIGHT("light", "Light Mode"),
    DARK("dark", "Dark Mode");

    companion object {
        fun fromKey(key: String?): ThemeMode =
            entries.firstOrNull { it.key == key } ?: LIGHT
    }
}

enum class StudyBlockType(val label: String) {
    CONCEPT("Core Concept"),
    PRACTICE("MCQ Drill"),
    REVISION("Revision"),
    TEST("Timed Test")
}

@Entity(tableName = "study_blocks")
data class StudyBlockEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timeSlot: String,
    val title: String,
    val subject: String,
    val topicId: String,
    val durationMinutes: Int,
    val blockType: String,
    val isCompleted: Boolean = false,
    val sortOrder: Int = 0
)

@Entity(tableName = "syllabus_topics")
data class SyllabusTopicEntity(
    @PrimaryKey val id: String,
    val subject: String,
    val title: String,
    val weightagePercent: Int,
    val isTechnical: Boolean,
    val progressPercent: Int = 0,
    val isWeak: Boolean = false,
    val needsRevision: Boolean = false,
    val summary: String,
    val keyConceptsSerialized: String,
    val formulasSerialized: String,
    val lastStudiedMillis: Long = 0L
) {
    val keyConcepts: List<String>
        get() = keyConceptsSerialized.split("||").filter { it.isNotBlank() }

    val formulas: List<String>
        get() = formulasSerialized.split("||").filter { it.isNotBlank() }
}

@Entity(tableName = "practice_attempts")
data class PracticeAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val questionId: String,
    val topicId: String,
    val subject: String,
    val selectedOptionIndex: Int,
    val isCorrect: Boolean,
    val timestampMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "mock_test_results")
data class MockTestResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val testId: String,
    val testTitle: String,
    val totalQuestions: Int,
    val correctCount: Int,
    val wrongCount: Int,
    val unattemptedCount: Int,
    val netScore: Float,
    val maxScore: Float,
    val accuracyPercent: Int,
    val durationSeconds: Int,
    val dayKey: String,
    val timestampMillis: Long = System.currentTimeMillis()
)

data class PracticeQuestion(
    val id: String,
    val topicId: String,
    val subject: String,
    val difficulty: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class MockTestBlueprint(
    val id: String,
    val title: String,
    val subtitle: String,
    val questionCount: Int,
    val durationMinutes: Int,
    val positiveMark: Float = 1.0f,
    val negativeMark: Float = 0.25f,
    val subjectsFilter: Set<String>? = null
)

data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val candidateName: String = "BHEL Aspirant",
    val targetExamEpochDay: Long = 20891L, // 2027-03-14
    val dailyTargetMinutes: Int = 480,
    val lastTopicId: String = "em_induction"
)
