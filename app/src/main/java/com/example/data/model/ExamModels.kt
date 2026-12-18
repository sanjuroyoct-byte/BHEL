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

enum class SyllabusStatus(val label: String) {
    COMPLETED("Completed"),
    REVISION_DUE("Revision Due"),
    PENDING("Pending")
}

object BhelSubjects {
    const val ELECTRICAL_ENGINEERING = "Electrical Engineering"
    const val REASONING = "Reasoning – 20 questions"
    const val ENGLISH = "English – 20 questions"
    const val GENERAL_KNOWLEDGE = "General Knowledge – 10 questions"

    val orderedMainSubjects: List<String> = listOf(
        ELECTRICAL_ENGINEERING,
        REASONING,
        ENGLISH,
        GENERAL_KNOWLEDGE
    )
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
    val topicNumber: Int,
    val title: String,
    val questionWeightLabel: String,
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

    val status: SyllabusStatus
        get() = when {
            needsRevision -> SyllabusStatus.REVISION_DUE
            progressPercent >= 100 -> SyllabusStatus.COMPLETED
            else -> SyllabusStatus.PENDING
        }
}

@Entity(tableName = "syllabus_subtopics")
data class SyllabusSubtopicEntity(
    @PrimaryKey val id: String,
    val topicId: String,
    val subject: String,
    val sortOrder: Int,
    val title: String,
    val isCompleted: Boolean = false,
    val needsRevision: Boolean = false,
    val isWeak: Boolean = false,
    val isBookmarked: Boolean = false,
    val personalNotes: String = "",
    val lastUpdatedMillis: Long = 0L
) {
    val status: SyllabusStatus
        get() = when {
            needsRevision -> SyllabusStatus.REVISION_DUE
            isCompleted -> SyllabusStatus.COMPLETED
            else -> SyllabusStatus.PENDING
        }
}

@Entity(tableName = "practice_attempts")
data class PracticeAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val questionId: String,
    val topicId: String,
    val subject: String,
    val selectedOptionIndex: Int,
    val isCorrect: Boolean,
    val timestampMillis: Long = System.currentTimeMillis(),
    val responseTimeSeconds: Int = 0,
    val dayKey: String = "",
    val source: String = "PRACTICE"
)

@Entity(tableName = "study_session_logs")
data class StudySessionLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val dayKey: String,
    val epochDay: Long,
    val minutesStudied: Int,
    val subject: String,
    val topicId: String = "",
    val source: String,
    val referenceId: String = "",
    val timestampMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "mistake_notebook")
data class MistakeNoteEntity(
    @PrimaryKey val questionId: String,
    val topicId: String,
    val subject: String,
    val wrongCount: Int = 1,
    val retestCorrectCount: Int = 0,
    val lastWrongOptionIndex: Int,
    val isResolved: Boolean = false,
    val personalNote: String = "",
    val lastMistakeDayKey: String = "",
    val lastMistakeMillis: Long = System.currentTimeMillis(),
    val lastRetestedMillis: Long = 0L
)

@Entity(tableName = "mock_test_results")
data class MockTestResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val attemptKey: String = "",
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
    val timestampMillis: Long = System.currentTimeMillis(),
    val negativeMarksDeducted: Float = 0f,
    val questionIdsSerialized: String = "",
    val answersSerialized: String = "",
    val markedForReviewSerialized: String = "",
    val autoSubmitted: Boolean = false
)

enum class MockTestCategory(val label: String) {
    FULL_MOCK("Full 150Q Mock"),
    OFFICIAL_PYQ("2025 Official Paper"),
    MIXED_TEST("Mixed Subject"),
    SECTIONAL_TEST("Sectional"),
    TOPIC_TEST("Topic-Wise")
}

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
    val subjectsFilter: Set<String>? = null,
    val topicIdFilter: String? = null,
    val sectionQuotas: Map<String, Int>? = null,
    val category: MockTestCategory = MockTestCategory.MIXED_TEST
)

enum class PlannerTaskType(val label: String) {
    CORE_STUDY("Beginner Study"),
    SPACED_REVISION("Spaced Revision"),
    WEAK_REVISION("Auto Weak-Topic Rev."),
    WEEKLY_TEST("Weekly Test")
}

enum class PlannerRevisionStatus(val label: String) {
    NOT_STARTED("Pending"),
    FIRST_PASS("1st Pass Done"),
    SPACED_DUE("Spaced Rev. Due"),
    WEAK_REVISION("Weak · Auto Rev."),
    REVISED("Revised");

    fun nextCycle(): PlannerRevisionStatus = when (this) {
        NOT_STARTED -> FIRST_PASS
        FIRST_PASS -> SPACED_DUE
        SPACED_DUE -> REVISED
        WEAK_REVISION -> REVISED
        REVISED -> SPACED_DUE
    }

    companion object {
        fun fromName(name: String?): PlannerRevisionStatus =
            entries.firstOrNull { it.name == name } ?: NOT_STARTED
    }
}

@Entity(tableName = "planner_tasks")
data class PlannerTaskEntity(
    @PrimaryKey val id: String,
    val dayNumber: Int,
    val sortOrder: Int,
    val subject: String,
    val topicId: String,
    val topicTitle: String,
    val subtopicId: String,
    val subtopicTitle: String,
    val durationMinutes: Int,
    val taskType: String,
    val spacedLabel: String = "",
    val isCompleted: Boolean = false,
    val testScoreCorrect: Int? = null,
    val testScoreTotal: Int? = null,
    val revisionStatus: String = PlannerRevisionStatus.NOT_STARTED.name,
    val isRescheduled: Boolean = false,
    val lastUpdatedMillis: Long = 0L
) {
    val typeEnum: PlannerTaskType
        get() = PlannerTaskType.entries.firstOrNull { it.name == taskType } ?: PlannerTaskType.CORE_STUDY

    val revisionStatusEnum: PlannerRevisionStatus
        get() = PlannerRevisionStatus.fromName(revisionStatus)

    val scorePercent: Int?
        get() {
            val c = testScoreCorrect ?: return null
            val t = testScoreTotal ?: return null
            if (t <= 0) return null
            return ((c.toFloat() / t.toFloat()) * 100f).toInt().coerceIn(0, 100)
        }
}

@Entity(tableName = "current_affairs_notes")
data class CurrentAffairsEntity(
    @PrimaryKey val id: String,
    val dateLabel: String,
    val category: String,
    val headline: String,
    val summary: String,
    val isUserAdded: Boolean = false,
    val updatedAtMillis: Long = System.currentTimeMillis()
)

data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val candidateName: String = "BHEL Aspirant",
    val targetExamEpochDay: Long = 20845L, // 27 Jan 2027 (official Advt. 03/2026)
    val dailyTargetMinutes: Int = 480,
    val lastTopicId: String = "ee_01_basic_ee",
    val plannerStartEpochDay: Long = 0L,
    val lastSyncedEpochMillis: Long = 0L,
    // Configurable 2027 Exam Pattern & Marking (default benchmarked to 11 Apr 2025 Shift 1 & Advt. 03/2026)
    val examDurationMinutes: Int = 150,
    val positiveMark: Float = 1.0f,
    val negativeMark: Float = 0.25f,
    val dailyQuestionTarget: Int = 40,
    val examNotificationLabel: String = "BHEL Advt. 03/2026 · ST Electrical 2027",
    val completedSprintIds: Set<String> = emptySet()
)

data class SubjectProgressSummary(
    val subject: String,
    val isTechnical: Boolean,
    val topicCount: Int,
    val subtopicCount: Int,
    val completedSubtopics: Int,
    val pendingSubtopics: Int,
    val revisionDueSubtopics: Int,
    val progressPercent: Int
)
