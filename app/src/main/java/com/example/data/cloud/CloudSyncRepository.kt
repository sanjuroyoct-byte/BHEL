package com.example.data.cloud

import android.content.Context
import com.example.data.model.AiTeacherProgressEntity
import com.example.data.model.AiWeakConceptEntity
import com.example.data.model.MistakeNoteEntity
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.StudySessionLogEntity
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.UserPreferences
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class CloudSyncRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        resolveFirestoreInstance(context.applicationContext)
    )

    private fun requireUserId(expectedUserId: String): String {
        val signedInUid = auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
        check(signedInUid.isNotBlank()) { "Signed-in user ID must not be blank." }
        check(signedInUid == expectedUserId) { "Signed-in user changed; refusing cross-user cloud operation." }
        return signedInUid
    }

    fun observeProfile(userId: String): Flow<CloudUserProfile?> = flow {
        val uid = requireUserId(userId)
        val path = "users/$uid"
        emitAll(
            db.collection("users").document(uid)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(
                            CloudUserProfile::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    } else null
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val toLog = firestoreError ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(toLog, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    suspend fun pullFullSnapshot(userId: String): Result<CloudFullSnapshot> {
        var activePath = "users/$userId"
        return try {
            val uid = requireUserId(userId)
            val userRef = db.collection("users").document(uid)

            activePath = userRef.path
            val profileDoc = userRef.get().await()
            val profile = if (profileDoc.exists()) {
                profileDoc.toObject(
                    CloudUserProfile::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            } else null

            activePath = "users/$uid/subtopic_progress"
            val subtopics = userRef.collection("subtopic_progress").get().await()
                .toObjects(
                    CloudSubtopicProgress::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )

            activePath = "users/$uid/planner_progress"
            val plannerTasks = userRef.collection("planner_progress").get().await()
                .toObjects(
                    CloudPlannerTask::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )

            activePath = "users/$uid/mock_results"
            val mockResults = userRef.collection("mock_results").get().await()
                .toObjects(
                    CloudMockTestResult::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )

            activePath = "users/$uid/mistake_notes"
            val mistakeNotes = userRef.collection("mistake_notes").get().await()
                .toObjects(
                    CloudMistakeNote::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )

            activePath = "users/$uid/study_logs"
            val studyLogs = userRef.collection("study_logs").get().await()
                .toObjects(
                    CloudStudySessionLog::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )

            activePath = "users/$uid/ai_teacher_progress"
            val aiProgress = userRef.collection("ai_teacher_progress").get().await()
                .toObjects(
                    CloudAiTeacherProgress::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )

            activePath = "users/$uid/ai_weak_concepts"
            val aiWeakConcepts = userRef.collection("ai_weak_concepts").get().await()
                .toObjects(
                    CloudAiWeakConcept::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )

            Result.success(
                CloudFullSnapshot(
                    profile = profile,
                    subtopics = subtopics,
                    plannerTasks = plannerTasks,
                    mockResults = mockResults,
                    mistakeNotes = mistakeNotes,
                    studyLogs = studyLogs,
                    aiTeacherProgress = aiProgress,
                    aiWeakConcepts = aiWeakConcepts
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, activePath)
            Result.failure(e)
        }
    }

    suspend fun pushLocalSnapshot(
        userId: String,
        email: String?,
        photoUrl: String?,
        preferences: UserPreferences,
        subtopics: List<SyllabusSubtopicEntity>,
        plannerTasks: List<PlannerTaskEntity>,
        mockResults: List<MockTestResultEntity>,
        mistakeNotes: List<MistakeNoteEntity>,
        studyLogs: List<StudySessionLogEntity>,
        aiTeacherProgress: List<AiTeacherProgressEntity> = emptyList(),
        aiWeakConcepts: List<AiWeakConceptEntity> = emptyList(),
        existingCloud: CloudFullSnapshot
    ): Result<Int> {
        var activePath = "users/$userId"
        var activeOp = OperationType.WRITE
        return try {
            val uid = requireUserId(userId)
            val userRef = db.collection("users").document(uid)
            val nowMillis = System.currentTimeMillis()
            var uploadedCount = 0

            // 1. Upsert UserProfile (preserve immutable createdAt & userId on update)
            activePath = userRef.path
            val safeName = preferences.candidateName.trim().ifBlank { "BHEL Aspirant" }.take(80)
            val safeTheme = when (preferences.themeMode.key) {
                "light", "dark", "system" -> preferences.themeMode.key
                else -> "light"
            }
            val safeExamDay = preferences.targetExamEpochDay.coerceIn(19000L, 30000L)
            val safeDailyMins = preferences.dailyTargetMinutes.coerceIn(120, 720).toLong()
            val safeLastTopic = preferences.lastTopicId.trim().ifBlank { "ee_01_basic_ee" }.take(80)
            val safePlannerStart = preferences.plannerStartEpochDay.coerceIn(0L, 30000L)
            val safeEmail = email?.trim()?.takeIf { it.isNotEmpty() }?.take(160)
            val safePhoto = photoUrl?.trim()?.takeIf { it.isNotEmpty() }?.take(500)

            if (existingCloud.profile == null) {
                activeOp = OperationType.CREATE
                val createProfile = mutableMapOf<String, Any?>(
                    "userId" to uid,
                    "candidateName" to safeName,
                    "email" to safeEmail,
                    "photoUrl" to safePhoto,
                    "themeMode" to safeTheme,
                    "targetExamEpochDay" to safeExamDay,
                    "dailyTargetMinutes" to safeDailyMins,
                    "lastTopicId" to safeLastTopic,
                    "plannerStartEpochDay" to safePlannerStart,
                    "lastSyncedEpochMillis" to nowMillis,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                userRef.set(createProfile).await()
            } else {
                activeOp = OperationType.UPDATE
                val updateProfile = mutableMapOf<String, Any?>(
                    "candidateName" to safeName,
                    "email" to safeEmail,
                    "photoUrl" to safePhoto,
                    "themeMode" to safeTheme,
                    "targetExamEpochDay" to safeExamDay,
                    "dailyTargetMinutes" to safeDailyMins,
                    "lastTopicId" to safeLastTopic,
                    "plannerStartEpochDay" to safePlannerStart,
                    "lastSyncedEpochMillis" to nowMillis,
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                userRef.update(updateProfile).await()
            }
            uploadedCount++

            // 2. Sync modified subtopics (only those with user activity or already in cloud)
            val cloudSubById = existingCloud.subtopics.associateBy { it.id }
            val subCol = userRef.collection("subtopic_progress")
            subtopics.forEach { sub ->
                val docId = sanitizeDocId(sub.id)
                val existing = cloudSubById[docId]
                val hasActivity = sub.isCompleted || sub.needsRevision || sub.isWeak ||
                    sub.isBookmarked || sub.personalNotes.isNotBlank()
                if (!hasActivity && existing == null) return@forEach

                val needsPush = existing == null ||
                    sub.lastUpdatedMillis > existing.clientUpdatedAt ||
                    sub.isCompleted != existing.completed ||
                    sub.needsRevision != existing.needsRevision ||
                    sub.isWeak != existing.weak ||
                    sub.isBookmarked != existing.bookmarked ||
                    sub.personalNotes.take(4000) != existing.personalNotes

                if (needsPush) {
                    val docRef = subCol.document(docId)
                    activePath = docRef.path
                    val clientTs = sub.lastUpdatedMillis.coerceAtLeast(nowMillis)
                    if (existing == null) {
                        activeOp = OperationType.CREATE
                        docRef.set(
                            mapOf(
                                "topicId" to sub.topicId.take(80).ifBlank { "ee_01_basic" },
                                "completed" to sub.isCompleted,
                                "needsRevision" to sub.needsRevision,
                                "weak" to sub.isWeak,
                                "bookmarked" to sub.isBookmarked,
                                "personalNotes" to sub.personalNotes.take(4000),
                                "clientUpdatedAt" to clientTs,
                                "createdAt" to FieldValue.serverTimestamp(),
                                "updatedAt" to FieldValue.serverTimestamp()
                            )
                        ).await()
                    } else {
                        activeOp = OperationType.UPDATE
                        docRef.update(
                            mapOf(
                                "completed" to sub.isCompleted,
                                "needsRevision" to sub.needsRevision,
                                "weak" to sub.isWeak,
                                "bookmarked" to sub.isBookmarked,
                                "personalNotes" to sub.personalNotes.take(4000),
                                "clientUpdatedAt" to clientTs,
                                "updatedAt" to FieldValue.serverTimestamp()
                            )
                        ).await()
                    }
                    uploadedCount++
                }
            }

            // 3. Sync modified planner tasks
            val cloudPlannerById = existingCloud.plannerTasks.associateBy { it.id }
            val plannerCol = userRef.collection("planner_progress")
            plannerTasks.forEach { task ->
                val docId = sanitizeDocId(task.id)
                val existing = cloudPlannerById[docId]
                val hasActivity = task.isCompleted ||
                    task.testScoreCorrect != null ||
                    task.revisionStatus != "NOT_STARTED" ||
                    task.isRescheduled ||
                    task.taskType == "WEAK_REVISION"
                if (!hasActivity && existing == null) return@forEach

                val needsPush = existing == null ||
                    task.lastUpdatedMillis > existing.clientUpdatedAt ||
                    task.isCompleted != existing.completed ||
                    task.revisionStatus != existing.revisionStatus ||
                    task.dayNumber.toLong() != existing.dayNumber ||
                    task.testScoreCorrect?.toLong() != existing.testScoreCorrect

                if (needsPush) {
                    val docRef = plannerCol.document(docId)
                    activePath = docRef.path
                    val safeType = when (task.taskType) {
                        "CORE_STUDY", "SPACED_REVISION", "WEAK_REVISION", "WEEKLY_TEST" -> task.taskType
                        else -> "CORE_STUDY"
                    }
                    val safeRev = when (task.revisionStatus) {
                        "NOT_STARTED", "FIRST_PASS", "SPACED_DUE", "WEAK_REVISION", "REVISED" -> task.revisionStatus
                        else -> "NOT_STARTED"
                    }
                    val safeScoreCorrect = task.testScoreCorrect?.coerceIn(0, 500)?.toLong()
                    val safeScoreTotal = task.testScoreTotal?.coerceIn(1, 500)?.toLong()
                    val clientTs = task.lastUpdatedMillis.coerceAtLeast(nowMillis)

                    if (existing == null) {
                        activeOp = OperationType.CREATE
                        val payload = mutableMapOf<String, Any?>(
                            "dayNumber" to task.dayNumber.coerceIn(1, 500).toLong(),
                            "sortOrder" to task.sortOrder.coerceIn(0, 200).toLong(),
                            "subject" to task.subject.take(80).ifBlank { "Electrical Engineering" },
                            "topicId" to task.topicId.take(80).ifBlank { "ee_01_basic" },
                            "topicTitle" to task.topicTitle.take(120).ifBlank { "Topic" },
                            "subtopicId" to task.subtopicId.take(100).ifBlank { "sub_01" },
                            "subtopicTitle" to task.subtopicTitle.take(200).ifBlank { "Subtopic" },
                            "durationMinutes" to task.durationMinutes.coerceIn(5, 360).toLong(),
                            "taskType" to safeType,
                            "spacedLabel" to task.spacedLabel.take(60),
                            "completed" to task.isCompleted,
                            "testScoreCorrect" to safeScoreCorrect,
                            "testScoreTotal" to safeScoreTotal,
                            "revisionStatus" to safeRev,
                            "rescheduled" to task.isRescheduled,
                            "clientUpdatedAt" to clientTs,
                            "createdAt" to FieldValue.serverTimestamp(),
                            "updatedAt" to FieldValue.serverTimestamp()
                        ).filterValues { it != null }
                        docRef.set(payload).await()
                    } else {
                        activeOp = OperationType.UPDATE
                        val payload = mutableMapOf<String, Any?>(
                            "dayNumber" to task.dayNumber.coerceIn(1, 500).toLong(),
                            "sortOrder" to task.sortOrder.coerceIn(0, 200).toLong(),
                            "durationMinutes" to task.durationMinutes.coerceIn(5, 360).toLong(),
                            "spacedLabel" to task.spacedLabel.take(60),
                            "completed" to task.isCompleted,
                            "testScoreCorrect" to safeScoreCorrect,
                            "testScoreTotal" to safeScoreTotal,
                            "revisionStatus" to safeRev,
                            "rescheduled" to task.isRescheduled,
                            "clientUpdatedAt" to clientTs,
                            "updatedAt" to FieldValue.serverTimestamp()
                        ).filterValues { it != null }
                        docRef.update(payload).await()
                    }
                    uploadedCount++
                }
            }

            // 4. Sync immutable mock test results (CREATE ONLY; never overwrite existing attempts)
            val existingMockIds = existingCloud.mockResults.map { it.id }.toSet()
            val mockCol = userRef.collection("mock_results")
            mockResults.forEach { res ->
                val attemptId = sanitizeDocId(
                    res.attemptKey.ifBlank { "legacy_${res.testId}_${res.timestampMillis}" }
                )
                if (attemptId in existingMockIds) return@forEach
                val docRef = mockCol.document(attemptId)
                activePath = docRef.path
                activeOp = OperationType.CREATE
                docRef.set(
                    mapOf(
                        "testId" to res.testId.take(80).ifBlank { "mock_test" },
                        "testTitle" to res.testTitle.take(140).ifBlank { "BHEL Mock Test" },
                        "totalQuestions" to res.totalQuestions.coerceIn(1, 250).toLong(),
                        "correctCount" to res.correctCount.coerceIn(0, 250).toLong(),
                        "wrongCount" to res.wrongCount.coerceIn(0, 250).toLong(),
                        "unattemptedCount" to res.unattemptedCount.coerceIn(0, 250).toLong(),
                        "netScore" to res.netScore.toDouble().coerceIn(-100.0, 250.0),
                        "maxScore" to res.maxScore.toDouble().coerceIn(1.0, 250.0),
                        "negativeMarksDeducted" to res.negativeMarksDeducted.toDouble().coerceIn(0.0, 100.0),
                        "accuracyPercent" to res.accuracyPercent.coerceIn(0, 100).toLong(),
                        "durationSeconds" to res.durationSeconds.coerceIn(0, 18000).toLong(),
                        "dayKey" to res.dayKey.take(20).ifBlank { "2026-01-01" },
                        "clientTimestampMillis" to res.timestampMillis.coerceAtLeast(0L),
                        "questionIdsSerialized" to res.questionIdsSerialized.take(12000),
                        "answersSerialized" to res.answersSerialized.take(12000),
                        "markedForReviewSerialized" to res.markedForReviewSerialized.take(12000),
                        "autoSubmitted" to res.autoSubmitted,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
                uploadedCount++
            }

            // 5. Sync mistake notebook entries
            val cloudMistakesById = existingCloud.mistakeNotes.associateBy { it.id }
            val mistakeCol = userRef.collection("mistake_notes")
            mistakeNotes.forEach { note ->
                val docId = sanitizeDocId(note.questionId)
                val existing = cloudMistakesById[docId]
                val needsPush = existing == null ||
                    note.wrongCount.toLong() != existing.wrongCount ||
                    note.retestCorrectCount.toLong() != existing.retestCorrectCount ||
                    note.isResolved != existing.resolved ||
                    note.personalNote.take(2000) != existing.personalNote

                if (needsPush) {
                    val docRef = mistakeCol.document(docId)
                    activePath = docRef.path
                    if (existing == null) {
                        activeOp = OperationType.CREATE
                        docRef.set(
                            mapOf(
                                "topicId" to note.topicId.take(80).ifBlank { "ee_01_basic" },
                                "subject" to note.subject.take(80).ifBlank { "Electrical Engineering" },
                                "wrongCount" to note.wrongCount.coerceIn(1, 1000).toLong(),
                                "retestCorrectCount" to note.retestCorrectCount.coerceIn(0, 1000).toLong(),
                                "lastWrongOptionIndex" to note.lastWrongOptionIndex.coerceIn(0, 10).toLong(),
                                "resolved" to note.isResolved,
                                "personalNote" to note.personalNote.take(2000),
                                "lastMistakeDayKey" to note.lastMistakeDayKey.take(20),
                                "lastMistakeMillis" to note.lastMistakeMillis.coerceAtLeast(0L),
                                "lastRetestedMillis" to note.lastRetestedMillis.coerceAtLeast(0L),
                                "createdAt" to FieldValue.serverTimestamp(),
                                "updatedAt" to FieldValue.serverTimestamp()
                            )
                        ).await()
                    } else {
                        activeOp = OperationType.UPDATE
                        docRef.update(
                            mapOf(
                                "wrongCount" to note.wrongCount.coerceIn(1, 1000).toLong(),
                                "retestCorrectCount" to note.retestCorrectCount.coerceIn(0, 1000).toLong(),
                                "lastWrongOptionIndex" to note.lastWrongOptionIndex.coerceIn(0, 10).toLong(),
                                "resolved" to note.isResolved,
                                "personalNote" to note.personalNote.take(2000),
                                "lastMistakeDayKey" to note.lastMistakeDayKey.take(20),
                                "lastMistakeMillis" to note.lastMistakeMillis.coerceAtLeast(0L),
                                "lastRetestedMillis" to note.lastRetestedMillis.coerceAtLeast(0L),
                                "updatedAt" to FieldValue.serverTimestamp()
                            )
                        ).await()
                    }
                    uploadedCount++
                }
            }

            // 6. Sync study session logs (most recent 120 logs to stay lightweight)
            val existingLogIds = existingCloud.studyLogs.map { it.id }.toSet()
            val logCol = userRef.collection("study_logs")
            studyLogs.take(120).forEach { log ->
                val logId = sanitizeDocId(
                    "log_${log.epochDay}_${log.source}_${log.timestampMillis}"
                )
                if (logId in existingLogIds) return@forEach
                val docRef = logCol.document(logId)
                activePath = docRef.path
                activeOp = OperationType.CREATE
                val safeSource = when (log.source) {
                    "STUDY_BLOCK", "PLANNER_TASK", "MOCK_TEST", "FOCUS_TIMER", "MANUAL_LOG", "AI_TEACHER" -> log.source
                    else -> "MANUAL_LOG"
                }
                docRef.set(
                    mapOf(
                        "dayKey" to log.dayKey.take(20).ifBlank { "2026-01-01" },
                        "epochDay" to log.epochDay.coerceIn(19000L, 30000L),
                        "minutesStudied" to log.minutesStudied.coerceIn(1, 720).toLong(),
                        "subject" to log.subject.take(80).ifBlank { "Electrical Engineering" },
                        "topicId" to log.topicId.take(80),
                        "source" to safeSource,
                        "referenceId" to log.referenceId.take(120),
                        "clientTimestampMillis" to log.timestampMillis.coerceAtLeast(0L),
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
                uploadedCount++
            }

            // 7. Sync Personal AI Teacher & Topic Mastery progress
            val cloudAiProgById = existingCloud.aiTeacherProgress.associateBy { it.id }
            val aiProgCol = userRef.collection("ai_teacher_progress")
            aiTeacherProgress.forEach { prog ->
                val docId = sanitizeDocId(prog.subtopicId)
                val existing = cloudAiProgById[docId]
                val needsPush = existing == null ||
                    prog.lastStudiedMillis > existing.clientUpdatedAt ||
                    prog.currentStep.toLong() != existing.currentStep ||
                    prog.completedStepsCsv != existing.completedStepsCsv ||
                    prog.isMastered != existing.mastered ||
                    prog.understandingConfirmed != existing.understandingConfirmed ||
                    prog.lessonCompleted != existing.lessonCompleted ||
                    prog.conceptTestPassed != existing.conceptTestPassed ||
                    prog.conceptTestBestScorePercent.toLong() != existing.conceptTestBestScorePercent ||
                    prog.masteryTestPassed != existing.masteryTestPassed ||
                    prog.masteryTestBestScorePercent.toLong() != existing.masteryTestBestScorePercent ||
                    prog.seenQuestionHashesCsv.take(3000) != existing.seenQuestionHashesCsv ||
                    prog.retentionCheckCount.toLong() != existing.retentionCheckCount ||
                    prog.needsReteachBeforeRetest != existing.needsReteachBeforeRetest

                if (needsPush) {
                    val docRef = aiProgCol.document(docId)
                    activePath = docRef.path
                    val clientTs = prog.lastStudiedMillis.coerceAtLeast(nowMillis)
                    if (existing == null) {
                        activeOp = OperationType.CREATE
                        docRef.set(
                            mapOf(
                                "topicId" to prog.topicId.take(80).ifBlank { "ee_01_basic" },
                                "subject" to prog.subject.take(80).ifBlank { "Electrical Engineering" },
                                "currentStep" to prog.currentStep.coerceIn(1, 10).toLong(),
                                "completedStepsCsv" to prog.completedStepsCsv.take(60),
                                "easyCorrectCount" to prog.easyCorrectCount.coerceIn(0, 20).toLong(),
                                "easyAttemptedCount" to prog.easyAttemptedCount.coerceIn(0, 20).toLong(),
                                "examCorrectCount" to prog.examCorrectCount.coerceIn(0, 20).toLong(),
                                "examAttemptedCount" to prog.examAttemptedCount.coerceIn(0, 20).toLong(),
                                "wrongAnswerCount" to prog.wrongAnswerCount.coerceIn(0, 500).toLong(),
                                "remedialSolvedCount" to prog.remedialSolvedCount.coerceIn(0, 500).toLong(),
                                "understandingConfirmed" to prog.understandingConfirmed,
                                "mastered" to prog.isMastered,
                                "lessonCompleted" to prog.lessonCompleted,
                                "conceptTestPassed" to prog.conceptTestPassed,
                                "conceptTestBestScorePercent" to prog.conceptTestBestScorePercent.coerceIn(0, 100).toLong(),
                                "conceptTestAttempts" to prog.conceptTestAttempts.coerceIn(0, 500).toLong(),
                                "masteryTestPassed" to prog.masteryTestPassed,
                                "masteryTestBestScorePercent" to prog.masteryTestBestScorePercent.coerceIn(0, 100).toLong(),
                                "masteryTestAttempts" to prog.masteryTestAttempts.coerceIn(0, 500).toLong(),
                                "seenQuestionHashesCsv" to prog.seenQuestionHashesCsv.take(3000),
                                "recentQuestionStemsSerialized" to prog.recentQuestionStemsSerialized.take(4000),
                                "masteredAtMillis" to prog.masteredAtMillis.coerceAtLeast(0L),
                                "nextRetentionReviewMillis" to prog.nextRetentionReviewMillis.coerceAtLeast(0L),
                                "retentionCheckCount" to prog.retentionCheckCount.coerceIn(0, 200).toLong(),
                                "lastFailedConcept" to prog.lastFailedConcept.take(160),
                                "needsReteachBeforeRetest" to prog.needsReteachBeforeRetest,
                                "clientUpdatedAt" to clientTs,
                                "createdAt" to FieldValue.serverTimestamp(),
                                "updatedAt" to FieldValue.serverTimestamp()
                            )
                        ).await()
                    } else {
                        activeOp = OperationType.UPDATE
                        docRef.update(
                            mapOf(
                                "currentStep" to prog.currentStep.coerceIn(1, 10).toLong(),
                                "completedStepsCsv" to prog.completedStepsCsv.take(60),
                                "easyCorrectCount" to prog.easyCorrectCount.coerceIn(0, 20).toLong(),
                                "easyAttemptedCount" to prog.easyAttemptedCount.coerceIn(0, 20).toLong(),
                                "examCorrectCount" to prog.examCorrectCount.coerceIn(0, 20).toLong(),
                                "examAttemptedCount" to prog.examAttemptedCount.coerceIn(0, 20).toLong(),
                                "wrongAnswerCount" to prog.wrongAnswerCount.coerceIn(0, 500).toLong(),
                                "remedialSolvedCount" to prog.remedialSolvedCount.coerceIn(0, 500).toLong(),
                                "understandingConfirmed" to prog.understandingConfirmed,
                                "mastered" to prog.isMastered,
                                "lessonCompleted" to prog.lessonCompleted,
                                "conceptTestPassed" to prog.conceptTestPassed,
                                "conceptTestBestScorePercent" to prog.conceptTestBestScorePercent.coerceIn(0, 100).toLong(),
                                "conceptTestAttempts" to prog.conceptTestAttempts.coerceIn(0, 500).toLong(),
                                "masteryTestPassed" to prog.masteryTestPassed,
                                "masteryTestBestScorePercent" to prog.masteryTestBestScorePercent.coerceIn(0, 100).toLong(),
                                "masteryTestAttempts" to prog.masteryTestAttempts.coerceIn(0, 500).toLong(),
                                "seenQuestionHashesCsv" to prog.seenQuestionHashesCsv.take(3000),
                                "recentQuestionStemsSerialized" to prog.recentQuestionStemsSerialized.take(4000),
                                "masteredAtMillis" to prog.masteredAtMillis.coerceAtLeast(0L),
                                "nextRetentionReviewMillis" to prog.nextRetentionReviewMillis.coerceAtLeast(0L),
                                "retentionCheckCount" to prog.retentionCheckCount.coerceIn(0, 200).toLong(),
                                "lastFailedConcept" to prog.lastFailedConcept.take(160),
                                "needsReteachBeforeRetest" to prog.needsReteachBeforeRetest,
                                "clientUpdatedAt" to clientTs,
                                "updatedAt" to FieldValue.serverTimestamp()
                            )
                        ).await()
                    }
                    uploadedCount++
                }
            }

            // 8. Sync Personal AI Teacher weak concepts
            val cloudWeakById = existingCloud.aiWeakConcepts.associateBy { it.id }
            val weakCol = userRef.collection("ai_weak_concepts")
            aiWeakConcepts.forEach { weak ->
                val docId = sanitizeDocId(weak.id)
                val existing = cloudWeakById[docId]
                val needsPush = existing == null ||
                    weak.lastUpdatedMillis > existing.clientUpdatedAt ||
                    weak.mistakeCount.toLong() != existing.mistakeCount ||
                    weak.isResolved != existing.resolved

                if (needsPush) {
                    val docRef = weakCol.document(docId)
                    activePath = docRef.path
                    val clientTs = weak.lastUpdatedMillis.coerceAtLeast(nowMillis)
                    if (existing == null) {
                        activeOp = OperationType.CREATE
                        docRef.set(
                            mapOf(
                                "subtopicId" to weak.subtopicId.take(100).ifBlank { "sub_01" },
                                "topicId" to weak.topicId.take(80).ifBlank { "ee_01_basic" },
                                "subject" to weak.subject.take(80).ifBlank { "Electrical Engineering" },
                                "conceptTitle" to weak.conceptTitle.take(160).ifBlank { "Concept" },
                                "mistakeSummary" to weak.mistakeSummary.take(1000),
                                "remedialTip" to weak.remedialTip.take(1500),
                                "mistakeCount" to weak.mistakeCount.coerceIn(1, 500).toLong(),
                                "resolved" to weak.isResolved,
                                "clientUpdatedAt" to clientTs,
                                "createdAt" to FieldValue.serverTimestamp(),
                                "updatedAt" to FieldValue.serverTimestamp()
                            )
                        ).await()
                    } else {
                        activeOp = OperationType.UPDATE
                        docRef.update(
                            mapOf(
                                "conceptTitle" to weak.conceptTitle.take(160).ifBlank { "Concept" },
                                "mistakeSummary" to weak.mistakeSummary.take(1000),
                                "remedialTip" to weak.remedialTip.take(1500),
                                "mistakeCount" to weak.mistakeCount.coerceIn(1, 500).toLong(),
                                "resolved" to weak.isResolved,
                                "clientUpdatedAt" to clientTs,
                                "updatedAt" to FieldValue.serverTimestamp()
                            )
                        ).await()
                    }
                    uploadedCount++
                }
            }

            Result.success(uploadedCount)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, activeOp, activePath)
            Result.failure(e)
        }
    }

    companion object {
        private val VALID_ID_REGEX = Regex("[^a-zA-Z0-9_\\-]")

        fun sanitizeDocId(raw: String): String {
            val cleaned = raw.replace(VALID_ID_REGEX, "_").take(120)
            return cleaned.ifBlank { "doc_${System.currentTimeMillis()}" }
        }

        fun resolveFirestoreDatabaseId(context: Context): String? {
            val resId = context.resources.getIdentifier(
                "firestore_database_id",
                "string",
                context.packageName
            )
            if (resId == 0) return null
            return try {
                context.getString(resId).takeIf { it.isNotBlank() }
            } catch (_: Exception) {
                null
            }
        }

        fun resolveFirestoreInstance(context: Context): FirebaseFirestore {
            val dbId = resolveFirestoreDatabaseId(context)
            return if (dbId != null) {
                FirebaseFirestore.getInstance(dbId)
            } else {
                FirebaseFirestore.getInstance()
            }
        }
    }
}
