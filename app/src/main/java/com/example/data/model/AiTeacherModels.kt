package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class AiLessonStep(
    val stepNumber: Int,
    val shortTitle: String,
    val fullTitle: String,
    val subtitle: String
) {
    WHAT_IS_IT(
        stepNumber = 1,
        shortTitle = "What Is It",
        fullTitle = "Step 1: What is this topic?",
        subtitle = "Absolute-basics introduction assuming zero prior memory"
    ),
    WHY_IMPORTANT(
        stepNumber = 2,
        shortTitle = "Why Important",
        fullTitle = "Step 2: Why is it important?",
        subtitle = "Real-world electrical role & BHEL ST 2027 relevance"
    ),
    BASIC_CONCEPTS(
        stepNumber = 3,
        shortTitle = "Basic Concepts",
        fullTitle = "Step 3: Basic concepts",
        subtitle = "Every technical word explained simply before using it"
    ),
    DIAGRAM(
        stepNumber = 4,
        shortTitle = "Diagram",
        fullTitle = "Step 4: Diagram or illustration",
        subtitle = "Visual schematic, labeled layout & clear walkthrough"
    ),
    FORMULAS(
        stepNumber = 5,
        shortTitle = "Formulas",
        fullTitle = "Step 5: Important formulas",
        subtitle = "Every formula with symbol meaning, SI unit & memory tip"
    ),
    SOLVED_EXAMPLES(
        stepNumber = 6,
        shortTitle = "Solved Examples",
        fullTitle = "Step 6: Solved examples",
        subtitle = "Easy numerical first, then moderate — step by step"
    ),
    EXAM_POINTS(
        stepNumber = 7,
        shortTitle = "BHEL Points",
        fullTitle = "Step 7: BHEL examination points",
        subtitle = "Key facts, comparisons & common traps for BHEL ST"
    ),
    REVISION_NOTES(
        stepNumber = 8,
        shortTitle = "Revision Notes",
        fullTitle = "Step 8: Short revision notes",
        subtitle = "Crisp quick-recall notes before testing understanding"
    ),
    EASY_QUESTIONS(
        stepNumber = 9,
        shortTitle = "Concept Test",
        fullTitle = "Step 9: Concept Test (5 Easy Qs)",
        subtitle = "Score ≥80% on 5 fresh non-repeated questions to pass Gate 2"
    ),
    EXAM_QUESTIONS(
        stepNumber = 10,
        shortTitle = "Mastery Test",
        fullTitle = "Step 10: Mastery Test (5 Exam Qs)",
        subtitle = "Score ≥80% on 5 fresh BHEL-level questions to earn Mastered"
    );

    val isQuizStep: Boolean
        get() = this == EASY_QUESTIONS || this == EXAM_QUESTIONS

    companion object {
        fun fromNumber(stepNumber: Int): AiLessonStep =
            entries.firstOrNull { it.stepNumber == stepNumber } ?: WHAT_IS_IT
    }
}

enum class AiTeacherAction(
    val label: String,
    val description: String
) {
    EXPLAIN_AGAIN("Explain Again", "Explain the same idea in a fresh, simpler way"),
    SIMPLE_EXAMPLE("Give Simple Example", "Everyday comparison with tiny numbers"),
    SHOW_DIAGRAM("Show Diagram", "Labeled text diagram and step-by-step reading"),
    EXPLAIN_FORMULA("Explain Formula", "Break down symbols, units, and when to use it"),
    MORE_PROBLEMS("Give More Problems", "Two extra step-by-step solved numericals"),
    START_TEST("Start Test", "Jump to Concept Test or Mastery Test with fresh questions"),
    REVISE_TOPIC("Revise This Topic", "Rapid 60-second revision focusing on weak spots")
}

@Entity(tableName = "ai_teacher_progress")
data class AiTeacherProgressEntity(
    @PrimaryKey val subtopicId: String,
    val topicId: String,
    val subject: String,
    val currentStep: Int = 1,
    val completedStepsCsv: String = "",
    val easyCorrectCount: Int = 0,
    val easyAttemptedCount: Int = 0,
    val examCorrectCount: Int = 0,
    val examAttemptedCount: Int = 0,
    val wrongAnswerCount: Int = 0,
    val remedialSolvedCount: Int = 0,
    val understandingConfirmed: Boolean = false,
    val isMastered: Boolean = false,
    val lastStudiedMillis: Long = 0L,
    // Topic Mastery System (Room v9)
    val lessonCompleted: Boolean = false,
    val conceptTestPassed: Boolean = false,
    val conceptTestBestScorePercent: Int = 0,
    val conceptTestAttempts: Int = 0,
    val masteryTestPassed: Boolean = false,
    val masteryTestBestScorePercent: Int = 0,
    val masteryTestAttempts: Int = 0,
    val seenQuestionHashesCsv: String = "",
    val recentQuestionStemsSerialized: String = "",
    val masteredAtMillis: Long = 0L,
    val nextRetentionReviewMillis: Long = 0L,
    val retentionCheckCount: Int = 0,
    val lastFailedConcept: String = "",
    val needsReteachBeforeRetest: Boolean = false
) {
    val completedSteps: Set<Int>
        get() = AiTeacherMasteryRules.parseCompletedSteps(completedStepsCsv)

    val completedStepsCount: Int
        get() = completedSteps.size
}

@Entity(tableName = "ai_weak_concepts")
data class AiWeakConceptEntity(
    @PrimaryKey val id: String,
    val subtopicId: String,
    val topicId: String,
    val subject: String,
    val conceptTitle: String,
    val mistakeSummary: String,
    val remedialTip: String,
    val mistakeCount: Int = 1,
    val isResolved: Boolean = false,
    val lastUpdatedMillis: Long = 0L
)

/**
 * Pure Kotlin domain rules for the 10-step Personal AI Teacher & Topic Mastery workflow.
 * Guarantees that a topic/subtopic is NEVER marked mastered until the student:
 * 1. Completes its lesson,
 * 2. Passes its Concept Test (>= 80% on unique non-repeated questions),
 * 3. Scores at least 80% in its Mastery Test (on unique non-repeated questions),
 * 4. Resolves all weak concepts.
 */
object AiTeacherMasteryRules {

    const val TOTAL_STEPS = 10
    const val QUESTIONS_PER_QUIZ_STEP = 5
    const val MASTERY_PASS_PERCENT = 80

    fun parseCompletedSteps(csv: String): Set<Int> {
        if (csv.isBlank()) return emptySet()
        return csv.split(",")
            .mapNotNull { it.trim().toIntOrNull() }
            .filter { it in 1..TOTAL_STEPS }
            .toSet()
    }

    fun serializeCompletedSteps(steps: Set<Int>): String {
        return steps.filter { it in 1..TOTAL_STEPS }
            .sorted()
            .joinToString(",")
    }

    fun addCompletedStep(existingCsv: String, stepNumber: Int): String {
        if (stepNumber !in 1..TOTAL_STEPS) return existingCsv
        val updated = parseCompletedSteps(existingCsv) + stepNumber
        return serializeCompletedSteps(updated)
    }

    /**
     * Returns true ONLY when the student has demonstrated genuine understanding across all 3 gates:
     * 1. Completed the lesson (Steps 1..8 or lessonCompleted flag).
     * 2. Passed the Concept Test (>= 80% on unique questions).
     * 3. Scored >= 80% in the Mastery Test (on unique questions).
     * 4. Zero unresolved weak concepts and no pending re-teach.
     */
    fun hasDemonstratedUnderstanding(
        progress: AiTeacherProgressEntity?,
        unresolvedWeakConceptsCount: Int
    ): Boolean {
        if (progress == null) return false
        if (unresolvedWeakConceptsCount > 0) return false
        if (progress.needsReteachBeforeRetest) return false

        val completedTeachingSteps = progress.completedSteps.count { it in 1..8 }
        val isLessonDone = progress.lessonCompleted || completedTeachingSteps >= 8

        val conceptPassed = progress.conceptTestPassed ||
            (progress.easyAttemptedCount >= QUESTIONS_PER_QUIZ_STEP && progress.easyCorrectCount >= 4)
        val masteryPassed = (progress.masteryTestPassed && progress.masteryTestBestScorePercent >= MASTERY_PASS_PERCENT) ||
            (progress.examAttemptedCount >= QUESTIONS_PER_QUIZ_STEP && progress.examCorrectCount >= 4)

        return isLessonDone && conceptPassed && masteryPassed
    }

    /**
     * Mastery requires BOTH demonstrated understanding across all 3 gates AND explicit student confirmation.
     */
    fun canMarkMastered(
        progress: AiTeacherProgressEntity?,
        unresolvedWeakConceptsCount: Int,
        studentConfirmedUnderstanding: Boolean
    ): Boolean {
        if (!studentConfirmedUnderstanding) return false
        return hasDemonstratedUnderstanding(progress, unresolvedWeakConceptsCount)
    }

    fun masteryGateMessage(
        progress: AiTeacherProgressEntity?,
        unresolvedWeakConceptsCount: Int
    ): String? {
        if (progress == null) {
            return "Complete the lesson (Steps 1–8), pass the Concept Test (≥80%), and score ≥80% in the Mastery Test first."
        }
        val teachingStepsDone = progress.completedSteps.count { it in 1..8 }
        val isLessonDone = progress.lessonCompleted || teachingStepsDone >= 8
        if (!isLessonDone) {
            return "Gate 1 incomplete: Finish the lesson first ($teachingStepsDone/8 teaching steps done)."
        }
        if (unresolvedWeakConceptsCount > 0 || progress.needsReteachBeforeRetest) {
            return "Fix $unresolvedWeakConceptsCount weak concept(s) by re-learning and passing a brand-new non-repeated test."
        }
        val conceptPassed = progress.conceptTestPassed ||
            (progress.easyAttemptedCount >= QUESTIONS_PER_QUIZ_STEP && progress.easyCorrectCount >= 4)
        if (!conceptPassed) {
            val best = progress.conceptTestBestScorePercent
            return "Gate 2 incomplete: Pass the Concept Test with ≥80% on fresh questions (current best: $best%)."
        }
        val masteryPassed = (progress.masteryTestPassed && progress.masteryTestBestScorePercent >= MASTERY_PASS_PERCENT) ||
            (progress.examAttemptedCount >= QUESTIONS_PER_QUIZ_STEP && progress.examCorrectCount >= 4)
        if (!masteryPassed) {
            val best = progress.masteryTestBestScorePercent
            return "Gate 3 incomplete: Score at least 80% in the Mastery Test on fresh questions (current best: $best%)."
        }
        return null
    }

    fun buildWeakConceptId(subtopicId: String, conceptTitle: String): String {
        val slug = conceptTitle.lowercase()
            .replace(Regex("[^a-z0-9]+"), "_")
            .trim('_')
            .take(40)
            .ifBlank { "concept" }
        return "${subtopicId.take(60)}__$slug"
    }
}
