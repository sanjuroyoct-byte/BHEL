package com.example.data.cloud

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class CloudSyncStatus(val label: String) {
    IDLE("Ready"),
    SYNCING("Syncing..."),
    SYNCED("Synced"),
    OFFLINE("Offline · Local Saved"),
    ERROR("Sync Paused")
}

data class CloudSyncSummary(
    val uploadedCount: Int = 0,
    val mergedCount: Int = 0,
    val syncedAtMillis: Long = System.currentTimeMillis()
)

@Keep
@IgnoreExtraProperties
data class CloudUserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val candidateName: String = "BHEL Aspirant",
    val email: String? = null,
    val photoUrl: String? = null,
    val themeMode: String = "light",
    val targetExamEpochDay: Long = 20845L,
    val dailyTargetMinutes: Long = 480L,
    val lastTopicId: String = "ee_01_basic_ee",
    val plannerStartEpochDay: Long = 0L,
    val lastSyncedEpochMillis: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudSubtopicProgress(
    @DocumentId val id: String = "",
    val topicId: String = "",
    val completed: Boolean = false,
    val needsRevision: Boolean = false,
    val weak: Boolean = false,
    val bookmarked: Boolean = false,
    val personalNotes: String = "",
    val clientUpdatedAt: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudPlannerTask(
    @DocumentId val id: String = "",
    val dayNumber: Long = 1L,
    val sortOrder: Long = 0L,
    val subject: String = "",
    val topicId: String = "",
    val topicTitle: String = "",
    val subtopicId: String = "",
    val subtopicTitle: String = "",
    val durationMinutes: Long = 45L,
    val taskType: String = "CORE_STUDY",
    val spacedLabel: String = "",
    val completed: Boolean = false,
    val testScoreCorrect: Long? = null,
    val testScoreTotal: Long? = null,
    val revisionStatus: String = "NOT_STARTED",
    val rescheduled: Boolean = false,
    val clientUpdatedAt: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudMockTestResult(
    @DocumentId val id: String = "",
    val testId: String = "",
    val testTitle: String = "",
    val totalQuestions: Long = 0L,
    val correctCount: Long = 0L,
    val wrongCount: Long = 0L,
    val unattemptedCount: Long = 0L,
    val netScore: Double = 0.0,
    val maxScore: Double = 0.0,
    val negativeMarksDeducted: Double = 0.0,
    val accuracyPercent: Long = 0L,
    val durationSeconds: Long = 0L,
    val dayKey: String = "",
    val clientTimestampMillis: Long = 0L,
    val questionIdsSerialized: String = "",
    val answersSerialized: String = "",
    val markedForReviewSerialized: String = "",
    val autoSubmitted: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudMistakeNote(
    @DocumentId val id: String = "",
    val topicId: String = "",
    val subject: String = "",
    val wrongCount: Long = 1L,
    val retestCorrectCount: Long = 0L,
    val lastWrongOptionIndex: Long = 0L,
    val resolved: Boolean = false,
    val personalNote: String = "",
    val lastMistakeDayKey: String = "",
    val lastMistakeMillis: Long = 0L,
    val lastRetestedMillis: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudStudySessionLog(
    @DocumentId val id: String = "",
    val dayKey: String = "",
    val epochDay: Long = 0L,
    val minutesStudied: Long = 1L,
    val subject: String = "",
    val topicId: String = "",
    val source: String = "MANUAL_LOG",
    val referenceId: String = "",
    val clientTimestampMillis: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudAiTeacherProgress(
    @DocumentId val id: String = "",
    val topicId: String = "",
    val subject: String = "",
    val currentStep: Long = 1L,
    val completedStepsCsv: String = "",
    val easyCorrectCount: Long = 0L,
    val easyAttemptedCount: Long = 0L,
    val examCorrectCount: Long = 0L,
    val examAttemptedCount: Long = 0L,
    val wrongAnswerCount: Long = 0L,
    val remedialSolvedCount: Long = 0L,
    val understandingConfirmed: Boolean = false,
    val mastered: Boolean = false,
    val lessonCompleted: Boolean = false,
    val conceptTestPassed: Boolean = false,
    val conceptTestBestScorePercent: Long = 0L,
    val conceptTestAttempts: Long = 0L,
    val masteryTestPassed: Boolean = false,
    val masteryTestBestScorePercent: Long = 0L,
    val masteryTestAttempts: Long = 0L,
    val seenQuestionHashesCsv: String = "",
    val recentQuestionStemsSerialized: String = "",
    val masteredAtMillis: Long = 0L,
    val nextRetentionReviewMillis: Long = 0L,
    val retentionCheckCount: Long = 0L,
    val lastFailedConcept: String = "",
    val needsReteachBeforeRetest: Boolean = false,
    val clientUpdatedAt: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudAiWeakConcept(
    @DocumentId val id: String = "",
    val subtopicId: String = "",
    val topicId: String = "",
    val subject: String = "",
    val conceptTitle: String = "",
    val mistakeSummary: String = "",
    val remedialTip: String = "",
    val mistakeCount: Long = 1L,
    val resolved: Boolean = false,
    val clientUpdatedAt: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

data class CloudFullSnapshot(
    val profile: CloudUserProfile? = null,
    val subtopics: List<CloudSubtopicProgress> = emptyList(),
    val plannerTasks: List<CloudPlannerTask> = emptyList(),
    val mockResults: List<CloudMockTestResult> = emptyList(),
    val mistakeNotes: List<CloudMistakeNote> = emptyList(),
    val studyLogs: List<CloudStudySessionLog> = emptyList(),
    val aiTeacherProgress: List<CloudAiTeacherProgress> = emptyList(),
    val aiWeakConcepts: List<CloudAiWeakConcept> = emptyList()
)
