package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.TimerOff
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.exam.ExamScoreReport
import com.example.data.exam.SectionScoreBreakdown
import com.example.data.model.BhelSubjects
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PracticeQuestion
import com.example.ui.BhelPrepViewModel
import com.example.ui.components.BhelCard
import com.example.ui.components.CircularProgressRing
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily
import java.util.Locale

private enum class ReviewFilter(val label: String) {
    ALL("All"),
    INCORRECT("Incorrect"),
    CORRECT("Correct"),
    UNANSWERED("Unanswered"),
    MARKED("Marked")
}

@Composable
fun FullQuestionPaletteDialog(
    questions: List<PracticeQuestion>,
    currentIndex: Int,
    answers: Map<String, Int>,
    markedForReview: Set<String>,
    onSelectQuestion: (Int) -> Unit,
    onRequestSubmit: () -> Unit,
    onDismiss: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val distinctSubjects = remember(questions) { questions.map { it.subject }.distinct() }
    var selectedSection by remember { mutableStateOf("All") }

    val indexedQuestions = remember(questions, selectedSection) {
        questions.mapIndexed { idx, q -> idx to q }
            .filter { (_, q) -> selectedSection == "All" || q.subject == selectedSection }
    }

    val answeredOnlyCount = questions.count { it.id in answers && it.id !in markedForReview }
    val markedOnlyCount = questions.count { it.id !in answers && it.id in markedForReview }
    val answeredAndMarkedCount = questions.count { it.id in answers && it.id in markedForReview }
    val unansweredCount = questions.count { it.id !in answers && it.id !in markedForReview }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 24.dp)
                .widthIn(max = 560.dp)
                .heightIn(max = 660.dp),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, ext.cardBorder)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Question Palette (${questions.size} Qs)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Tap any number to jump immediately",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("palette_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Close question palette"
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Color legend & live counts
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PaletteLegendChip(
                        color = ext.tealAccent,
                        label = "Ans: ${answeredOnlyCount + answeredAndMarkedCount}",
                        modifier = Modifier.weight(1f)
                    )
                    PaletteLegendChip(
                        color = ext.warning,
                        label = "Review: ${markedOnlyCount + answeredAndMarkedCount}",
                        modifier = Modifier.weight(1f)
                    )
                    PaletteLegendChip(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        label = "Left: $unansweredCount",
                        textColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                }

                if (distinctSubjects.size > 1) {
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        item {
                            FilterChip(
                                selected = selectedSection == "All",
                                onClick = { selectedSection = "All" },
                                label = { Text("All (${questions.size})") }
                            )
                        }
                        items(distinctSubjects) { subj ->
                            val count = questions.count { it.subject == subj }
                            FilterChip(
                                selected = selectedSection == subj,
                                onClick = { selectedSection = subj },
                                label = { Text("${shortSubjectLabel(subj)} ($count)") }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = ext.cardBorder)
                Spacer(modifier = Modifier.height(10.dp))

                LazyVerticalGrid(
                    columns = GridCells.Fixed(5),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false)
                        .heightIn(min = 180.dp, max = 380.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(indexedQuestions, key = { (idx, _) -> idx }) { (idx, q) ->
                        val isCurrent = idx == currentIndex
                        val isAnswered = q.id in answers
                        val isMarked = q.id in markedForReview

                        val bgColor = when {
                            isCurrent -> MaterialTheme.colorScheme.primary
                            isAnswered && isMarked -> ext.tealAccent
                            isMarked -> ext.warning
                            isAnswered -> ext.tealAccent
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                        val fgColor = when {
                            isCurrent || isAnswered || isMarked -> Color.White
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }
                        val border = if (isCurrent) {
                            BorderStroke(2.dp, ext.tealAccent)
                        } else if (isAnswered && isMarked) {
                            BorderStroke(2.dp, ext.warning)
                        } else null

                        Surface(
                            modifier = Modifier
                                .height(48.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .clickable {
                                    onSelectQuestion(idx)
                                    onDismiss()
                                }
                                .testTag("palette_grid_q_$idx"),
                            shape = RoundedCornerShape(10.dp),
                            color = bgColor,
                            border = border
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${idx + 1}",
                                    fontFamily = MonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = fgColor
                                )
                                if (isMarked) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(4.dp)
                                            .size(7.dp)
                                            .clip(CircleShape)
                                            .background(if (isCurrent || isAnswered) ext.warning else Color.White)
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text("Back to Exam")
                    }
                    Button(
                        onClick = {
                            onDismiss()
                            onRequestSubmit()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("palette_submit_button")
                    ) {
                        Text("Submit Test")
                    }
                }
            }
        }
    }
}

@Composable
private fun PaletteLegendChip(
    color: Color,
    label: String,
    modifier: Modifier = Modifier,
    textColor: Color = Color.White
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = color
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
        )
    }
}

@Composable
fun MockResultAndReviewView(
    result: MockTestResultEntity,
    questions: List<PracticeQuestion>,
    answers: Map<String, Int>,
    markedForReview: Set<String>,
    scoreReport: ExamScoreReport,
    isSavedHistoryReview: Boolean,
    onDone: () -> Unit,
    onRetake: (() -> Unit)?,
    onOpenTopicLesson: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val scoreRatio = (result.netScore / result.maxScore.coerceAtLeast(1f)).coerceIn(0f, 1f)
    val positiveMarks = if (scoreReport.totalQuestions > 0) scoreReport.positiveMarks else result.correctCount * 1.0f
    val negativeDeducted = if (result.negativeMarksDeducted > 0f || result.wrongCount == 0) {
        result.negativeMarksDeducted
    } else {
        scoreReport.negativeMarksDeducted
    }
    val attemptedCount = (result.correctCount + result.wrongCount).coerceAtLeast(1)
    val avgSecPerAttempted = result.durationSeconds.toFloat() / attemptedCount.toFloat()

    // Group wrong questions by topicId so the student gets instant recommended lessons
    val weakTopicsFromAttempt = remember(questions, answers) {
        questions
            .filter { q ->
                val ans = answers[q.id]
                ans != null && ans != q.correctIndex
            }
            .groupBy { it.topicId }
            .entries
            .sortedByDescending { it.value.size }
            .take(5)
    }

    var activeFilter by remember { mutableStateOf(ReviewFilter.ALL) }

    val indexedQuestions = remember(questions) {
        questions.mapIndexed { idx, q -> idx to q }
    }
    val filteredReviewItems = remember(indexedQuestions, answers, markedForReview, activeFilter) {
        when (activeFilter) {
            ReviewFilter.ALL -> indexedQuestions
            ReviewFilter.CORRECT -> indexedQuestions.filter { (_, q) -> answers[q.id] == q.correctIndex }
            ReviewFilter.INCORRECT -> indexedQuestions.filter { (_, q) ->
                val ans = answers[q.id]
                ans != null && ans != q.correctIndex
            }
            ReviewFilter.UNANSWERED -> indexedQuestions.filter { (_, q) -> answers[q.id] == null }
            ReviewFilter.MARKED -> indexedQuestions.filter { (_, q) -> q.id in markedForReview }
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (isSavedHistoryReview) {
                item(key = "saved_review_back") {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onDone,
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("saved_review_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back to Mock Tests",
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Back to Mock Hub")
                        }
                    }
                }
            }

            item(key = "scorecard") {
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isSavedHistoryReview) {
                                "SAVED TEST REVIEW · ${result.dayKey}"
                            } else {
                                "EXAM SCORECARD · SAVED LOCALLY"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.tealAccent
                        )
                        if (result.autoSubmitted) {
                            MetricPillBadge(
                                label = "Time Up · Auto-Submitted",
                                containerColor = ext.warningSurface,
                                contentColor = ext.warning,
                                icon = Icons.Filled.TimerOff
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = result.testTitle,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        CircularProgressRing(
                            progress = scoreRatio,
                            size = 98.dp,
                            strokeWidth = 9.dp,
                            activeColor = if (result.netScore < 0f) ext.danger else ext.tealAccent,
                            centerValue = String.format(Locale.US, "%.2f", result.netScore),
                            centerCaption = "/ ${result.maxScore.toInt()}"
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Accuracy: ${result.accuracyPercent}%",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (result.accuracyPercent >= 60) ext.success else ext.warning
                            )
                            Text(
                                text = String.format(
                                    Locale.US,
                                    "Correct: %d  (+%.2f marks)",
                                    result.correctCount,
                                    positiveMarks
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = ext.success
                            )
                            Text(
                                text = String.format(
                                    Locale.US,
                                    "Incorrect: %d  (-%.2f negative)",
                                    result.wrongCount,
                                    negativeDeducted
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = ext.danger
                            )
                            Text(
                                text = String.format(
                                    Locale.US,
                                    "Unanswered: %d · Time: %s · Avg %.0fs/Q",
                                    result.unattemptedCount,
                                    BhelPrepViewModel.formatExamClock(result.durationSeconds),
                                    avgSecPerAttempted
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = ext.formulaSurface,
                        border = BorderStroke(1.dp, ext.cardBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = String.format(
                                Locale.US,
                                "Score Calculation: (+%.2f) − (%.2f negative) = %.2f / %.0f",
                                positiveMarks,
                                negativeDeducted,
                                result.netScore,
                                result.maxScore
                            ),
                            fontFamily = MonoFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (onRetake != null) {
                            OutlinedButton(
                                onClick = onRetake,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("mock_retake_button")
                            ) { Text("Retake Test") }
                        }
                        Button(
                            onClick = onDone,
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("mock_result_done_button")
                        ) { Text(if (isSavedHistoryReview) "Close Review" else "Done") }
                    }
                }
            }

            if (scoreReport.sectionBreakdowns.size > 1) {
                item(key = "section_breakdown") {
                    BhelCard {
                        Text(
                            text = "Section-Wise Breakdown",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Official BHEL ST marks: +1.0 correct, -0.25 incorrect, 0 unanswered",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            scoreReport.sectionBreakdowns.forEach { sec ->
                                SectionBreakdownRow(sec)
                            }
                        }
                    }
                }
            }

            if (weakTopicsFromAttempt.isNotEmpty()) {
                item(key = "weak_topics_remediation") {
                    BhelCard(
                        containerColor = ext.warningSurface.copy(alpha = 0.55f),
                        borderColor = ext.warning.copy(alpha = 0.45f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.WarningAmber,
                                contentDescription = null,
                                tint = ext.warning,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Weak Concepts & Recommended Next Lessons",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Every wrong answer is logged in your Mistake Notebook. Jump straight into the linked syllabus topic to fix the concept:",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            weakTopicsFromAttempt.forEach { (topicId, wrongList) ->
                                val subj = shortSubjectLabel(wrongList.first().subject)
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(1.dp, ext.cardBorder),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "$subj · ${wrongList.size} wrong",
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = ext.danger
                                            )
                                            Text(
                                                text = topicId.replace("_", " ").uppercase(Locale.US),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        OutlinedButton(
                                            onClick = { onOpenTopicLesson(topicId) },
                                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                                            modifier = Modifier.height(40.dp)
                                        ) {
                                            Icon(Icons.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(15.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Study Lesson", style = MaterialTheme.typography.labelSmall)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item(key = "review_header") {
                SectionHeader(
                    title = "Detailed Answer & Explanation Review",
                    subtitle = "Original exam-style practice questions · Wrong topics auto-flagged for revision"
                )
            }

            if (questions.isEmpty()) {
                item(key = "no_snapshot") {
                    BhelCard {
                        Text(
                            text = "Question-by-question snapshot was not saved for this older attempt. All new tests store full answers and explanations for review.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                item(key = "review_filters") {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(ReviewFilter.entries) { filter ->
                            val count = when (filter) {
                                ReviewFilter.ALL -> questions.size
                                ReviewFilter.CORRECT -> scoreReport.correctCount
                                ReviewFilter.INCORRECT -> scoreReport.incorrectCount
                                ReviewFilter.UNANSWERED -> scoreReport.unansweredCount
                                ReviewFilter.MARKED -> questions.count { it.id in markedForReview }
                            }
                            FilterChip(
                                selected = activeFilter == filter,
                                onClick = { activeFilter = filter },
                                label = { Text("${filter.label} ($count)") },
                                modifier = Modifier.testTag("review_filter_${filter.name.lowercase()}")
                            )
                        }
                    }
                }

                if (filteredReviewItems.isEmpty()) {
                    item(key = "empty_review_filter") {
                        BhelCard {
                            Text(
                                text = "No questions match the '${activeFilter.label}' filter.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    items(filteredReviewItems, key = { (idx, q) -> "rev_${idx}_${q.id}" }) { (idx, q) ->
                        ReviewQuestionCard(
                            questionNumber = idx + 1,
                            question = q,
                            userChoice = answers[q.id],
                            wasMarkedForReview = q.id in markedForReview
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun SectionBreakdownRow(sec: SectionScoreBreakdown) {
    val ext = BhelTheme.extendedColors
    val ratio = (sec.netScore / sec.maxScore.coerceAtLeast(1f)).coerceIn(0f, 1f)
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${shortSubjectLabel(sec.subject)} (${sec.totalQuestions} Qs)",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = String.format(Locale.US, "%.2f / %.0f", sec.netScore, sec.maxScore),
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = if (sec.netScore < 0f) ext.danger else ext.tealAccent
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearMeterBar(progress = ratio, activeColor = ext.tealAccent)
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = String.format(
                Locale.US,
                "%d✓  ·  %d✗ (-%.2f)  ·  %d skipped  ·  %d%% accuracy",
                sec.correctCount,
                sec.incorrectCount,
                sec.negativeMarksDeducted,
                sec.unansweredCount,
                sec.accuracyPercent
            ),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun ReviewQuestionCard(
    questionNumber: Int,
    question: PracticeQuestion,
    userChoice: Int?,
    wasMarkedForReview: Boolean
) {
    val ext = BhelTheme.extendedColors
    val statusLabel = when {
        userChoice == null -> "Unanswered (0)"
        userChoice == question.correctIndex -> "Correct (+1.00)"
        else -> "Incorrect (-0.25)"
    }
    val statusColor = when {
        userChoice == null -> MaterialTheme.colorScheme.onSurfaceVariant
        userChoice == question.correctIndex -> ext.success
        else -> ext.danger
    }
    val statusBg = when {
        userChoice == null -> MaterialTheme.colorScheme.surfaceVariant
        userChoice == question.correctIndex -> ext.successSurface
        else -> ext.dangerSurface
    }

    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Q$questionNumber · ${shortSubjectLabel(question.subject)}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                if (wasMarkedForReview) {
                    MetricPillBadge(
                        label = "Marked",
                        containerColor = ext.warningSurface,
                        contentColor = ext.warning,
                        icon = Icons.Filled.Flag
                    )
                }
                MetricPillBadge(
                    label = statusLabel,
                    containerColor = statusBg,
                    contentColor = statusColor
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = question.question,
            style = MaterialTheme.typography.titleSmall.copy(lineHeight = 22.sp),
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(10.dp))
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            question.options.forEachIndexed { optIdx, optText ->
                val isCorrectOpt = optIdx == question.correctIndex
                val isWrongPicked = userChoice == optIdx && !isCorrectOpt
                val bg = when {
                    isCorrectOpt -> ext.successSurface
                    isWrongPicked -> ext.dangerSurface
                    else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                }
                val borderCol = when {
                    isCorrectOpt -> ext.success
                    isWrongPicked -> ext.danger
                    else -> Color.Transparent
                }
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = bg,
                    border = if (borderCol != Color.Transparent) BorderStroke(1.dp, borderCol) else null,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "${('A' + optIdx)}.",
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = when {
                                isCorrectOpt -> ext.success
                                isWrongPicked -> ext.danger
                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                        Text(
                            text = optText,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        if (isCorrectOpt) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "Correct option",
                                tint = ext.success,
                                modifier = Modifier.size(16.dp)
                            )
                        } else if (isWrongPicked) {
                            Icon(
                                imageVector = Icons.Filled.Cancel,
                                contentDescription = "Your incorrect choice",
                                tint = ext.danger,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = ext.formulaSurface,
            border = BorderStroke(1.dp, ext.cardBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = "Explanation",
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.tealAccent
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = question.explanation,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

fun shortSubjectLabel(subject: String): String = when (subject) {
    BhelSubjects.ELECTRICAL_ENGINEERING -> "Electrical"
    BhelSubjects.REASONING -> "Reasoning"
    BhelSubjects.ENGLISH -> "English"
    BhelSubjects.GENERAL_KNOWLEDGE -> "GK"
    else -> subject
}
