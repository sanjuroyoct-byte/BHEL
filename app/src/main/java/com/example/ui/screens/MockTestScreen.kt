package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.MockTestBlueprint
import com.example.data.model.MockTestResultEntity
import com.example.ui.ActiveMockSession
import com.example.ui.BhelPrepViewModel
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.CircularProgressRing
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily
import java.util.Locale

@Composable
fun MockTestScreen(
    uiState: BhelUiState,
    activeMock: ActiveMockSession?,
    onStartMock: (MockTestBlueprint) -> Unit,
    onSelectAnswer: (String, Int) -> Unit,
    onClearAnswer: (String) -> Unit,
    onToggleReview: (String) -> Unit,
    onJumpToQuestion: (Int) -> Unit,
    onSubmitMock: () -> Unit,
    onExitMock: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (activeMock != null) {
        if (activeMock.isSubmitted && activeMock.lastResult != null) {
            BackHandler(onBack = onExitMock)
            MockResultSummaryView(
                session = activeMock,
                result = activeMock.lastResult,
                onDone = onExitMock,
                onRetake = { onStartMock(activeMock.blueprint) },
                modifier = modifier
            )
        } else {
            ActiveMockExamView(
                session = activeMock,
                onSelectAnswer = onSelectAnswer,
                onClearAnswer = onClearAnswer,
                onToggleReview = onToggleReview,
                onJumpToQuestion = onJumpToQuestion,
                onSubmitMock = onSubmitMock,
                onExitMock = onExitMock,
                modifier = modifier
            )
        }
        return
    }

    val ext = BhelTheme.extendedColors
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
            item(key = "mock_banner") {
                BhelCard(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "BHEL ST CBT Exam Simulator",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Official pattern: +1.0 correct · -0.25 negative marking · Real countdown timer & question palette.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                            )
                        }
                    }
                    if (uiState.todayLatestTest != null) {
                        Spacer(modifier = Modifier.height(12.dp))
                        val latest = uiState.todayLatestTest
                        MetricPillBadge(
                            label = String.format(
                                Locale.US,
                                "Today's Latest: %.2f / %.0f (%d%% acc)",
                                latest.netScore,
                                latest.maxScore,
                                latest.accuracyPercent
                            ),
                            containerColor = ext.tealAccent,
                            contentColor = Color.White,
                            icon = Icons.Filled.CheckCircle
                        )
                    }
                }
            }

            item(key = "mock_list_header") {
                SectionHeader(
                    title = "Available Mock Tests",
                    subtitle = "Scores automatically update Today's Test Score & Weak Topics"
                )
            }

            items(uiState.mockBlueprints, key = { it.id }) { blueprint ->
                MockBlueprintCard(
                    blueprint = blueprint,
                    onStart = { onStartMock(blueprint) }
                )
            }

            item(key = "history_header") {
                SectionHeader(
                    title = "Recent Test History",
                    subtitle = if (uiState.mockResults.isEmpty()) "No completed tests yet" else "${uiState.mockResults.size} completed sessions stored locally"
                )
            }

            if (uiState.mockResults.isEmpty()) {
                item(key = "empty_history") {
                    BhelCard {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.History,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(28.dp)
                            )
                            Column {
                                Text(
                                    text = "Ready for your first timed test?",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = "Start the 12-minute Daily Technical Sprint to benchmark your readiness.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            } else {
                items(uiState.mockResults.take(8), key = { "res_${it.id}" }) { res ->
                    MockHistoryRowCard(result = res)
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun MockBlueprintCard(
    blueprint: MockTestBlueprint,
    onStart: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = blueprint.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = blueprint.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MetricPillBadge(
                label = "${blueprint.questionCount} Qs",
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                icon = Icons.Outlined.Quiz
            )
            MetricPillBadge(
                label = "${blueprint.durationMinutes} min",
                containerColor = ext.tealSurface,
                contentColor = ext.onTealSurface,
                icon = Icons.Filled.Timer
            )
            MetricPillBadge(
                label = "+1 / -0.25",
                containerColor = ext.warningSurface,
                contentColor = ext.warning
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        Button(
            onClick = onStart,
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("start_mock_${blueprint.id}")
        ) {
            Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Start Timed Exam")
        }
    }
}

@Composable
private fun MockHistoryRowCard(result: MockTestResultEntity) {
    val ext = BhelTheme.extendedColors
    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = result.testTitle,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "${result.dayKey} · ${result.correctCount}✓  ${result.wrongCount}✗  ${result.unattemptedCount} skipped",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = String.format(Locale.US, "%.2f / %.0f", result.netScore, result.maxScore),
                    fontFamily = MonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = ext.tealAccent
                )
                Text(
                    text = "${result.accuracyPercent}% accuracy",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ActiveMockExamView(
    session: ActiveMockSession,
    onSelectAnswer: (String, Int) -> Unit,
    onClearAnswer: (String) -> Unit,
    onToggleReview: (String) -> Unit,
    onJumpToQuestion: (Int) -> Unit,
    onSubmitMock: () -> Unit,
    onExitMock: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    var showSubmitDialog by remember { mutableStateOf(false) }
    var showExitDialog by remember { mutableStateOf(false) }

    BackHandler { showExitDialog = true }

    val question = session.questions.getOrNull(session.currentIndex) ?: return
    val pickedOption = session.answers[question.id]
    val isMarked = question.id in session.markedForReview
    val isLowTime = session.remainingSeconds <= 120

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
            item(key = "exam_header") {
                BhelCard(
                    containerColor = if (isLowTime) ext.dangerSurface else MaterialTheme.colorScheme.surface
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = session.blueprint.title,
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = "Answered ${session.answers.size}/${session.questions.size}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            MetricPillBadge(
                                label = BhelPrepViewModel.formatDurationClock(session.remainingSeconds),
                                containerColor = if (isLowTime) ext.danger else ext.tealSurface,
                                contentColor = if (isLowTime) Color.White else ext.onTealSurface,
                                icon = Icons.Filled.Timer
                            )
                            Button(
                                onClick = { showSubmitDialog = true },
                                colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                                modifier = Modifier.testTag("mock_submit_button")
                            ) {
                                Text("Submit", style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        itemsIndexed(session.questions) { idx, q ->
                            val answered = q.id in session.answers
                            val flagged = q.id in session.markedForReview
                            val current = idx == session.currentIndex

                            val pillBg = when {
                                current -> MaterialTheme.colorScheme.primary
                                flagged -> ext.warning
                                answered -> ext.tealAccent
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                            val pillFg = when {
                                current || flagged || answered -> Color.White
                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                            }
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(pillBg)
                                    .clickable { onJumpToQuestion(idx) }
                                    .testTag("mock_palette_$idx"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${idx + 1}",
                                    fontFamily = MonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = pillFg
                                )
                            }
                        }
                    }
                }
            }

            item(key = "exam_q_${question.id}") {
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Q${session.currentIndex + 1} OF ${session.questions.size}",
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.tealAccent
                        )
                        MetricPillBadge(
                            label = question.subject,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = question.question,
                        style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp, lineHeight = 24.sp),
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        question.options.forEachIndexed { idx, opt ->
                            val isSelected = pickedOption == idx
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { onSelectAnswer(question.id, idx) }
                                    .testTag("mock_option_$idx"),
                                shape = RoundedCornerShape(14.dp),
                                color = if (isSelected) ext.tealSurface else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    width = if (isSelected) 1.8.dp else 1.dp,
                                    color = if (isSelected) ext.tealAccent else ext.cardBorder
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(if (isSelected) ext.tealAccent else MaterialTheme.colorScheme.surfaceVariant),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = ('A' + idx).toString(),
                                            fontFamily = MonoFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp,
                                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Text(
                                        text = opt,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        TextButton(
                            onClick = { onToggleReview(question.id) },
                            modifier = Modifier.testTag("mock_mark_review_button")
                        ) {
                            Icon(
                                imageVector = if (isMarked) Icons.Filled.Flag else Icons.Outlined.Flag,
                                contentDescription = null,
                                tint = if (isMarked) ext.warning else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isMarked) "Marked for Review" else "Mark for Review")
                        }
                        if (pickedOption != null) {
                            TextButton(
                                onClick = { onClearAnswer(question.id) },
                                modifier = Modifier.testTag("mock_clear_response_button")
                            ) {
                                Text("Clear Response")
                            }
                        }
                    }
                }
            }

            item(key = "exam_controls") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = { onJumpToQuestion(session.currentIndex - 1) },
                        enabled = session.currentIndex > 0,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Prev")
                    }
                    Button(
                        onClick = {
                            if (session.currentIndex < session.questions.lastIndex) {
                                onJumpToQuestion(session.currentIndex + 1)
                            } else {
                                showSubmitDialog = true
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("mock_next_button")
                    ) {
                        Text(if (session.currentIndex < session.questions.lastIndex) "Save & Next" else "Finish & Submit")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }

    if (showSubmitDialog) {
        val unattempted = session.questions.size - session.answers.size
        AlertDialog(
            onDismissRequest = { showSubmitDialog = false },
            title = { Text("Submit Mock Test?") },
            text = {
                Text("You answered ${session.answers.size} of ${session.questions.size} questions ($unattempted unattempted). Scoring uses +1.0 for correct and -0.25 for incorrect answers.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSubmitDialog = false
                        onSubmitMock()
                    },
                    modifier = Modifier.testTag("confirm_mock_submit_button")
                ) {
                    Text("Submit Now")
                }
            },
            dismissButton = {
                TextButton(onClick = { showSubmitDialog = false }) { Text("Continue Test") }
            }
        )
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = { Text("Exit Exam Session?") },
            text = { Text("If you exit without submitting, your current attempt will not be scored.") },
            confirmButton = {
                Button(onClick = {
                    showExitDialog = false
                    onExitMock()
                }) { Text("Exit") }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) { Text("Resume") }
            }
        )
    }
}

@Composable
private fun MockResultSummaryView(
    session: ActiveMockSession,
    result: MockTestResultEntity,
    onDone: () -> Unit,
    onRetake: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val scoreRatio = (result.netScore / result.maxScore.coerceAtLeast(1f)).coerceIn(0f, 1f)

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
            item(key = "scorecard") {
                BhelCard {
                    Text(
                        text = "EXAM SCORECARD · SAVED TO DASHBOARD",
                        style = MaterialTheme.typography.labelSmall,
                        color = ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = result.testTitle,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        CircularProgressRing(
                            progress = scoreRatio,
                            size = 92.dp,
                            strokeWidth = 9.dp,
                            activeColor = ext.tealAccent,
                            centerValue = String.format(Locale.US, "%.1f", result.netScore),
                            centerCaption = "/ ${result.maxScore.toInt()}"
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Accuracy: ${result.accuracyPercent}%",
                                style = MaterialTheme.typography.titleMedium,
                                color = ext.success
                            )
                            Text(
                                text = "Correct: ${result.correctCount} (+${result.correctCount}.0)",
                                style = MaterialTheme.typography.bodySmall
                            )
                            Text(
                                text = String.format(Locale.US, "Wrong: %d (-%.2f)", result.wrongCount, result.wrongCount * 0.25f),
                                style = MaterialTheme.typography.bodySmall,
                                color = ext.danger
                            )
                            Text(
                                text = "Unattempted: ${result.unattemptedCount} · Time: ${BhelPrepViewModel.formatDurationClock(result.durationSeconds)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = onRetake,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                        ) { Text("Retake Test") }
                        Button(
                            onClick = onDone,
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("mock_result_done_button")
                        ) { Text("Done") }
                    }
                }
            }

            item(key = "review_header") {
                SectionHeader(
                    title = "Detailed Solution Review",
                    subtitle = "Wrong topics have been flagged in Weak Topics & Revision Due"
                )
            }

            itemsIndexed(session.questions, key = { _, q -> "rev_${q.id}" }) { idx, q ->
                val userChoice = session.answers[q.id]
                val statusLabel = when {
                    userChoice == null -> "Skipped"
                    userChoice == q.correctIndex -> "Correct (+1.0)"
                    else -> "Incorrect (-0.25)"
                }
                val statusColor = when {
                    userChoice == null -> MaterialTheme.colorScheme.onSurfaceVariant
                    userChoice == q.correctIndex -> ext.success
                    else -> ext.danger
                }
                val statusBg = when {
                    userChoice == null -> MaterialTheme.colorScheme.surfaceVariant
                    userChoice == q.correctIndex -> ext.successSurface
                    else -> ext.dangerSurface
                }

                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Q${idx + 1} · ${q.subject}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        MetricPillBadge(
                            label = statusLabel,
                            containerColor = statusBg,
                            contentColor = statusColor
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = q.question,
                        style = MaterialTheme.typography.titleSmall
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Correct Answer: ${('A' + q.correctIndex)}. ${q.options[q.correctIndex]}",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                        color = ext.success
                    )
                    if (userChoice != null && userChoice != q.correctIndex) {
                        Text(
                            text = "Your Answer: ${('A' + userChoice)}. ${q.options[userChoice]}",
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.danger
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = q.explanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
