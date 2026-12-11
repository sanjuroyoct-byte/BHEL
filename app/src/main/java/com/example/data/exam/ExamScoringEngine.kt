package com.example.data.exam

import com.example.data.model.BhelSubjects
import com.example.data.model.MockTestBlueprint
import com.example.data.model.PracticeQuestion
import kotlin.math.roundToInt

data class SectionScoreBreakdown(
    val subject: String,
    val totalQuestions: Int,
    val correctCount: Int,
    val incorrectCount: Int,
    val unansweredCount: Int,
    val positiveMarks: Float,
    val negativeMarksDeducted: Float,
    val netScore: Float,
    val maxScore: Float,
    val accuracyPercent: Int
)

data class ExamScoreReport(
    val totalQuestions: Int,
    val correctCount: Int,
    val incorrectCount: Int,
    val unansweredCount: Int,
    val attemptedCount: Int,
    val positiveMarks: Float,
    val negativeMarksDeducted: Float,
    val netScore: Float,
    val maxScore: Float,
    val accuracyPercent: Int,
    val sectionBreakdowns: List<SectionScoreBreakdown>,
    val wrongTopicIds: Set<String>
)

/**
 * Pure, deterministic BHEL ST exam scoring & paper-assembly engine.
 * Official pattern:
 *   - 150 Questions, 120 Minutes: Electrical Technical (100), Reasoning (20), GK (10), English (20)
 *   - Marking: +1.0 correct, -0.25 incorrect, 0.0 unanswered
 */
object ExamScoringEngine {

    const val DEFAULT_POSITIVE_MARK = 1.0f
    const val DEFAULT_NEGATIVE_MARK = 0.25f

    const val FULL_EXAM_TOTAL_QUESTIONS = 150
    const val FULL_EXAM_DURATION_MINUTES = 120
    const val FULL_EXAM_ELECTRICAL_COUNT = 100
    const val FULL_EXAM_REASONING_COUNT = 20
    const val FULL_EXAM_GK_COUNT = 10
    const val FULL_EXAM_ENGLISH_COUNT = 20

    fun evaluate(
        questions: List<PracticeQuestion>,
        answers: Map<String, Int>,
        positiveMark: Float = DEFAULT_POSITIVE_MARK,
        negativeMark: Float = DEFAULT_NEGATIVE_MARK
    ): ExamScoreReport {
        var correct = 0
        var incorrect = 0
        var unanswered = 0
        val wrongTopics = mutableSetOf<String>()

        questions.forEach { q ->
            val picked = answers[q.id]
            when {
                picked == null -> unanswered++
                picked == q.correctIndex -> correct++
                else -> {
                    incorrect++
                    wrongTopics.add(q.topicId)
                }
            }
        }

        val attempted = correct + incorrect
        val positiveMarks = roundTwoDecimals(correct * positiveMark)
        val negativeMarksDeducted = roundTwoDecimals(incorrect * negativeMark)
        val netScore = roundTwoDecimals(positiveMarks - negativeMarksDeducted)
        val maxScore = roundTwoDecimals(questions.size * positiveMark)
        val accuracyPercent = if (attempted > 0) {
            ((correct.toFloat() / attempted.toFloat()) * 100f).roundToInt().coerceIn(0, 100)
        } else 0

        val orderedSubjects = listOf(
            BhelSubjects.ELECTRICAL_ENGINEERING,
            BhelSubjects.REASONING,
            BhelSubjects.GENERAL_KNOWLEDGE,
            BhelSubjects.ENGLISH
        )
        val grouped = questions.groupBy { it.subject }
        val breakdowns = orderedSubjects.mapNotNull { subj ->
            val secQuestions = grouped[subj].orEmpty()
            if (secQuestions.isEmpty()) return@mapNotNull null
            var secCorrect = 0
            var secIncorrect = 0
            var secUnanswered = 0
            secQuestions.forEach { q ->
                val picked = answers[q.id]
                when {
                    picked == null -> secUnanswered++
                    picked == q.correctIndex -> secCorrect++
                    else -> secIncorrect++
                }
            }
            val secAttempted = secCorrect + secIncorrect
            val secPos = roundTwoDecimals(secCorrect * positiveMark)
            val secNeg = roundTwoDecimals(secIncorrect * negativeMark)
            val secNet = roundTwoDecimals(secPos - secNeg)
            val secMax = roundTwoDecimals(secQuestions.size * positiveMark)
            val secAcc = if (secAttempted > 0) {
                ((secCorrect.toFloat() / secAttempted.toFloat()) * 100f).roundToInt().coerceIn(0, 100)
            } else 0

            SectionScoreBreakdown(
                subject = subj,
                totalQuestions = secQuestions.size,
                correctCount = secCorrect,
                incorrectCount = secIncorrect,
                unansweredCount = secUnanswered,
                positiveMarks = secPos,
                negativeMarksDeducted = secNeg,
                netScore = secNet,
                maxScore = secMax,
                accuracyPercent = secAcc
            )
        }

        return ExamScoreReport(
            totalQuestions = questions.size,
            correctCount = correct,
            incorrectCount = incorrect,
            unansweredCount = unanswered,
            attemptedCount = attempted,
            positiveMarks = positiveMarks,
            negativeMarksDeducted = negativeMarksDeducted,
            netScore = netScore,
            maxScore = maxScore,
            accuracyPercent = accuracyPercent,
            sectionBreakdowns = breakdowns,
            wrongTopicIds = wrongTopics
        )
    }

    /**
     * Assembles an ordered, duplicate-free exam paper matching the requested blueprint
     * (Full 150Q BHEL pattern, Mixed Subject Test, or Topic-Wise Test).
     */
    fun buildExamPaper(
        blueprint: MockTestBlueprint,
        allQuestions: List<PracticeQuestion>
    ): List<PracticeQuestion> {
        // Explicit section quotas (e.g., Full 150-Question BHEL Pattern: 100 EE + 20 Reas + 10 GK + 20 Eng)
        if (blueprint.sectionQuotas != null && blueprint.sectionQuotas.isNotEmpty()) {
            val assembled = mutableListOf<PracticeQuestion>()
            blueprint.sectionQuotas.forEach { (subject, count) ->
                assembled.addAll(allQuestions.filter { it.subject == subject }.take(count))
            }
            return assembled
        }

        // Topic-wise test filter
        if (blueprint.topicIdFilter != null) {
            return allQuestions
                .filter { it.topicId == blueprint.topicIdFilter }
                .take(blueprint.questionCount)
        }

        // Subject-filtered test
        val pool = if (blueprint.subjectsFilter != null) {
            allQuestions.filter { it.subject in blueprint.subjectsFilter }
        } else {
            allQuestions
        }
        return pool.take(blueprint.questionCount)
    }

    fun serializeAnswers(answers: Map<String, Int>): String =
        answers.entries.joinToString(";") { (qId, opt) -> "$qId=$opt" }

    fun deserializeAnswers(serialized: String): Map<String, Int> {
        if (serialized.isBlank()) return emptyMap()
        return serialized.split(";")
            .mapNotNull { entry ->
                val parts = entry.split("=")
                if (parts.size == 2) {
                    val idx = parts[1].toIntOrNull()
                    if (idx != null) parts[0] to idx else null
                } else null
            }
            .toMap()
    }

    fun serializeIdList(ids: Collection<String>): String = ids.joinToString(",")

    fun deserializeIdList(serialized: String): List<String> =
        serialized.split(",").map { it.trim() }.filter { it.isNotEmpty() }

    private fun roundTwoDecimals(value: Float): Float =
        (value * 100f).roundToInt() / 100f
}
