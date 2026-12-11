package com.example.data.backup

import com.example.data.model.AiTeacherProgressEntity
import com.example.data.model.AiWeakConceptEntity
import com.example.data.model.MistakeNoteEntity
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudySessionLogEntity
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import com.example.data.model.ThemeMode
import com.example.data.model.UserPreferences
import java.util.Collections
import java.util.concurrent.atomic.AtomicBoolean

data class TopicProgressBackup(
    val id: String,
    val progressPercent: Int,
    val isWeak: Boolean,
    val needsRevision: Boolean,
    val lastStudiedMillis: Long
)

data class SubtopicProgressBackup(
    val id: String,
    val isCompleted: Boolean,
    val needsRevision: Boolean,
    val isWeak: Boolean,
    val isBookmarked: Boolean,
    val personalNotes: String,
    val lastUpdatedMillis: Long
)

data class BhelBackupPayload(
    val schemaVersion: Int = CURRENT_SCHEMA_VERSION,
    val exportedAtMillis: Long = System.currentTimeMillis(),
    val preferences: UserPreferences,
    val topicProgress: List<TopicProgressBackup>,
    val subtopicProgress: List<SubtopicProgressBackup>,
    val studyBlocks: List<StudyBlockEntity>,
    val plannerTasks: List<PlannerTaskEntity>,
    val practiceAttempts: List<PracticeAttemptEntity>,
    val mockTestResults: List<MockTestResultEntity>,
    val studySessionLogs: List<StudySessionLogEntity>,
    val mistakeNotes: List<MistakeNoteEntity>,
    val aiTeacherProgress: List<AiTeacherProgressEntity> = emptyList(),
    val aiWeakConcepts: List<AiWeakConceptEntity> = emptyList()
) {
    companion object {
        const val CURRENT_SCHEMA_VERSION = 3
    }
}

/**
 * Pure thread-safe duplicate submission guard ensuring rapid double-taps
 * or simultaneous timer auto-submit + manual submit can NEVER persist a mock attempt twice.
 */
class MockSubmissionGuard {
    private val inFlight = AtomicBoolean(false)
    private val committedKeys: MutableSet<String> = Collections.synchronizedSet(mutableSetOf())

    fun tryAcquire(attemptKey: String): Boolean {
        if (attemptKey.isBlank()) return false
        if (attemptKey in committedKeys) return false
        if (!inFlight.compareAndSet(false, true)) return false
        if (!committedKeys.add(attemptKey)) {
            inFlight.set(false)
            return false
        }
        return true
    }

    fun releaseInFlight() {
        inFlight.set(false)
    }

    fun isCommitted(attemptKey: String): Boolean = attemptKey in committedKeys

    fun resetSession() {
        inFlight.set(false)
    }
}

object BackupRestoreManager {

    private const val APP_SIGNATURE = "BHEL_ST_2027_PREP_BACKUP"

    fun buildPayload(
        preferences: UserPreferences,
        topics: List<SyllabusTopicEntity>,
        subtopics: List<SyllabusSubtopicEntity>,
        studyBlocks: List<StudyBlockEntity>,
        plannerTasks: List<PlannerTaskEntity>,
        practiceAttempts: List<PracticeAttemptEntity>,
        mockResults: List<MockTestResultEntity>,
        studyLogs: List<StudySessionLogEntity>,
        mistakeNotes: List<MistakeNoteEntity>,
        aiTeacherProgress: List<AiTeacherProgressEntity> = emptyList(),
        aiWeakConcepts: List<AiWeakConceptEntity> = emptyList()
    ): BhelBackupPayload {
        return BhelBackupPayload(
            schemaVersion = BhelBackupPayload.CURRENT_SCHEMA_VERSION,
            exportedAtMillis = System.currentTimeMillis(),
            preferences = preferences,
            topicProgress = topics.map {
                TopicProgressBackup(
                    id = it.id,
                    progressPercent = it.progressPercent,
                    isWeak = it.isWeak,
                    needsRevision = it.needsRevision,
                    lastStudiedMillis = it.lastStudiedMillis
                )
            },
            subtopicProgress = subtopics.map {
                SubtopicProgressBackup(
                    id = it.id,
                    isCompleted = it.isCompleted,
                    needsRevision = it.needsRevision,
                    isWeak = it.isWeak,
                    isBookmarked = it.isBookmarked,
                    personalNotes = it.personalNotes,
                    lastUpdatedMillis = it.lastUpdatedMillis
                )
            },
            studyBlocks = studyBlocks,
            plannerTasks = plannerTasks,
            practiceAttempts = practiceAttempts,
            mockTestResults = mockResults,
            studySessionLogs = studyLogs,
            mistakeNotes = mistakeNotes,
            aiTeacherProgress = aiTeacherProgress,
            aiWeakConcepts = aiWeakConcepts
        )
    }

    fun serializeToJson(payload: BhelBackupPayload): String {
        val root = linkedMapOf<String, Any?>(
            "signature" to APP_SIGNATURE,
            "schemaVersion" to payload.schemaVersion,
            "exportedAtMillis" to payload.exportedAtMillis,
            "preferences" to linkedMapOf<String, Any?>(
                "themeMode" to payload.preferences.themeMode.key,
                "candidateName" to payload.preferences.candidateName,
                "targetExamEpochDay" to payload.preferences.targetExamEpochDay,
                "dailyTargetMinutes" to payload.preferences.dailyTargetMinutes,
                "lastTopicId" to payload.preferences.lastTopicId,
                "plannerStartEpochDay" to payload.preferences.plannerStartEpochDay
            ),
            "topicProgress" to payload.topicProgress.map { t ->
                linkedMapOf<String, Any?>(
                    "id" to t.id,
                    "progressPercent" to t.progressPercent,
                    "isWeak" to t.isWeak,
                    "needsRevision" to t.needsRevision,
                    "lastStudiedMillis" to t.lastStudiedMillis
                )
            },
            "subtopicProgress" to payload.subtopicProgress.map { s ->
                linkedMapOf<String, Any?>(
                    "id" to s.id,
                    "isCompleted" to s.isCompleted,
                    "needsRevision" to s.needsRevision,
                    "isWeak" to s.isWeak,
                    "isBookmarked" to s.isBookmarked,
                    "personalNotes" to s.personalNotes,
                    "lastUpdatedMillis" to s.lastUpdatedMillis
                )
            },
            "studyBlocks" to payload.studyBlocks.map { b ->
                linkedMapOf<String, Any?>(
                    "timeSlot" to b.timeSlot,
                    "title" to b.title,
                    "subject" to b.subject,
                    "topicId" to b.topicId,
                    "durationMinutes" to b.durationMinutes,
                    "blockType" to b.blockType,
                    "isCompleted" to b.isCompleted,
                    "sortOrder" to b.sortOrder
                )
            },
            "plannerTasks" to payload.plannerTasks.map { p ->
                linkedMapOf<String, Any?>(
                    "id" to p.id,
                    "dayNumber" to p.dayNumber,
                    "sortOrder" to p.sortOrder,
                    "subject" to p.subject,
                    "topicId" to p.topicId,
                    "topicTitle" to p.topicTitle,
                    "subtopicId" to p.subtopicId,
                    "subtopicTitle" to p.subtopicTitle,
                    "durationMinutes" to p.durationMinutes,
                    "taskType" to p.taskType,
                    "spacedLabel" to p.spacedLabel,
                    "isCompleted" to p.isCompleted,
                    "testScoreCorrect" to p.testScoreCorrect,
                    "testScoreTotal" to p.testScoreTotal,
                    "revisionStatus" to p.revisionStatus,
                    "isRescheduled" to p.isRescheduled,
                    "lastUpdatedMillis" to p.lastUpdatedMillis
                )
            },
            "practiceAttempts" to payload.practiceAttempts.map { a ->
                linkedMapOf<String, Any?>(
                    "questionId" to a.questionId,
                    "topicId" to a.topicId,
                    "subject" to a.subject,
                    "selectedOptionIndex" to a.selectedOptionIndex,
                    "isCorrect" to a.isCorrect,
                    "timestampMillis" to a.timestampMillis,
                    "responseTimeSeconds" to a.responseTimeSeconds,
                    "dayKey" to a.dayKey,
                    "source" to a.source
                )
            },
            "mockTestResults" to payload.mockTestResults.map { m ->
                linkedMapOf<String, Any?>(
                    "attemptKey" to m.attemptKey,
                    "testId" to m.testId,
                    "testTitle" to m.testTitle,
                    "totalQuestions" to m.totalQuestions,
                    "correctCount" to m.correctCount,
                    "wrongCount" to m.wrongCount,
                    "unattemptedCount" to m.unattemptedCount,
                    "netScore" to m.netScore.toDouble(),
                    "maxScore" to m.maxScore.toDouble(),
                    "accuracyPercent" to m.accuracyPercent,
                    "durationSeconds" to m.durationSeconds,
                    "dayKey" to m.dayKey,
                    "timestampMillis" to m.timestampMillis,
                    "negativeMarksDeducted" to m.negativeMarksDeducted.toDouble(),
                    "questionIdsSerialized" to m.questionIdsSerialized,
                    "answersSerialized" to m.answersSerialized,
                    "markedForReviewSerialized" to m.markedForReviewSerialized,
                    "autoSubmitted" to m.autoSubmitted
                )
            },
            "studySessionLogs" to payload.studySessionLogs.map { l ->
                linkedMapOf<String, Any?>(
                    "dayKey" to l.dayKey,
                    "epochDay" to l.epochDay,
                    "minutesStudied" to l.minutesStudied,
                    "subject" to l.subject,
                    "topicId" to l.topicId,
                    "source" to l.source,
                    "referenceId" to l.referenceId,
                    "timestampMillis" to l.timestampMillis
                )
            },
            "mistakeNotes" to payload.mistakeNotes.map { n ->
                linkedMapOf<String, Any?>(
                    "questionId" to n.questionId,
                    "topicId" to n.topicId,
                    "subject" to n.subject,
                    "wrongCount" to n.wrongCount,
                    "retestCorrectCount" to n.retestCorrectCount,
                    "lastWrongOptionIndex" to n.lastWrongOptionIndex,
                    "isResolved" to n.isResolved,
                    "personalNote" to n.personalNote,
                    "lastMistakeDayKey" to n.lastMistakeDayKey,
                    "lastMistakeMillis" to n.lastMistakeMillis,
                    "lastRetestedMillis" to n.lastRetestedMillis
                )
            },
            "aiTeacherProgress" to payload.aiTeacherProgress.map { a ->
                linkedMapOf<String, Any?>(
                    "subtopicId" to a.subtopicId,
                    "topicId" to a.topicId,
                    "subject" to a.subject,
                    "currentStep" to a.currentStep,
                    "completedStepsCsv" to a.completedStepsCsv,
                    "easyCorrectCount" to a.easyCorrectCount,
                    "easyAttemptedCount" to a.easyAttemptedCount,
                    "examCorrectCount" to a.examCorrectCount,
                    "examAttemptedCount" to a.examAttemptedCount,
                    "wrongAnswerCount" to a.wrongAnswerCount,
                    "remedialSolvedCount" to a.remedialSolvedCount,
                    "understandingConfirmed" to a.understandingConfirmed,
                    "isMastered" to a.isMastered,
                    "lastStudiedMillis" to a.lastStudiedMillis,
                    "lessonCompleted" to a.lessonCompleted,
                    "conceptTestPassed" to a.conceptTestPassed,
                    "conceptTestBestScorePercent" to a.conceptTestBestScorePercent,
                    "conceptTestAttempts" to a.conceptTestAttempts,
                    "masteryTestPassed" to a.masteryTestPassed,
                    "masteryTestBestScorePercent" to a.masteryTestBestScorePercent,
                    "masteryTestAttempts" to a.masteryTestAttempts,
                    "seenQuestionHashesCsv" to a.seenQuestionHashesCsv,
                    "recentQuestionStemsSerialized" to a.recentQuestionStemsSerialized,
                    "masteredAtMillis" to a.masteredAtMillis,
                    "nextRetentionReviewMillis" to a.nextRetentionReviewMillis,
                    "retentionCheckCount" to a.retentionCheckCount,
                    "lastFailedConcept" to a.lastFailedConcept,
                    "needsReteachBeforeRetest" to a.needsReteachBeforeRetest
                )
            },
            "aiWeakConcepts" to payload.aiWeakConcepts.map { w ->
                linkedMapOf<String, Any?>(
                    "id" to w.id,
                    "subtopicId" to w.subtopicId,
                    "topicId" to w.topicId,
                    "subject" to w.subject,
                    "conceptTitle" to w.conceptTitle,
                    "mistakeSummary" to w.mistakeSummary,
                    "remedialTip" to w.remedialTip,
                    "mistakeCount" to w.mistakeCount,
                    "isResolved" to w.isResolved,
                    "lastUpdatedMillis" to w.lastUpdatedMillis
                )
            }
        )
        return PureJsonCodec.encode(root)
    }

    fun deserializeFromJson(rawJson: String): Result<BhelBackupPayload> {
        return try {
            if (rawJson.isBlank()) {
                return Result.failure(IllegalArgumentException("Selected backup file is empty."))
            }
            val parsed = PureJsonCodec.decode(rawJson)
            val root = parsed as? Map<*, *>
                ?: return Result.failure(IllegalArgumentException("Backup root must be a JSON object."))

            val sig = root.optStr("signature", "")
            if (sig != APP_SIGNATURE) {
                return Result.failure(
                    IllegalArgumentException("Unrecognized file format. Please choose a valid BHEL ST Prep backup JSON file.")
                )
            }
            val version = root.optInt("schemaVersion", -1)
            if (version < 1 || version > BhelBackupPayload.CURRENT_SCHEMA_VERSION) {
                return Result.failure(
                    IllegalArgumentException("Unsupported backup version ($version).")
                )
            }

            val prefsObj = root.optObj("preferences")
                ?: return Result.failure(IllegalArgumentException("Backup file is missing preferences section."))

            val preferences = UserPreferences(
                themeMode = ThemeMode.fromKey(prefsObj.optStr("themeMode", "light")),
                candidateName = prefsObj.optStr("candidateName", "BHEL Aspirant")
                    .trim().ifBlank { "BHEL Aspirant" }.take(80),
                targetExamEpochDay = prefsObj.optLong("targetExamEpochDay", 20845L)
                    .coerceIn(19000L, 30000L),
                dailyTargetMinutes = prefsObj.optInt("dailyTargetMinutes", 480)
                    .coerceIn(120, 720),
                lastTopicId = prefsObj.optStr("lastTopicId", "ee_01_basic_ee")
                    .ifBlank { "ee_01_basic_ee" },
                plannerStartEpochDay = prefsObj.optLong("plannerStartEpochDay", 0L)
                    .coerceAtLeast(0L)
            )

            val topicProgress = root.optObjList("topicProgress").mapNotNull { o ->
                val id = o.optStr("id", "")
                if (id.isBlank()) return@mapNotNull null
                TopicProgressBackup(
                    id = id,
                    progressPercent = o.optInt("progressPercent", 0).coerceIn(0, 100),
                    isWeak = o.optBool("isWeak", false),
                    needsRevision = o.optBool("needsRevision", false),
                    lastStudiedMillis = o.optLong("lastStudiedMillis", 0L).coerceAtLeast(0L)
                )
            }

            val subtopicProgress = root.optObjList("subtopicProgress").mapNotNull { o ->
                val id = o.optStr("id", "")
                if (id.isBlank()) return@mapNotNull null
                SubtopicProgressBackup(
                    id = id,
                    isCompleted = o.optBool("isCompleted", false),
                    needsRevision = o.optBool("needsRevision", false),
                    isWeak = o.optBool("isWeak", false),
                    isBookmarked = o.optBool("isBookmarked", false),
                    personalNotes = o.optStr("personalNotes", "").take(4000),
                    lastUpdatedMillis = o.optLong("lastUpdatedMillis", 0L).coerceAtLeast(0L)
                )
            }

            val studyBlocks = root.optObjList("studyBlocks").mapIndexed { idx, o ->
                StudyBlockEntity(
                    id = 0,
                    timeSlot = o.optStr("timeSlot", "Study Slot"),
                    title = o.optStr("title", "Study Session"),
                    subject = o.optStr("subject", "Electrical Engineering"),
                    topicId = o.optStr("topicId", "ee_01_basic"),
                    durationMinutes = o.optInt("durationMinutes", 60).coerceIn(15, 240),
                    blockType = o.optStr("blockType", "CONCEPT"),
                    isCompleted = o.optBool("isCompleted", false),
                    sortOrder = o.optInt("sortOrder", idx)
                )
            }

            val plannerTasks = root.optObjList("plannerTasks").mapIndexedNotNull { idx, o ->
                val id = o.optStr("id", "")
                if (id.isBlank()) return@mapIndexedNotNull null
                PlannerTaskEntity(
                    id = id,
                    dayNumber = o.optInt("dayNumber", 1).coerceIn(1, 500),
                    sortOrder = o.optInt("sortOrder", idx).coerceIn(0, 200),
                    subject = o.optStr("subject", "Electrical Engineering"),
                    topicId = o.optStr("topicId", "ee_01_basic"),
                    topicTitle = o.optStr("topicTitle", "Topic"),
                    subtopicId = o.optStr("subtopicId", ""),
                    subtopicTitle = o.optStr("subtopicTitle", ""),
                    durationMinutes = o.optInt("durationMinutes", 45).coerceIn(5, 360),
                    taskType = o.optStr("taskType", "CORE_STUDY"),
                    spacedLabel = o.optStr("spacedLabel", ""),
                    isCompleted = o.optBool("isCompleted", false),
                    testScoreCorrect = o.optNullableInt("testScoreCorrect")?.coerceIn(0, 500),
                    testScoreTotal = o.optNullableInt("testScoreTotal")?.coerceIn(1, 500),
                    revisionStatus = o.optStr("revisionStatus", "NOT_STARTED"),
                    isRescheduled = o.optBool("isRescheduled", false),
                    lastUpdatedMillis = o.optLong("lastUpdatedMillis", 0L).coerceAtLeast(0L)
                )
            }

            val practiceAttempts = root.optObjList("practiceAttempts").mapNotNull { o ->
                val qId = o.optStr("questionId", "")
                if (qId.isBlank()) return@mapNotNull null
                PracticeAttemptEntity(
                    id = 0,
                    questionId = qId,
                    topicId = o.optStr("topicId", "ee_01_basic"),
                    subject = o.optStr("subject", "Electrical Engineering"),
                    selectedOptionIndex = o.optInt("selectedOptionIndex", 0).coerceIn(0, 10),
                    isCorrect = o.optBool("isCorrect", false),
                    timestampMillis = o.optLong("timestampMillis", 0L).coerceAtLeast(0L),
                    responseTimeSeconds = o.optInt("responseTimeSeconds", 0).coerceAtLeast(0),
                    dayKey = o.optStr("dayKey", ""),
                    source = o.optStr("source", "PRACTICE")
                )
            }

            val mockResults = root.optObjList("mockTestResults").mapIndexedNotNull { idx, o ->
                val testId = o.optStr("testId", "")
                if (testId.isBlank()) return@mapIndexedNotNull null
                val ts = o.optLong("timestampMillis", 0L).coerceAtLeast(0L)
                val attemptKey = o.optStr("attemptKey", "").ifBlank { "restored_${testId}_${ts}_$idx" }
                MockTestResultEntity(
                    id = 0,
                    attemptKey = attemptKey,
                    testId = testId,
                    testTitle = o.optStr("testTitle", "BHEL Mock Test"),
                    totalQuestions = o.optInt("totalQuestions", 1).coerceIn(1, 250),
                    correctCount = o.optInt("correctCount", 0).coerceIn(0, 250),
                    wrongCount = o.optInt("wrongCount", 0).coerceIn(0, 250),
                    unattemptedCount = o.optInt("unattemptedCount", 0).coerceIn(0, 250),
                    netScore = o.optDouble("netScore", 0.0).toFloat(),
                    maxScore = o.optDouble("maxScore", 1.0).toFloat(),
                    accuracyPercent = o.optInt("accuracyPercent", 0).coerceIn(0, 100),
                    durationSeconds = o.optInt("durationSeconds", 0).coerceAtLeast(0),
                    dayKey = o.optStr("dayKey", ""),
                    timestampMillis = ts,
                    negativeMarksDeducted = o.optDouble("negativeMarksDeducted", 0.0).toFloat(),
                    questionIdsSerialized = o.optStr("questionIdsSerialized", ""),
                    answersSerialized = o.optStr("answersSerialized", ""),
                    markedForReviewSerialized = o.optStr("markedForReviewSerialized", ""),
                    autoSubmitted = o.optBool("autoSubmitted", false)
                )
            }

            val studyLogs = root.optObjList("studySessionLogs").map { o ->
                StudySessionLogEntity(
                    id = 0,
                    dayKey = o.optStr("dayKey", ""),
                    epochDay = o.optLong("epochDay", 0L),
                    minutesStudied = o.optInt("minutesStudied", 1).coerceIn(1, 720),
                    subject = o.optStr("subject", "Electrical Engineering"),
                    topicId = o.optStr("topicId", ""),
                    source = o.optStr("source", "MANUAL_LOG"),
                    referenceId = o.optStr("referenceId", ""),
                    timestampMillis = o.optLong("timestampMillis", 0L).coerceAtLeast(0L)
                )
            }

            val mistakeNotes = root.optObjList("mistakeNotes").mapNotNull { o ->
                val qId = o.optStr("questionId", "")
                if (qId.isBlank()) return@mapNotNull null
                MistakeNoteEntity(
                    questionId = qId,
                    topicId = o.optStr("topicId", "ee_01_basic"),
                    subject = o.optStr("subject", "Electrical Engineering"),
                    wrongCount = o.optInt("wrongCount", 1).coerceAtLeast(1),
                    retestCorrectCount = o.optInt("retestCorrectCount", 0).coerceAtLeast(0),
                    lastWrongOptionIndex = o.optInt("lastWrongOptionIndex", 0).coerceIn(0, 10),
                    isResolved = o.optBool("isResolved", false),
                    personalNote = o.optStr("personalNote", "").take(2000),
                    lastMistakeDayKey = o.optStr("lastMistakeDayKey", ""),
                    lastMistakeMillis = o.optLong("lastMistakeMillis", 0L).coerceAtLeast(0L),
                    lastRetestedMillis = o.optLong("lastRetestedMillis", 0L).coerceAtLeast(0L)
                )
            }

            val aiTeacherProgress = root.optObjList("aiTeacherProgress").mapNotNull { o ->
                val subId = o.optStr("subtopicId", "")
                if (subId.isBlank()) return@mapNotNull null
                AiTeacherProgressEntity(
                    subtopicId = subId,
                    topicId = o.optStr("topicId", "ee_01_basic"),
                    subject = o.optStr("subject", "Electrical Engineering"),
                    currentStep = o.optInt("currentStep", 1).coerceIn(1, 10),
                    completedStepsCsv = o.optStr("completedStepsCsv", "").take(60),
                    easyCorrectCount = o.optInt("easyCorrectCount", 0).coerceIn(0, 20),
                    easyAttemptedCount = o.optInt("easyAttemptedCount", 0).coerceIn(0, 20),
                    examCorrectCount = o.optInt("examCorrectCount", 0).coerceIn(0, 20),
                    examAttemptedCount = o.optInt("examAttemptedCount", 0).coerceIn(0, 20),
                    wrongAnswerCount = o.optInt("wrongAnswerCount", 0).coerceAtLeast(0),
                    remedialSolvedCount = o.optInt("remedialSolvedCount", 0).coerceAtLeast(0),
                    understandingConfirmed = o.optBool("understandingConfirmed", false),
                    isMastered = o.optBool("isMastered", false),
                    lastStudiedMillis = o.optLong("lastStudiedMillis", 0L).coerceAtLeast(0L),
                    lessonCompleted = o.optBool("lessonCompleted", false),
                    conceptTestPassed = o.optBool("conceptTestPassed", false),
                    conceptTestBestScorePercent = o.optInt("conceptTestBestScorePercent", 0).coerceIn(0, 100),
                    conceptTestAttempts = o.optInt("conceptTestAttempts", 0).coerceAtLeast(0),
                    masteryTestPassed = o.optBool("masteryTestPassed", false),
                    masteryTestBestScorePercent = o.optInt("masteryTestBestScorePercent", 0).coerceIn(0, 100),
                    masteryTestAttempts = o.optInt("masteryTestAttempts", 0).coerceAtLeast(0),
                    seenQuestionHashesCsv = o.optStr("seenQuestionHashesCsv", "").take(3000),
                    recentQuestionStemsSerialized = o.optStr("recentQuestionStemsSerialized", "").take(4000),
                    masteredAtMillis = o.optLong("masteredAtMillis", 0L).coerceAtLeast(0L),
                    nextRetentionReviewMillis = o.optLong("nextRetentionReviewMillis", 0L).coerceAtLeast(0L),
                    retentionCheckCount = o.optInt("retentionCheckCount", 0).coerceAtLeast(0),
                    lastFailedConcept = o.optStr("lastFailedConcept", "").take(160),
                    needsReteachBeforeRetest = o.optBool("needsReteachBeforeRetest", false)
                )
            }

            val aiWeakConcepts = root.optObjList("aiWeakConcepts").mapNotNull { o ->
                val id = o.optStr("id", "")
                if (id.isBlank()) return@mapNotNull null
                AiWeakConceptEntity(
                    id = id,
                    subtopicId = o.optStr("subtopicId", ""),
                    topicId = o.optStr("topicId", "ee_01_basic"),
                    subject = o.optStr("subject", "Electrical Engineering"),
                    conceptTitle = o.optStr("conceptTitle", "Concept").take(160),
                    mistakeSummary = o.optStr("mistakeSummary", "").take(1000),
                    remedialTip = o.optStr("remedialTip", "").take(1500),
                    mistakeCount = o.optInt("mistakeCount", 1).coerceAtLeast(1),
                    isResolved = o.optBool("isResolved", false),
                    lastUpdatedMillis = o.optLong("lastUpdatedMillis", 0L).coerceAtLeast(0L)
                )
            }

            Result.success(
                BhelBackupPayload(
                    schemaVersion = version,
                    exportedAtMillis = root.optLong("exportedAtMillis", System.currentTimeMillis()),
                    preferences = preferences,
                    topicProgress = topicProgress,
                    subtopicProgress = subtopicProgress,
                    studyBlocks = studyBlocks,
                    plannerTasks = plannerTasks,
                    practiceAttempts = practiceAttempts,
                    mockTestResults = mockResults,
                    studySessionLogs = studyLogs,
                    mistakeNotes = mistakeNotes,
                    aiTeacherProgress = aiTeacherProgress,
                    aiWeakConcepts = aiWeakConcepts
                )
            )
        } catch (e: Exception) {
            Result.failure(
                IllegalArgumentException("Could not parse backup file: ${e.localizedMessage ?: "invalid JSON"}")
            )
        }
    }

    private fun Map<*, *>.optStr(key: String, default: String): String =
        (this[key] as? String) ?: default

    private fun Map<*, *>.optBool(key: String, default: Boolean): Boolean =
        (this[key] as? Boolean) ?: default

    private fun Map<*, *>.optInt(key: String, default: Int): Int =
        (this[key] as? Number)?.toInt() ?: default

    private fun Map<*, *>.optNullableInt(key: String): Int? =
        (this[key] as? Number)?.toInt()

    private fun Map<*, *>.optLong(key: String, default: Long): Long =
        (this[key] as? Number)?.toLong() ?: default

    private fun Map<*, *>.optDouble(key: String, default: Double): Double =
        (this[key] as? Number)?.toDouble() ?: default

    private fun Map<*, *>.optObj(key: String): Map<*, *>? =
        this[key] as? Map<*, *>

    private fun Map<*, *>.optObjList(key: String): List<Map<*, *>> {
        val list = this[key] as? List<*> ?: return emptyList()
        return list.mapNotNull { it as? Map<*, *> }
    }
}

/**
 * Dependency-free RFC-8259 JSON encoder & parser so backup/restore works
 * identically across Android runtime and pure JVM unit tests.
 */
private object PureJsonCodec {
    fun encode(value: Any?): String {
        val sb = StringBuilder(2048)
        writeValue(sb, value, 0)
        return sb.toString()
    }

    private fun writeValue(sb: StringBuilder, value: Any?, indent: Int) {
        when (value) {
            null -> sb.append("null")
            is Boolean -> sb.append(if (value) "true" else "false")
            is Int, is Long -> sb.append(value.toString())
            is Double -> sb.append(if (value.isFinite()) value.toString() else "0.0")
            is Float -> sb.append(if (value.isFinite()) value.toDouble().toString() else "0.0")
            is String -> writeQuotedString(sb, value)
            is Map<*, *> -> {
                if (value.isEmpty()) {
                    sb.append("{}")
                    return
                }
                sb.append("{\n")
                val entries = value.entries.toList()
                entries.forEachIndexed { i, (k, v) ->
                    appendIndent(sb, indent + 2)
                    writeQuotedString(sb, k.toString())
                    sb.append(": ")
                    writeValue(sb, v, indent + 2)
                    if (i < entries.lastIndex) sb.append(',')
                    sb.append('\n')
                }
                appendIndent(sb, indent)
                sb.append('}')
            }
            is List<*> -> {
                if (value.isEmpty()) {
                    sb.append("[]")
                    return
                }
                sb.append("[\n")
                value.forEachIndexed { i, item ->
                    appendIndent(sb, indent + 2)
                    writeValue(sb, item, indent + 2)
                    if (i < value.lastIndex) sb.append(',')
                    sb.append('\n')
                }
                appendIndent(sb, indent)
                sb.append(']')
            }
            else -> writeQuotedString(sb, value.toString())
        }
    }

    private fun appendIndent(sb: StringBuilder, count: Int) {
        repeat(count) { sb.append(' ') }
    }

    private fun writeQuotedString(sb: StringBuilder, s: String) {
        sb.append('"')
        for (ch in s) {
            when (ch) {
                '"' -> sb.append("\\\"")
                '\\' -> sb.append("\\\\")
                '\b' -> sb.append("\\b")
                '\u000C' -> sb.append("\\f")
                '\n' -> sb.append("\\n")
                '\r' -> sb.append("\\r")
                '\t' -> sb.append("\\t")
                else -> if (ch.code < 0x20) {
                    sb.append(String.format("\\u%04x", ch.code))
                } else {
                    sb.append(ch)
                }
            }
        }
        sb.append('"')
    }

    fun decode(input: String): Any? {
        val parser = Parser(input)
        val result = parser.parseValue()
        parser.skipWs()
        if (!parser.eof()) {
            throw IllegalArgumentException("Unexpected trailing characters in JSON.")
        }
        return result
    }

    private class Parser(private val s: String) {
        private var pos = 0

        fun eof(): Boolean = pos >= s.length

        fun skipWs() {
            while (pos < s.length && s[pos].isWhitespace()) pos++
        }

        fun parseValue(): Any? {
            skipWs()
            if (eof()) throw IllegalArgumentException("Unexpected end of JSON input.")
            return when (val c = s[pos]) {
                '{' -> parseObject()
                '[' -> parseArray()
                '"' -> parseString()
                't' -> parseLiteral("true", true)
                'f' -> parseLiteral("false", false)
                'n' -> parseLiteral("null", null)
                '-', in '0'..'9' -> parseNumber()
                else -> throw IllegalArgumentException("Unexpected character '$c' at index $pos.")
            }
        }

        private fun parseObject(): Map<String, Any?> {
            pos++ // '{'
            skipWs()
            val map = linkedMapOf<String, Any?>()
            if (!eof() && s[pos] == '}') {
                pos++
                return map
            }
            while (true) {
                skipWs()
                if (eof() || s[pos] != '"') {
                    throw IllegalArgumentException("Expected string key at index $pos.")
                }
                val key = parseString()
                skipWs()
                if (eof() || s[pos] != ':') {
                    throw IllegalArgumentException("Expected ':' after key '$key' at index $pos.")
                }
                pos++
                map[key] = parseValue()
                skipWs()
                if (eof()) throw IllegalArgumentException("Unterminated JSON object.")
                when (s[pos]) {
                    ',' -> pos++
                    '}' -> {
                        pos++
                        return map
                    }
                    else -> throw IllegalArgumentException("Expected ',' or '}' at index $pos.")
                }
            }
        }

        private fun parseArray(): List<Any?> {
            pos++ // '['
            skipWs()
            val list = mutableListOf<Any?>()
            if (!eof() && s[pos] == ']') {
                pos++
                return list
            }
            while (true) {
                list.add(parseValue())
                skipWs()
                if (eof()) throw IllegalArgumentException("Unterminated JSON array.")
                when (s[pos]) {
                    ',' -> pos++
                    ']' -> {
                        pos++
                        return list
                    }
                    else -> throw IllegalArgumentException("Expected ',' or ']' at index $pos.")
                }
            }
        }

        private fun parseString(): String {
            pos++ // '"'
            val sb = StringBuilder()
            while (pos < s.length) {
                val c = s[pos++]
                when (c) {
                    '"' -> return sb.toString()
                    '\\' -> {
                        if (eof()) throw IllegalArgumentException("Unterminated escape sequence.")
                        when (val esc = s[pos++]) {
                            '"' -> sb.append('"')
                            '\\' -> sb.append('\\')
                            '/' -> sb.append('/')
                            'b' -> sb.append('\b')
                            'f' -> sb.append('\u000C')
                            'n' -> sb.append('\n')
                            'r' -> sb.append('\r')
                            't' -> sb.append('\t')
                            'u' -> {
                                if (pos + 4 > s.length) {
                                    throw IllegalArgumentException("Invalid unicode escape.")
                                }
                                val hex = s.substring(pos, pos + 4)
                                sb.append(hex.toInt(16).toChar())
                                pos += 4
                            }
                            else -> throw IllegalArgumentException("Invalid escape '\\$esc'.")
                        }
                    }
                    else -> sb.append(c)
                }
            }
            throw IllegalArgumentException("Unterminated JSON string.")
        }

        private fun parseLiteral(literal: String, value: Any?): Any? {
            if (!s.startsWith(literal, pos)) {
                throw IllegalArgumentException("Invalid token at index $pos.")
            }
            pos += literal.length
            return value
        }

        private fun parseNumber(): Number {
            val start = pos
            if (s[pos] == '-') pos++
            while (pos < s.length && s[pos].isDigit()) pos++
            var isFloat = false
            if (pos < s.length && s[pos] == '.') {
                isFloat = true
                pos++
                while (pos < s.length && s[pos].isDigit()) pos++
            }
            if (pos < s.length && (s[pos] == 'e' || s[pos] == 'E')) {
                isFloat = true
                pos++
                if (pos < s.length && (s[pos] == '+' || s[pos] == '-')) pos++
                while (pos < s.length && s[pos].isDigit()) pos++
            }
            val token = s.substring(start, pos)
            return if (isFloat) token.toDouble() else token.toLong()
        }
    }
}
