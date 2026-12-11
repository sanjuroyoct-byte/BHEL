package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ai.AiRemedialLesson
import com.example.data.ai.AiTeacherQuestion
import com.example.ui.AiTeacherSessionState
import com.example.ui.components.BhelCard
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MetricPillBadge
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

@Composable
fun AiTeacherQuizSection(
    isExamLevel: Boolean,
    questions: List<AiTeacherQuestion>,
    session: AiTeacherSessionState,
    onSelectOption: (question: AiTeacherQuestion, optionIndex: Int, questionIndex: Int) -> Unit,
    onSelectRemedialOption: (Int) -> Unit,
    onRetryRemedial: () -> Unit,
    onAdvanceQuestion: () -> Unit,
    onMoveToExamStep: () -> Unit,
    onRegenerateQuiz: () -> Unit,
    onLaunchBrandNewRetest: () -> Unit = onRegenerateQuiz,
    onRetryTargetedReteach: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val letters = listOf("A", "B", "C", "D")

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Transparency disclaimer: never invent official BHEL PYQs
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Filled.Info,
                    contentDescription = null,
                    tint = ext.tealAccent,
                    modifier = Modifier
                        .padding(top = 1.dp)
                        .size(16.dp)
                )
                Text(
                    text = if (isExamLevel) {
                        "Step 10 Mastery Test: 5 fresh BHEL ST exam-style practice questions (not official PYQs). Score ≥80% on unique non-repeated questions to earn Mastered."
                    } else {
                        "Step 9 Concept Test: 5 fresh beginner practice questions. Score ≥80% on unique non-repeated questions to unlock the Mastery Test."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        when {
            session.isGeneratingQuiz -> {
                BhelCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(color = ext.tealAccent)
                        Text(
                            text = if (isExamLevel) {
                                "Preparing 5 BHEL exam-level practice questions..."
                            } else {
                                "Preparing 5 easy beginner check questions..."
                            },
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Tailored to your diploma beginner profile and weak concepts.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            session.quizError != null -> {
                BhelCard(
                    containerColor = ext.dangerSurface,
                    borderColor = ext.danger.copy(alpha = 0.4f)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ErrorOutline,
                            contentDescription = null,
                            tint = ext.danger
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "Could not load practice questions",
                                style = MaterialTheme.typography.titleSmall,
                                color = ext.danger
                            )
                            Text(
                                text = session.quizError,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Button(
                                onClick = onRegenerateQuiz,
                                colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("ai_quiz_retry_button")
                            ) {
                                Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Retry Questions")
                            }
                        }
                    }
                }
            }

            questions.isEmpty() -> {
                BhelCard {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Ready to test your understanding?",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Button(
                            onClick = onRegenerateQuiz,
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("ai_quiz_start_button")
                        ) {
                            Text(if (isExamLevel) "Load 5 Exam-Level Practice Questions" else "Load 5 Easy Practice Questions")
                        }
                    }
                }
            }

            else -> {
                val safeIdx = session.quizQuestionIndex.coerceIn(0, questions.lastIndex)
                val activeQ = questions[safeIdx]
                val pickedIndex = session.quizAnswers[activeQ.id]
                val answered = pickedIndex != null
                val isCorrect = answered && pickedIndex == activeQ.correctIndex
                val totalAnswered = questions.count { session.quizAnswers.containsKey(it.id) }
                val totalCorrect = questions.count { session.quizAnswers[it.id] == it.correctIndex }

                // Progress bar across the 5 questions
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Question ${safeIdx + 1} of ${questions.size}",
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = ext.tealAccent
                        )
                        MetricPillBadge(
                            label = "Score $totalCorrect / $totalAnswered",
                            containerColor = ext.tealSurface,
                            contentColor = ext.onTealSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearMeterBar(
                        progress = (safeIdx + 1).toFloat() / questions.size.toFloat(),
                        height = 6.dp,
                        activeColor = ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        MetricPillBadge(
                            label = activeQ.badgeLabel,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        MetricPillBadge(
                            label = activeQ.conceptTag,
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = activeQ.question,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        activeQ.options.forEachIndexed { optIdx, optText ->
                            val isSelected = pickedIndex == optIdx
                            val isRightOpt = optIdx == activeQ.correctIndex
                            val bg = when {
                                !answered -> MaterialTheme.colorScheme.surface
                                isRightOpt -> ext.successSurface
                                isSelected && !isRightOpt -> ext.dangerSurface
                                else -> MaterialTheme.colorScheme.surface
                            }
                            val border = when {
                                !answered -> ext.cardBorder
                                isRightOpt -> ext.success
                                isSelected && !isRightOpt -> ext.danger
                                else -> ext.cardBorder
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = bg,
                                border = BorderStroke(1.dp, border),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = !answered) {
                                        onSelectOption(activeQ, optIdx, safeIdx)
                                    }
                                    .testTag("ai_quiz_option_$optIdx")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text(
                                        text = letters.getOrElse(optIdx) { "${optIdx + 1}" },
                                        fontFamily = MonoFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = when {
                                            answered && isRightOpt -> ext.success
                                            answered && isSelected && !isRightOpt -> ext.danger
                                            else -> ext.tealAccent
                                        }
                                    )
                                    Text(
                                        text = optText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (answered && isRightOpt) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "Correct option",
                                            tint = ext.success,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Correct answer feedback
                    if (answered && isCorrect) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = ext.successSurface,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "Well done! That's correct.",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = ext.success
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = activeQ.explanation,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    // Wrong answer notice (triggers automatic adaptive remedial card below!)
                    if (answered && !isCorrect) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = ext.warningSurface,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "Not quite — Correct Option: ${letters.getOrElse(activeQ.correctIndex) { "" }} · Saved to Weak Concepts",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = ext.warning
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Topic will NOT be marked mastered yet. Read your AI Teacher's fresh explanation below and solve the similar check!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                // Adaptive Wrong-Answer Remedial Teaching Card
                if (answered && !isCorrect) {
                    AdaptiveRemedialCard(
                        isLoading = session.isGeneratingRemedial,
                        error = session.remedialError,
                        remedial = session.activeRemedial,
                        selectedOption = session.remedialSelectedOption,
                        onSelectOption = onSelectRemedialOption,
                        onRetryNewRemedial = onRetryRemedial
                    )
                }

                // Next Question / Next Step CTA (locked while wrong answer awaits remedial check!)
                val canProceed = answered && (isCorrect || session.remedialSolvedForCurrentQuestion)
                if (answered) {
                    if (safeIdx < questions.lastIndex) {
                        Button(
                            onClick = onAdvanceQuestion,
                            enabled = canProceed,
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("ai_quiz_next_question_button")
                        ) {
                            Text(
                                text = if (canProceed) {
                                    "Next Question (${safeIdx + 2} of ${questions.size})"
                                } else {
                                    "Solve Similar Check Above to Continue"
                                }
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    } else if (!isExamLevel) {
                        val passedConcept = session.lastTestEvaluation?.passed == true
                        if (passedConcept) {
                            Button(
                                onClick = onMoveToExamStep,
                                enabled = canProceed,
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("ai_quiz_goto_step10_button")
                            ) {
                                Text(
                                    text = if (canProceed) {
                                        "Concept Test Passed! Start Step 10 Mastery Test"
                                    } else {
                                        "Solve Similar Check Above First"
                                    }
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                            }
                        }
                    } else if (session.lastTestEvaluation?.passed == true) {
                        OutlinedButton(
                            onClick = onLaunchBrandNewRetest,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("ai_quiz_new_set_button")
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Take Another Brand-New Non-Repeated Test")
                        }
                    }
                }

                // End-of-Test Mastery Gate Evaluation & Failure Recovery (Weak Concept -> Re-Teach -> New Test)
                val evaluation = session.lastTestEvaluation
                if (evaluation != null && totalAnswered >= questions.size) {
                    MasteryTestEvaluationAndReteachCard(
                        isMasteryTest = isExamLevel,
                        evaluation = evaluation,
                        reteachConcepts = session.reteachTargetConcepts,
                        reteachText = session.reteachText,
                        isGeneratingReteach = session.isGeneratingReteach,
                        reteachError = session.reteachError,
                        onRetryReteach = onRetryTargetedReteach,
                        onLaunchBrandNewRetest = onLaunchBrandNewRetest,
                        onProceedToMasteryTest = onMoveToExamStep
                    )
                }
            }
        }
    }
}

@Composable
private fun MasteryTestEvaluationAndReteachCard(
    isMasteryTest: Boolean,
    evaluation: com.example.data.mastery.UniqueTestEvaluation,
    reteachConcepts: List<String>,
    reteachText: String,
    isGeneratingReteach: Boolean,
    reteachError: String?,
    onRetryReteach: () -> Unit,
    onLaunchBrandNewRetest: () -> Unit,
    onProceedToMasteryTest: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val testTitle = if (isMasteryTest) "Mastery Test" else "Concept Test"

    BhelCard(
        containerColor = if (evaluation.passed) ext.successSurface.copy(alpha = 0.45f) else ext.warningSurface.copy(alpha = 0.45f),
        borderColor = if (evaluation.passed) ext.success.copy(alpha = 0.6f) else ext.warning.copy(alpha = 0.65f),
        modifier = Modifier.testTag("ai_mastery_evaluation_card")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (evaluation.passed) {
                    "$testTitle Passed (${evaluation.scorePercent}%)"
                } else {
                    "$testTitle Needs ≥80% (Scored ${evaluation.scorePercent}%)"
                },
                style = MaterialTheme.typography.titleMedium,
                color = if (evaluation.passed) ext.success else ext.warning,
                modifier = Modifier.weight(1f)
            )
            MetricPillBadge(
                label = "${evaluation.uniqueCorrectCount}/${evaluation.uniqueQuestionCount} Unique",
                containerColor = if (evaluation.passed) ext.successSurface else ext.warningSurface,
                contentColor = if (evaluation.passed) ext.success else ext.warning
            )
        }

        if (evaluation.repeatedIgnoredCount > 0) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Anti-repetition guard: ${evaluation.repeatedIgnoredCount} repeated question(s) were excluded from mastery calculation.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (evaluation.passed) {
            Text(
                text = if (isMasteryTest) {
                    "Genuine understanding verified on fresh non-repeated questions! Confirm 'Yes, I Understood Everything' below to lock in Mastered status & spaced retention tracking."
                } else {
                    "Gate 2 passed on unique questions! Now complete Step 10 (Mastery Test, ≥80%) to earn Mastered."
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (!isMasteryTest) {
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = onProceedToMasteryTest,
                    colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                ) {
                    Text("Start Step 10: Mastery Test")
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                }
            }
        } else {
            Text(
                text = "Topic moved to Revision Due — Weak Concept(s) Identified:",
                style = MaterialTheme.typography.labelLarge,
                color = ext.warning
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = reteachConcepts.ifEmpty { listOf("Core fundamentals") }.joinToString(" · "),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = ext.cardBorder)
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Re-Teaching Weak Concept (Fresh Explanation)",
                style = MaterialTheme.typography.labelLarge,
                color = ext.tealAccent
            )
            Spacer(modifier = Modifier.height(6.dp))

            when {
                isGeneratingReteach && reteachText.isBlank() -> {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = ext.tealAccent)
                        Text(
                            text = "Your AI Teacher is re-teaching this weak concept with a new analogy...",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
                reteachError != null -> {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = reteachError,
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.danger
                        )
                        OutlinedButton(onClick = onRetryReteach) {
                            Text("Retry Re-Teaching")
                        }
                    }
                }
                else -> {
                    Text(
                        text = reteachText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onLaunchBrandNewRetest,
                enabled = !isGeneratingReteach,
                colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("ai_quiz_brand_new_retest_button")
            ) {
                Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Give Me a Brand-New $testTitle (Fresh Questions)")
            }
        }
    }
}

@Composable
private fun AdaptiveRemedialCard(
    isLoading: Boolean,
    error: String?,
    remedial: AiRemedialLesson?,
    selectedOption: Int?,
    onSelectOption: (Int) -> Unit,
    onRetryNewRemedial: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val letters = listOf("A", "B", "C", "D")

    BhelCard(
        containerColor = ext.tealSurface.copy(alpha = 0.35f),
        borderColor = ext.tealAccent.copy(alpha = 0.6f),
        modifier = Modifier.testTag("ai_remedial_card")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.School,
                contentDescription = null,
                tint = ext.tealAccent,
                modifier = Modifier.size(20.dp)
            )
            Column {
                Text(
                    text = "AI TEACHER RE-TEACHING MODE",
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.tealAccent
                )
                Text(
                    text = "Let's explain this differently & verify understanding",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        when {
            isLoading -> {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularProgressIndicator(
                        color = ext.tealAccent,
                        strokeWidth = 2.5.dp,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = "Preparing a simpler explanation, a new example, and a similar check question...",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            error != null -> {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = error,
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.danger
                    )
                    Button(
                        onClick = onRetryNewRemedial,
                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) {
                        Text("Retry Re-Explanation")
                    }
                }
            }

            remedial != null -> {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    MetricPillBadge(
                        label = "Weak Concept: ${remedial.weakConceptTitle}",
                        containerColor = ext.warningSurface,
                        contentColor = ext.warning
                    )

                    Text(
                        text = "1. Explained a Different Way",
                        style = MaterialTheme.typography.labelLarge,
                        color = ext.tealAccent
                    )
                    Text(
                        text = remedial.differentExplanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = "2. Another Simple Example",
                        style = MaterialTheme.typography.labelLarge,
                        color = ext.tealAccent
                    )
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, ext.cardBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = remedial.newSimpleExample,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(10.dp)
                        )
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Lightbulb,
                            contentDescription = null,
                            tint = ext.warning,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Memory Tip: ${remedial.remedialTip}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    HorizontalDivider(color = ext.cardBorder)

                    Text(
                        text = "3. Similar Check Question (Demonstrate Understanding)",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = remedial.similarQuestion.question,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    val answered = selectedOption != null
                    val solvedRight = answered && selectedOption == remedial.similarQuestion.correctIndex

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        remedial.similarQuestion.options.forEachIndexed { idx, opt ->
                            val isSelected = selectedOption == idx
                            val isRight = idx == remedial.similarQuestion.correctIndex
                            val bg = when {
                                !answered -> MaterialTheme.colorScheme.surface
                                isRight -> ext.successSurface
                                isSelected && !isRight -> ext.dangerSurface
                                else -> MaterialTheme.colorScheme.surface
                            }
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = bg,
                                border = BorderStroke(
                                    1.dp,
                                    when {
                                        !answered -> ext.cardBorder
                                        isRight -> ext.success
                                        isSelected && !isRight -> ext.danger
                                        else -> ext.cardBorder
                                    }
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = !answered) { onSelectOption(idx) }
                                    .testTag("ai_remedial_option_$idx")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = letters.getOrElse(idx) { "${idx + 1}" },
                                        fontFamily = MonoFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        color = ext.tealAccent
                                    )
                                    Text(
                                        text = opt,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }

                    if (answered) {
                        if (solvedRight) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = ext.successSurface,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(
                                        text = "Awesome! You got it right — weak concept resolved!",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = ext.success
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = remedial.similarQuestion.explanation,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        } else {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = ext.dangerSurface,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "Still tricky — let's try one more explanation!",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = ext.danger
                                    )
                                    Text(
                                        text = remedial.similarQuestion.explanation,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Button(
                                        onClick = onRetryNewRemedial,
                                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .heightIn(min = 48.dp)
                                            .testTag("ai_remedial_try_another_button")
                                    ) {
                                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Explain Differently & Try Another Similar Question")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
