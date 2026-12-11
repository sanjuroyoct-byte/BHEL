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

data class CloudFullSnapshot(
    val profile: CloudUserProfile? = null,
    val subtopics: List<CloudSubtopicProgress> = emptyList(),
    val plannerTasks: List<CloudPlannerTask> = emptyList(),
    val mockResults: List<CloudMockTestResult> = emptyList(),
    val mistakeNotes: List<CloudMistakeNote> = emptyList(),
    val studyLogs: List<CloudStudySessionLog> = emptyList()
)
