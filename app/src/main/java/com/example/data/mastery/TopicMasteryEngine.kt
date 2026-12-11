package com.example.data.mastery

import com.example.data.model.AiTeacherProgressEntity
import com.example.data.model.AiWeakConceptEntity
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import java.security.MessageDigest
import kotlin.math.ceil
import kotlin.math.exp
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * The 5 canonical Topic & Subtopic Mastery States required across the entire app.
 */
enum class MasteryState(val label: String) {
    NOT_STARTED("Not Started"),
    LEARNING("Learning"),
    PRACTISING("Practising"),
    REVISION_DUE("Revision Due"),
    MASTERED("Mastered")
}

/**
 * Concrete next action type so the UI can deep-link the student directly to the right step.
 */
enum class MasteryActionType {
    START_LESSON,
    CONTINUE_LESSON,
    TAKE_CONCEPT_TEST,
    TAKE_MASTERY_TEST,
    RETEACH_WEAK_AND_RETEST,
    RETENTION_REVISION_CHECK,
    MAINTAIN_RETENTION
}

data class NextRecommendedAction(
    val type: MasteryActionType,
    val buttonLabel: String,
    val headline: String,
    val rationale: String,
    val targetSubtopicId: String,
    val targetStepNumber: Int
)

/**
 * Result of grading a Concept Test or Mastery Test strictly on NON-REPEATED questions.
 */
data class UniqueTestEvaluation(
    val totalSubmitted: Int,
    val uniqueQuestionCount: Int,
    val repeatedIgnoredCount: Int,
    val uniqueCorrectCount: Int,
    val scorePercent: Int,
    val passed: Boolean,
    val missedConceptTags: List<String>,
    val newlySeenHashes: Set<String>,
    val newlySeenStems: List<String>
)

data class SubtopicMasterySnapshot(
    val subtopicId: String,
    val topicId: String,
    val state: MasteryState,
    val lessonCompleted: Boolean,
    val conceptTestPassed: Boolean,
    val conceptTestBestScorePercent: Int,
    val masteryTestPassed: Boolean,
    val masteryTestBestScorePercent: Int,
    val uniqueQuestionsMasteredCount: Int,
    val retentionPercent: Int,
    val isRetentionDue: Boolean,
    val daysUntilNextReview: Int?,
    val unresolvedWeakConcepts: List<String>,
    val needsReteachBeforeRetest: Boolean,
    val nextAction: NextRecommendedAction
)

data class TopicMasterySnapshot(
    val topicId: String,
    val state: MasteryState,
    val notStartedCount: Int,
    val learningCount: Int,
    val practisingCount: Int,
    val revisionDueCount: Int,
    val masteredCount: Int,
    val totalSubtopics: Int,
    val masteryPercent: Int,
    val averageRetentionPercent: Int,
    val nextAction: NextRecommendedAction?
)

data class OverallMasterySummary(
    val notStartedCount: Int = 0,
    val learningCount: Int = 0,
    val practisingCount: Int = 0,
    val revisionDueCount: Int = 0,
    val masteredCount: Int = 0,
    val totalSubtopics: Int = 0,
    val averageRetentionPercent: Int = 0,
    val topRecommendedSubtopicTitle: String = "",
    val topRecommendedAction: NextRecommendedAction? = null
)

/**
 * Pure Kotlin domain engine for the BHEL ST 2027 Topic Mastery System.
 *
 * Enforces every requirement:
 * 1. Every subtopic has one of 5 states: Not Started, Learning, Practising, Revision Due, Mastered.
 * 2. A subtopic becomes Mastered ONLY after:
 *    - Completing its lesson (Steps 1-8 or manual lesson completion),
 *    - Passing its Concept Test (>= 80% on unique non-repeated questions),
 *    - Scoring at least 80% in its Mastery Test (on unique non-repeated questions),
 *    - Zero unresolved weak concepts.
 * 3. Repeated identical questions are NEVER counted toward mastery calculation.
 * 4. Genuine understanding & spaced retention are tracked over time; when retention decays past
 *    the review window, Mastered subtopics automatically move to Revision Due.
 * 5. Computes the exact Next Recommended Action for every subtopic and every topic.
 */
object TopicMasteryEngine {

    const val CONCEPT_TEST_PASS_PERCENT = 80
    const val MASTERY_TEST_PASS_PERCENT = 80
    const val MIN_UNIQUE_QUESTIONS_FOR_PASS = 4 // At least 4 unique (out of 5) required so duplicates can't game a pass
    const val MAX_STORED_HASHES = 120
    const val MAX_STORED_RECENT_STEMS = 18

    private const val MILLIS_PER_DAY = 86_400_000L
    // Spaced retention intervals in days: 3d -> 7d -> 14d -> 30d
    private val RETENTION_INTERVAL_DAYS = listOf(3, 7, 14, 30)

    /**
     * Normalizes a question stem by stripping formatting, punctuation, and extra whitespace so
     * cosmetic tweaks cannot bypass the non-repeated question guard.
     */
    fun normalizeQuestionStem(questionText: String): String {
        return questionText
            .lowercase()
            .replace(Regex("[^a-z0-9]+"), " ")
            .trim()
    }

    /**
     * Deterministic 16-character SHA-256 fingerprint of a normalized question stem.
     */
    fun questionFingerprint(questionText: String): String {
        val normalized = normalizeQuestionStem(questionText)
        if (normalized.isEmpty()) return ""
        val digest = MessageDigest.getInstance("SHA-256")
            .digest(normalized.toByteArray(Charsets.UTF_8))
        return digest.take(8).joinToString("") { "%02x".format(it) }
    }

    fun parseHashSet(csv: String): Set<String> {
        if (csv.isBlank()) return emptySet()
        return csv.split(",")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .toSet()
    }

    fun serializeHashSet(hashes: Set<String>): String {
        return hashes
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .toList()
            .takeLast(MAX_STORED_HASHES)
            .joinToString(",")
    }

    fun parseRecentStems(serialized: String): List<String> {
        if (serialized.isBlank()) return emptyList()
        return serialized.split("||")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
    }

    fun mergeRecentStems(existingSerialized: String, newStems: List<String>): String {
        val combined = LinkedHashSet<String>()
        parseRecentStems(existingSerialized).forEach { combined.add(it) }
        newStems.map { it.trim().take(160) }.filter { it.isNotEmpty() }.forEach { combined.add(it) }
        return combined.toList().takeLast(MAX_STORED_RECENT_STEMS).joinToString("||")
    }

    /**
     * Evaluates a Concept Test or Mastery Test strictly excluding any repeated identical questions
     * (both against previously seen hashes AND duplicates within the same batch).
     */
    fun evaluateUniqueTest(
        questionTextsAndTags: List<Triple<String, String, Boolean>>, // Triple(questionText, conceptTag, isCorrect)
        previouslySeenHashes: Set<String>,
        passThresholdPercent: Int = MASTERY_TEST_PASS_PERCENT
    ): UniqueTestEvaluation {
        val batchSeen = HashSet<String>()
        var uniqueCount = 0
        var repeatedIgnored = 0
        var uniqueCorrect = 0
        val missedConcepts = LinkedHashSet<String>()
        val newHashes = LinkedHashSet<String>()
        val newStems = mutableListOf<String>()

        for ((qText, conceptTag, isCorrect) in questionTextsAndTags) {
            val fp = questionFingerprint(qText)
            if (fp.isEmpty()) continue
            if (fp in previouslySeenHashes || fp in batchSeen) {
                repeatedIgnored++
                continue
            }
            batchSeen.add(fp)
            newHashes.add(fp)
            newStems.add(qText.trim().take(160))
            uniqueCount++
            if (isCorrect) {
                uniqueCorrect++
            } else {
                val cleanTag = conceptTag.trim().ifBlank { "Core Concept" }
                missedConcepts.add(cleanTag)
            }
        }

        val scorePercent = if (uniqueCount > 0) {
            ((uniqueCorrect.toDouble() / uniqueCount.toDouble()) * 100.0).roundToInt().coerceIn(0, 100)
        } else {
            0
        }

        val passed = uniqueCount >= MIN_UNIQUE_QUESTIONS_FOR_PASS && scorePercent >= passThresholdPercent

        return UniqueTestEvaluation(
            totalSubmitted = questionTextsAndTags.size,
            uniqueQuestionCount = uniqueCount,
            repeatedIgnoredCount = repeatedIgnored,
            uniqueCorrectCount = uniqueCorrect,
            scorePercent = scorePercent,
            passed = passed,
            missedConceptTags = missedConcepts.toList(),
            newlySeenHashes = newHashes,
            newlySeenStems = newStems
        )
    }

    /**
     * Computes next spaced-retention review timestamp after mastering or passing a retention check.
     */
    fun computeNextRetentionReviewMillis(nowMillis: Long, retentionCheckCount: Int): Long {
        val idx = retentionCheckCount.coerceIn(0, RETENTION_INTERVAL_DAYS.lastIndex)
        val intervalDays = RETENTION_INTERVAL_DAYS[idx]
        return nowMillis + intervalDays * MILLIS_PER_DAY
    }

    /**
     * Calculates genuine estimated memory retention (0..100%) using an exponential Ebbinghaus decay curve
     * modulated by how many spaced retention checks the student has passed.
     */
    fun computeRetentionPercent(
        progress: AiTeacherProgressEntity?,
        nowMillis: Long
    ): Int {
        if (progress == null) return 0
        val anchor = max(progress.masteredAtMillis, progress.lastStudiedMillis)
        if (anchor <= 0L) return 0
        val elapsedDays = max(0.0, (nowMillis - anchor).toDouble() / MILLIS_PER_DAY.toDouble())

        // Base strength from demonstrated performance (concept + mastery scores)
        val baseStrength = when {
            progress.masteryTestPassed -> max(80, progress.masteryTestBestScorePercent)
            progress.conceptTestPassed -> max(60, (progress.conceptTestBestScorePercent * 0.85).roundToInt())
            progress.completedSteps.isNotEmpty() -> (progress.completedSteps.size * 7).coerceIn(15, 55)
            else -> 10
        }

        // Stability grows with every passed spaced retention check
        val stabilityDays = when (progress.retentionCheckCount) {
            0 -> 7.0
            1 -> 16.0
            2 -> 32.0
            else -> 60.0
        }

        val decayed = baseStrength * exp(-elapsedDays / stabilityDays)
        return decayed.roundToInt().coerceIn(0, 100)
    }

    /**
     * Checks whether a subtopic meets ALL 3 mandatory criteria for Mastery.
     */
    fun meetsAllMasteryCriteria(
        lessonCompleted: Boolean,
        conceptTestPassed: Boolean,
        masteryTestScorePercent: Int,
        masteryTestPassed: Boolean,
        unresolvedWeakCount: Int
    ): Boolean {
        return lessonCompleted &&
            conceptTestPassed &&
            masteryTestPassed &&
            masteryTestScorePercent >= MASTERY_TEST_PASS_PERCENT &&
            unresolvedWeakCount == 0
    }

    /**
     * Resolves the exact MasteryState, retention metrics, and Next Recommended Action for one subtopic.
     */
    fun evaluateSubtopic(
        subtopic: SyllabusSubtopicEntity,
        progress: AiTeacherProgressEntity?,
        unresolvedWeakConcepts: List<AiWeakConceptEntity>,
        hasTopicPracticeAttempts: Boolean,
        nowMillis: Long = System.currentTimeMillis()
    ): SubtopicMasterySnapshot {
        val completedLessonSteps = progress?.completedSteps?.count { it in 1..8 } ?: 0
        val lessonCompleted = (progress?.lessonCompleted == true) ||
            completedLessonSteps >= 8 ||
            subtopic.isCompleted

        val conceptTestPassed = progress?.conceptTestPassed == true &&
            (progress.conceptTestBestScorePercent >= CONCEPT_TEST_PASS_PERCENT)
        val conceptScore = progress?.conceptTestBestScorePercent ?: 0

        val masteryTestPassed = progress?.masteryTestPassed == true &&
            (progress.masteryTestBestScorePercent >= MASTERY_TEST_PASS_PERCENT)
        val masteryScore = progress?.masteryTestBestScorePercent ?: 0

        val unresolvedTitles = unresolvedWeakConcepts.map { it.conceptTitle }
        val unresolvedCount = unresolvedTitles.size
        val needsReteach = (progress?.needsReteachBeforeRetest == true) || unresolvedCount > 0

        val retentionPct = computeRetentionPercent(progress, nowMillis)
        val nextReviewAt = progress?.nextRetentionReviewMillis ?: 0L
        val isRetentionOverdue = (progress?.isMastered == true || masteryTestPassed) &&
            nextReviewAt > 0L && nowMillis >= nextReviewAt

        val daysUntilReview = if (nextReviewAt > 0L && (progress?.isMastered == true || masteryTestPassed)) {
            if (nowMillis >= nextReviewAt) 0
            else ceil((nextReviewAt - nowMillis).toDouble() / MILLIS_PER_DAY.toDouble()).toInt()
        } else null

        val qualifiesForMastered = meetsAllMasteryCriteria(
            lessonCompleted = lessonCompleted,
            conceptTestPassed = conceptTestPassed,
            masteryTestScorePercent = masteryScore,
            masteryTestPassed = masteryTestPassed,
            unresolvedWeakCount = unresolvedCount
        ) && !isRetentionOverdue && !subtopic.needsRevision && !needsReteach

        val hasStartedPractising = (progress?.conceptTestAttempts ?: 0) > 0 ||
            (progress?.masteryTestAttempts ?: 0) > 0 ||
            (progress?.easyAttemptedCount ?: 0) > 0 ||
            (progress?.examAttemptedCount ?: 0) > 0 ||
            lessonCompleted ||
            hasTopicPracticeAttempts

        val hasStartedLearning = completedLessonSteps > 0 ||
            (progress?.currentStep ?: 1) > 1 ||
            (progress?.lastStudiedMillis ?: 0L) > 0L ||
            subtopic.personalNotes.isNotBlank()

        val state = when {
            // Revision Due takes priority whenever weak concepts exist, retention decayed, or manually flagged
            subtopic.needsRevision || subtopic.isWeak || isRetentionOverdue || needsReteach ->
                MasteryState.REVISION_DUE

            // Mastered ONLY when all 3 criteria are verified & retention is fresh
            qualifiesForMastered ->
                MasteryState.MASTERED

            // Practising once lesson is complete or tests have begun
            hasStartedPractising ->
                MasteryState.PRACTISING

            // Learning once student has begun reading/studying the lesson
            hasStartedLearning ->
                MasteryState.LEARNING

            else ->
                MasteryState.NOT_STARTED
        }

        val uniqueCount = parseHashSet(progress?.seenQuestionHashesCsv.orEmpty()).size
        val nextStepToRead = (1..8).firstOrNull { step ->
            progress == null || step !in progress.completedSteps
        } ?: 8

        val nextAction = when {
            needsReteach || unresolvedCount > 0 -> {
                val weakLabel = unresolvedTitles.firstOrNull()
                    ?: progress?.lastFailedConcept?.takeIf { it.isNotBlank() }
                    ?: subtopic.title
                NextRecommendedAction(
                    type = MasteryActionType.RETEACH_WEAK_AND_RETEST,
                    buttonLabel = "Re-Teach & New Test",
                    headline = "Fix weak concept: $weakLabel",
                    rationale = "Re-learn with a fresh analogy, then take a brand-new non-repeated test.",
                    targetSubtopicId = subtopic.id,
                    targetStepNumber = if (!conceptTestPassed) 9 else 10
                )
            }

            isRetentionOverdue || (subtopic.needsRevision && lessonCompleted) -> {
                NextRecommendedAction(
                    type = MasteryActionType.RETENTION_REVISION_CHECK,
                    buttonLabel = "Retention Check",
                    headline = "Revision due — verify retention (${retentionPct}%)",
                    rationale = "Take a fresh non-repeated Mastery Test (≥80%) to restore Mastered status.",
                    targetSubtopicId = subtopic.id,
                    targetStepNumber = 10
                )
            }

            state == MasteryState.NOT_STARTED -> {
                NextRecommendedAction(
                    type = MasteryActionType.START_LESSON,
                    buttonLabel = "Start Lesson",
                    headline = "Begin Step 1 from absolute basics",
                    rationale = "Complete Steps 1–8 first before attempting the Concept Test.",
                    targetSubtopicId = subtopic.id,
                    targetStepNumber = 1
                )
            }

            !lessonCompleted -> {
                NextRecommendedAction(
                    type = MasteryActionType.CONTINUE_LESSON,
                    buttonLabel = "Continue Step $nextStepToRead",
                    headline = "Finish lesson ($completedLessonSteps/8 steps done)",
                    rationale = "Complete all 8 teaching steps to unlock the Concept Test.",
                    targetSubtopicId = subtopic.id,
                    targetStepNumber = nextStepToRead
                )
            }

            !conceptTestPassed -> {
                NextRecommendedAction(
                    type = MasteryActionType.TAKE_CONCEPT_TEST,
                    buttonLabel = "Take Concept Test",
                    headline = if (conceptScore > 0) {
                        "Pass Concept Test (Best: $conceptScore%, need ≥80%)"
                    } else {
                        "Pass Concept Test (5 fresh questions, ≥80%)"
                    },
                    rationale = "Step 2 of Mastery: prove basic understanding on non-repeated questions.",
                    targetSubtopicId = subtopic.id,
                    targetStepNumber = 9
                )
            }

            !masteryTestPassed -> {
                NextRecommendedAction(
                    type = MasteryActionType.TAKE_MASTERY_TEST,
                    buttonLabel = "Take Mastery Test",
                    headline = if (masteryScore > 0) {
                        "Score ≥80% in Mastery Test (Best: $masteryScore%)"
                    } else {
                        "Pass Mastery Test (5 fresh BHEL-level Qs, ≥80%)"
                    },
                    rationale = "Final gate to earn Mastered badge — unique questions only.",
                    targetSubtopicId = subtopic.id,
                    targetStepNumber = 10
                )
            }

            else -> {
                val daysText = daysUntilReview?.let { d -> "Next retention check in $d day${if (d == 1) "" else "s"}" }
                    ?: "Retention strong ($retentionPct%)"
                NextRecommendedAction(
                    type = MasteryActionType.MAINTAIN_RETENTION,
                    buttonLabel = "Quick Revise",
                    headline = "Mastered · $daysText",
                    rationale = "Keep retention above 80% with quick spaced revision.",
                    targetSubtopicId = subtopic.id,
                    targetStepNumber = 8
                )
            }
        }

        return SubtopicMasterySnapshot(
            subtopicId = subtopic.id,
            topicId = subtopic.topicId,
            state = state,
            lessonCompleted = lessonCompleted,
            conceptTestPassed = conceptTestPassed,
            conceptTestBestScorePercent = conceptScore,
            masteryTestPassed = masteryTestPassed,
            masteryTestBestScorePercent = masteryScore,
            uniqueQuestionsMasteredCount = uniqueCount,
            retentionPercent = retentionPct,
            isRetentionDue = isRetentionOverdue || subtopic.needsRevision,
            daysUntilNextReview = daysUntilReview,
            unresolvedWeakConcepts = unresolvedTitles,
            needsReteachBeforeRetest = needsReteach,
            nextAction = nextAction
        )
    }

    /**
     * Computes mastery snapshots for all subtopics, all topics, and the overall summary.
     */
    fun computeAll(
        topics: List<SyllabusTopicEntity>,
        subtopics: List<SyllabusSubtopicEntity>,
        aiProgressList: List<AiTeacherProgressEntity>,
        weakConcepts: List<AiWeakConceptEntity>,
        practiceAttempts: List<PracticeAttemptEntity>,
        nowMillis: Long = System.currentTimeMillis()
    ): Triple<Map<String, SubtopicMasterySnapshot>, Map<String, TopicMasterySnapshot>, OverallMasterySummary> {
        val progressBySubId = aiProgressList.associateBy { it.subtopicId }
        val unresolvedWeakBySubId = weakConcepts
            .filter { !it.isResolved }
            .groupBy { it.subtopicId }
        val practicedTopicIds = practiceAttempts.map { it.topicId }.toSet()

        val subSnapshots = LinkedHashMap<String, SubtopicMasterySnapshot>(subtopics.size)
        for (sub in subtopics) {
            val snap = evaluateSubtopic(
                subtopic = sub,
                progress = progressBySubId[sub.id],
                unresolvedWeakConcepts = unresolvedWeakBySubId[sub.id].orEmpty(),
                hasTopicPracticeAttempts = sub.topicId in practicedTopicIds && sub.isCompleted,
                nowMillis = nowMillis
            )
            subSnapshots[sub.id] = snap
        }

        val subsByTopic = subtopics.groupBy { it.topicId }
        val topicSnapshots = LinkedHashMap<String, TopicMasterySnapshot>(topics.size)

        for (topic in topics) {
            val topicSubs = subsByTopic[topic.id].orEmpty().sortedBy { it.sortOrder }
            val snaps = topicSubs.mapNotNull { subSnapshots[it.id] }
            val notStarted = snaps.count { it.state == MasteryState.NOT_STARTED }
            val learning = snaps.count { it.state == MasteryState.LEARNING }
            val practising = snaps.count { it.state == MasteryState.PRACTISING }
            val revDue = snaps.count { it.state == MasteryState.REVISION_DUE }
            val mastered = snaps.count { it.state == MasteryState.MASTERED }
            val total = snaps.size

            val topicState = when {
                total == 0 -> MasteryState.NOT_STARTED
                mastered == total -> MasteryState.MASTERED
                revDue > 0 || topic.needsRevision || topic.isWeak -> MasteryState.REVISION_DUE
                practising > 0 || mastered > 0 -> MasteryState.PRACTISING
                learning > 0 -> MasteryState.LEARNING
                else -> MasteryState.NOT_STARTED
            }

            val masteryPct = if (total > 0) ((mastered.toFloat() / total.toFloat()) * 100f).roundToInt() else 0
            val activeRetentionSnaps = snaps.filter { it.retentionPercent > 0 }
            val avgRetention = if (activeRetentionSnaps.isNotEmpty()) {
                activeRetentionSnaps.map { it.retentionPercent }.average().roundToInt()
            } else 0

            // Choose highest-priority Next Recommended Action for this topic:
            // 1. Re-teach weak / failed test  2. Retention Revision Due  3. Ready for Mastery Test
            // 4. Ready for Concept Test       5. Continue Learning       6. Start Next Not Started  7. Maintain Retention
            val prioritizedSubSnap = snaps.firstOrNull { it.nextAction.type == MasteryActionType.RETEACH_WEAK_AND_RETEST }
                ?: snaps.firstOrNull { it.nextAction.type == MasteryActionType.RETENTION_REVISION_CHECK }
                ?: snaps.firstOrNull { it.nextAction.type == MasteryActionType.TAKE_MASTERY_TEST }
                ?: snaps.firstOrNull { it.nextAction.type == MasteryActionType.TAKE_CONCEPT_TEST }
                ?: snaps.firstOrNull { it.nextAction.type == MasteryActionType.CONTINUE_LESSON }
                ?: snaps.firstOrNull { it.nextAction.type == MasteryActionType.START_LESSON }
                ?: snaps.firstOrNull()

            topicSnapshots[topic.id] = TopicMasterySnapshot(
                topicId = topic.id,
                state = topicState,
                notStartedCount = notStarted,
                learningCount = learning,
                practisingCount = practising,
                revisionDueCount = revDue,
                masteredCount = mastered,
                totalSubtopics = total,
                masteryPercent = masteryPct,
                averageRetentionPercent = avgRetention,
                nextAction = prioritizedSubSnap?.nextAction
            )
        }

        val allSnaps = subSnapshots.values
        val subById = subtopics.associateBy { it.id }
        val topSubSnap = allSnaps.firstOrNull { it.nextAction.type == MasteryActionType.RETEACH_WEAK_AND_RETEST }
            ?: allSnaps.firstOrNull { it.nextAction.type == MasteryActionType.RETENTION_REVISION_CHECK }
            ?: allSnaps.firstOrNull { it.nextAction.type == MasteryActionType.TAKE_MASTERY_TEST }
            ?: allSnaps.firstOrNull { it.nextAction.type == MasteryActionType.TAKE_CONCEPT_TEST }
            ?: allSnaps.firstOrNull { it.nextAction.type == MasteryActionType.CONTINUE_LESSON }
            ?: allSnaps.firstOrNull { it.nextAction.type == MasteryActionType.START_LESSON }
            ?: allSnaps.firstOrNull()

        val activeRetentions = allSnaps.filter { it.retentionPercent > 0 }
        val overallAvgRetention = if (activeRetentions.isNotEmpty()) {
            activeRetentions.map { it.retentionPercent }.average().roundToInt()
        } else 0

        val overallSummary = OverallMasterySummary(
            notStartedCount = allSnaps.count { it.state == MasteryState.NOT_STARTED },
            learningCount = allSnaps.count { it.state == MasteryState.LEARNING },
            practisingCount = allSnaps.count { it.state == MasteryState.PRACTISING },
            revisionDueCount = allSnaps.count { it.state == MasteryState.REVISION_DUE },
            masteredCount = allSnaps.count { it.state == MasteryState.MASTERED },
            totalSubtopics = allSnaps.size,
            averageRetentionPercent = overallAvgRetention,
            topRecommendedSubtopicTitle = topSubSnap?.let { subById[it.subtopicId]?.title }.orEmpty(),
            topRecommendedAction = topSubSnap?.nextAction
        )

        return Triple(subSnapshots, topicSnapshots, overallSummary)
    }
}
