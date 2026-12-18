package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.exam.TopicTestPaper
import com.example.data.exam.TopicTestPapersRepository
import com.example.data.model.MockTestResultEntity
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TopicTestsTabContent(
    uiState: BhelUiState,
    customDurationsByPaperId: Map<String, Int>,
    onUpdatePaperDuration: (String, Int) -> Unit,
    onStartTopicPaper: (String, Int) -> Unit,
    onOpenSavedReview: (MockTestResultEntity) -> Unit,
    selectedGroupId: String = "ALL",
    onSelectGroupId: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val papers = uiState.topicTestPapers
    val topicGroups = remember(papers) {
        papers.map { it.topicGroupId to it.topicGroupTitle }.distinct()
    }
    var editingTimeForPaper by remember { mutableStateOf<TopicTestPaper?>(null) }

    val visiblePapers = remember(papers, selectedGroupId) {
        if (selectedGroupId == "ALL") papers else papers.filter { it.topicGroupId == selectedGroupId }
    }

    val topicTestHistory = remember(uiState.mockResults) {
        uiState.mockResults.filter { it.testId in TopicTestPapersRepository.allPaperIds }
    }

    val latestAttemptByPaperId = remember(topicTestHistory) {
        topicTestHistory.groupBy { it.testId }.mapValues { (_, list) -> list.firstOrNull() }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 680.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item(key = "tests_hero_banner") {
            BhelCard(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MetricPillBadge(
                        label = "TESTS · TOPIC QUESTION PAPERS",
                        containerColor = ext.tealAccent,
                        contentColor = Color.White,
                        icon = Icons.Filled.Lock
                    )
                    Text(
                        text = "${papers.size} Paper${if (papers.size == 1) "" else "s"} Ready",
                        fontFamily = MonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Attempt Topic Question Papers",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Strict exam mode: answers and explanations stay completely hidden while attempting and unlock ONLY after you submit. Edit the timer anytime before starting.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
                )
                Spacer(modifier = Modifier.height(10.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    MetricPillBadge(
                        label = "Answers Hidden During Test",
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    )
                    MetricPillBadge(
                        label = String.format(
                            Locale.US,
                            "+%.2f / -%.2f Marking",
                            uiState.preferences.positiveMark,
                            uiState.preferences.negativeMark
                        ),
                        containerColor = ext.warningSurface,
                        contentColor = ext.warning
                    )
                    MetricPillBadge(
                        label = "Editable Timer",
                        containerColor = ext.tealSurface,
                        contentColor = ext.onTealSurface,
                        icon = Icons.Filled.Timer
                    )
                }
            }
        }

        item(key = "topic_group_chips") {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedGroupId == "ALL",
                        onClick = { onSelectGroupId("ALL") },
                        label = { Text("All Topics (${papers.size})") },
                        modifier = Modifier.testTag("tests_topic_filter_all")
                    )
                }
                items(topicGroups, key = { it.first }) { (groupId, groupTitle) ->
                    val count = papers.count { it.topicGroupId == groupId }
                    FilterChip(
                        selected = selectedGroupId == groupId,
                        onClick = { onSelectGroupId(groupId) },
                        label = { Text("$groupTitle ($count)") },
                        modifier = Modifier.testTag("tests_topic_filter_$groupId")
                    )
                }
            }
        }

        item(key = "topic_papers_header") {
            SectionHeader(
                title = if (selectedGroupId == "ALL") {
                    "All ${topicGroups.size} Topics · ${papers.size} Practice Papers"
                } else {
                    topicGroups.firstOrNull { it.first == selectedGroupId }?.second ?: "Topic Papers"
                },
                subtitle = "2 papers × 30 MCQs per topic · 25 min default (tap Edit Time to adjust)"
            )
        }

        items(visiblePapers, key = { it.id }) { paper ->
            val selectedMinutes = customDurationsByPaperId[paper.id] ?: paper.defaultDurationMinutes
            val latestResult = latestAttemptByPaperId[paper.id]
            TopicTestPaperCard(
                paper = paper,
                selectedMinutes = selectedMinutes,
                positiveMark = uiState.preferences.positiveMark,
                negativeMark = uiState.preferences.negativeMark,
                latestResult = latestResult,
                onEditTime = { editingTimeForPaper = paper },
                onStartTest = { onStartTopicPaper(paper.id, selectedMinutes) },
                onReviewLatest = latestResult?.let { res -> { onOpenSavedReview(res) } }
            )
        }

        item(key = "future_topics_note") {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                border = BorderStroke(1.dp, ext.cardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Sprint Strategy: 2 Papers × 30 MCQs per Topic",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "All 10 technical topic groups are ready with Paper 1 & Paper 2 (600 MCQs total). Skip blind guesses (-0.25 penalty), aim for 85%+ accuracy, and review missed questions right after submitting.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        item(key = "topic_tests_history_header") {
            SectionHeader(
                title = "Your Submitted Topic Tests",
                subtitle = if (topicTestHistory.isEmpty()) {
                    "Answers & explanations unlock automatically after you submit a paper"
                } else {
                    "${topicTestHistory.size} submitted attempt${if (topicTestHistory.size == 1) "" else "s"} · Tap Review Answers anytime"
                }
            )
        }

        if (topicTestHistory.isEmpty()) {
            item(key = "topic_tests_empty_history") {
                BhelCard {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.History,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(26.dp)
                        )
                        Text(
                            text = "No submitted topic papers yet. Start Paper 1 or Paper 2 on any topic above — full answer key & explanations reveal right after you submit.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            items(topicTestHistory, key = { "topic_hist_${it.id}" }) { res ->
                TopicTestHistoryRowCard(
                    result = res,
                    onOpenReview = { onOpenSavedReview(res) }
                )
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }

    editingTimeForPaper?.let { paper ->
        val initialMins = customDurationsByPaperId[paper.id] ?: paper.defaultDurationMinutes
        EditTestTimeDialog(
            paperTitle = paper.title,
            recommendedMinutes = paper.defaultDurationMinutes,
            initialMinutes = initialMins,
            onDismiss = { editingTimeForPaper = null },
            onConfirmMinutes = { newMins ->
                onUpdatePaperDuration(paper.id, newMins)
                editingTimeForPaper = null
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TopicTestPaperCard(
    paper: TopicTestPaper,
    selectedMinutes: Int,
    positiveMark: Float,
    negativeMark: Float,
    latestResult: MockTestResultEntity?,
    onEditTime: () -> Unit,
    onStartTest: () -> Unit,
    onReviewLatest: (() -> Unit)?
) {
    val ext = BhelTheme.extendedColors
    val isDefaultTime = selectedMinutes == paper.defaultDurationMinutes

    BhelCard(
        borderColor = ext.tealAccent.copy(alpha = 0.45f),
        modifier = Modifier.testTag("topic_paper_card_${paper.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MetricPillBadge(
                label = paper.topicGroupTitle.uppercase(Locale.US),
                containerColor = ext.tealSurface,
                contentColor = ext.onTealSurface
            )
            if (latestResult != null) {
                MetricPillBadge(
                    label = String.format(
                        Locale.US,
                        "Last: %.2f / %.0f (%d%%)",
                        latestResult.netScore,
                        latestResult.maxScore,
                        latestResult.accuracyPercent
                    ),
                    containerColor = ext.successSurface,
                    contentColor = ext.success,
                    icon = Icons.Filled.CheckCircle
                )
            } else {
                MetricPillBadge(
                    label = "Not Attempted",
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = paper.title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = paper.subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(10.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            MetricPillBadge(
                label = "${paper.questionCount} MCQs",
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                icon = Icons.Outlined.Quiz
            )
            MetricPillBadge(
                label = if (isDefaultTime) {
                    "$selectedMinutes min (Recommended)"
                } else {
                    "$selectedMinutes min (Custom)"
                },
                containerColor = ext.tealSurface,
                contentColor = ext.onTealSurface,
                icon = Icons.Filled.Timer
            )
            MetricPillBadge(
                label = String.format(Locale.US, "+%.2f / -%.2f", positiveMark, negativeMark),
                containerColor = ext.warningSurface,
                contentColor = ext.warning
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onEditTime,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("edit_time_${paper.id}")
            ) {
                Icon(
                    imageVector = Icons.Filled.Edit,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Edit Time")
            }
            Button(
                onClick = onStartTest,
                colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("start_topic_paper_${paper.id}")
            ) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Start Test ($selectedMinutes min)")
            }
        }

        if (onReviewLatest != null) {
            Spacer(modifier = Modifier.height(8.dp))
            TextButton(
                onClick = onReviewLatest,
                modifier = Modifier
                    .align(Alignment.End)
                    .heightIn(min = 48.dp)
                    .testTag("review_latest_${paper.id}")
            ) {
                Text("View Last Submitted Answers →", color = ext.tealAccent)
            }
        }
    }
}

@Composable
private fun TopicTestHistoryRowCard(
    result: MockTestResultEntity,
    onOpenReview: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    BhelCard(
        onClick = onOpenReview,
        modifier = Modifier.testTag("topic_history_card_${result.id}")
    ) {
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
                    text = String.format(
                        Locale.US,
                        "%s · %d✓  %d✗  %d skipped · %d%% acc",
                        result.dayKey,
                        result.correctCount,
                        result.wrongCount,
                        result.unattemptedCount,
                        result.accuracyPercent
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = String.format(Locale.US, "%.2f / %.0f", result.netScore, result.maxScore),
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = if (result.netScore < 0f) ext.danger else ext.tealAccent
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(
            onClick = onOpenReview,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("topic_history_review_btn_${result.id}")
        ) {
            Text("Reveal & Review Answers")
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EditTestTimeDialog(
    paperTitle: String,
    recommendedMinutes: Int,
    initialMinutes: Int,
    onDismiss: () -> Unit,
    onConfirmMinutes: (Int) -> Unit
) {
    var minutes by remember { mutableIntStateOf(initialMinutes.coerceIn(1, 180)) }
    var textValue by remember { mutableStateOf(minutes.toString()) }

    fun applyMinutes(candidate: Int) {
        val clamped = candidate.coerceIn(1, 180)
        minutes = clamped
        textValue = clamped.toString()
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Test Timer") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = paperTitle,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Recommended BHEL pace: $recommendedMinutes min for 30 MCQs. Choose a preset or type your preferred minutes (1–180):",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(10, 15, 20, 25, 30, 45, 60).forEach { preset ->
                        FilterChip(
                            selected = minutes == preset,
                            onClick = { applyMinutes(preset) },
                            label = {
                                Text(if (preset == recommendedMinutes) "${preset}m ★" else "${preset}m")
                            },
                            modifier = Modifier.testTag("timer_preset_$preset")
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = { applyMinutes(minutes - 5) },
                        contentPadding = PaddingValues(horizontal = 10.dp),
                        modifier = Modifier.height(48.dp)
                    ) { Text("-5m") }
                    OutlinedTextField(
                        value = textValue,
                        onValueChange = { raw ->
                            val digits = raw.filter { it.isDigit() }.take(3)
                            textValue = digits
                            val parsed = digits.toIntOrNull()
                            if (parsed != null && parsed in 1..180) {
                                minutes = parsed
                            }
                        },
                        label = { Text("Minutes") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("edit_timer_minutes_input")
                    )
                    OutlinedButton(
                        onClick = { applyMinutes(minutes + 5) },
                        contentPadding = PaddingValues(horizontal = 10.dp),
                        modifier = Modifier.height(48.dp)
                    ) { Text("+5m") }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val finalMinutes = (textValue.toIntOrNull() ?: minutes).coerceIn(1, 180)
                    onConfirmMinutes(finalMinutes)
                },
                modifier = Modifier
                    .height(48.dp)
                    .testTag("confirm_edit_timer_button")
            ) {
                Text("Save (${textValue.toIntOrNull()?.coerceIn(1, 180) ?: minutes} min)")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.height(48.dp)
            ) {
                Text("Cancel")
            }
        }
    )
}
