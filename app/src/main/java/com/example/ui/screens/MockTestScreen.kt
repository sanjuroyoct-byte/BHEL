package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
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
import com.example.data.exam.ExamScoringEngine
import com.example.data.exam.TopicTestPapersRepository
import com.example.data.model.BhelSubjects
import com.example.data.model.MockTestBlueprint
import com.example.data.model.MockTestCategory
import com.example.data.model.MockTestResultEntity
import com.example.ui.ActiveMockSession
import com.example.ui.BhelPrepViewModel
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily
import java.util.Locale

private enum class MockWorkspaceTab(val label: String) {
    TESTS("TESTS (Topic Papers)"),
    FULL_MOCKS("FULL MOCKS")
}

private enum class MockHubFilter(val label: String, val category: MockTestCategory?) {
    ALL("All Tests", null),
    FULL_MOCK("Full 150Q Mock", MockTestCategory.FULL_MOCK),
    MIXED("Mixed Subject", MockTestCategory.MIXED_TEST),
    TOPIC("Topic-Wise", MockTestCategory.TOPIC_TEST)
}

@Composable
fun MockTestScreen(
    uiState: BhelUiState,
    activeMock: ActiveMockSession?,
    reviewingSavedMock: MockTestResultEntity?,
    onStartMock: (MockTestBlueprint) -> Unit,
    onStartOfficial2025Mock: () -> Unit = {},
    onStartSectionalMock: (String) -> Unit = {},
    onStartTopicTestPaper: (String, Int) -> Unit = { _, _ -> },
    onSelectAnswer: (String, Int) -> Unit,
    onClearAnswer: (String) -> Unit,
    onToggleReview: (String) -> Unit,
    onJumpToQuestion: (Int) -> Unit,
    onSubmitMock: () -> Unit,
    onExitMock: () -> Unit,
    onOpenSavedReview: (MockTestResultEntity) -> Unit,
    onCloseSavedReview: () -> Unit,
    onOpenTopicLesson: (String) -> Unit = {},
    onOpenExamSettings: () -> Unit = {},
    selectedTopicGroupId: String = "ALL",
    onSelectTopicGroupId: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val customDurationsByPaperId = remember { mutableStateMapOf<String, Int>() }
    var selectedWorkspaceTab by remember { mutableStateOf(MockWorkspaceTab.TESTS) }
    LaunchedEffect(selectedTopicGroupId) {
        if (selectedTopicGroupId != "ALL") {
            selectedWorkspaceTab = MockWorkspaceTab.TESTS
        }
    }
    // 1. Active or freshly-submitted mock test session
    if (activeMock != null) {
        if (activeMock.isSubmitted && activeMock.lastResult != null) {
            BackHandler(onBack = onExitMock)
            val report = activeMock.scoreReport ?: remember(activeMock.lastResult) {
                ExamScoringEngine.evaluate(
                    questions = activeMock.questions,
                    answers = activeMock.answers,
                    positiveMark = activeMock.blueprint.positiveMark,
                    negativeMark = activeMock.blueprint.negativeMark
                )
            }
            MockResultAndReviewView(
                result = activeMock.lastResult,
                questions = activeMock.questions,
                answers = activeMock.answers,
                markedForReview = activeMock.markedForReview,
                scoreReport = report,
                isSavedHistoryReview = false,
                onDone = onExitMock,
                onRetake = {
                    val topicPaper = TopicTestPapersRepository.getPaperById(activeMock.blueprint.id)
                    when {
                        topicPaper != null -> {
                            val mins = customDurationsByPaperId[topicPaper.id] ?: activeMock.blueprint.durationMinutes
                            onStartTopicTestPaper(topicPaper.id, mins)
                        }
                        activeMock.blueprint.category == MockTestCategory.OFFICIAL_PYQ -> onStartOfficial2025Mock()
                        else -> onStartMock(activeMock.blueprint)
                    }
                },
                onOpenTopicLesson = onOpenTopicLesson,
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

    // 2. Saved test review reopened from history
    if (reviewingSavedMock != null) {
        BackHandler(onBack = onCloseSavedReview)
        val lookupSource = if (uiState.allLookupQuestions.isNotEmpty()) uiState.allLookupQuestions else uiState.allQuestions
        val questionLookup = remember(lookupSource) {
            lookupSource.associateBy { it.id }
        }
        val restoredQuestions = remember(reviewingSavedMock.id, questionLookup) {
            ExamScoringEngine.deserializeIdList(reviewingSavedMock.questionIdsSerialized)
                .mapNotNull { questionLookup[it] }
        }
        val restoredAnswers = remember(reviewingSavedMock.id) {
            ExamScoringEngine.deserializeAnswers(reviewingSavedMock.answersSerialized)
        }
        val restoredMarked = remember(reviewingSavedMock.id) {
            ExamScoringEngine.deserializeIdList(reviewingSavedMock.markedForReviewSerialized).toSet()
        }
        val restoredReport = remember(reviewingSavedMock.id, restoredQuestions, restoredAnswers, uiState.preferences) {
            ExamScoringEngine.evaluate(
                questions = restoredQuestions,
                answers = restoredAnswers,
                positiveMark = uiState.preferences.positiveMark,
                negativeMark = uiState.preferences.negativeMark
            )
        }
        val matchingBlueprint = remember(reviewingSavedMock.testId, uiState.mockBlueprints) {
            uiState.mockBlueprints.firstOrNull { it.id == reviewingSavedMock.testId }
        }
        val matchingTopicPaper = remember(reviewingSavedMock.testId) {
            TopicTestPapersRepository.getPaperById(reviewingSavedMock.testId)
        }
        MockResultAndReviewView(
            result = reviewingSavedMock,
            questions = restoredQuestions,
            answers = restoredAnswers,
            markedForReview = restoredMarked,
            scoreReport = restoredReport,
            isSavedHistoryReview = true,
            onDone = onCloseSavedReview,
            onRetake = when {
                matchingTopicPaper != null -> {
                    {
                        val mins = customDurationsByPaperId[matchingTopicPaper.id]
                            ?: matchingTopicPaper.defaultDurationMinutes
                        onCloseSavedReview()
                        onStartTopicTestPaper(matchingTopicPaper.id, mins)
                    }
                }
                reviewingSavedMock.testId == "official_2025_shift1_150" -> {
                    {
                        onCloseSavedReview()
                        onStartOfficial2025Mock()
                    }
                }
                matchingBlueprint != null -> {
                    {
                        onCloseSavedReview()
                        onStartMock(matchingBlueprint)
                    }
                }
                else -> null
            },
            onOpenTopicLesson = onOpenTopicLesson,
            modifier = modifier
        )
        return
    }

    // 3. Dedicated TESTS Column vs FULL MOCKS Workspace
    val ext = BhelTheme.extendedColors
    var selectedFilter by remember { mutableStateOf(MockHubFilter.ALL) }
    val filteredBlueprints = remember(uiState.mockBlueprints, selectedFilter) {
        val cat = selectedFilter.category
        if (cat == null) uiState.mockBlueprints else uiState.mockBlueprints.filter { it.category == cat }
    }

    Column(modifier = modifier.fillMaxSize()) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MockWorkspaceTab.entries.forEach { tab ->
                    val selected = selectedWorkspaceTab == tab
                    Surface(
                        onClick = { selectedWorkspaceTab = tab },
                        shape = RoundedCornerShape(12.dp),
                        color = if (selected) ext.tealSurface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, if (selected) ext.tealAccent else ext.cardBorder),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("tests_column_tab_${tab.name.lowercase()}")
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 10.dp)
                        ) {
                            Text(
                                text = tab.label,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                color = if (selected) ext.onTealSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
        HorizontalDivider(thickness = 1.dp, color = ext.cardBorder)

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            if (selectedWorkspaceTab == MockWorkspaceTab.TESTS) {
                TopicTestsTabContent(
                    uiState = uiState,
                    customDurationsByPaperId = customDurationsByPaperId,
                    onUpdatePaperDuration = { paperId, newMins ->
                        customDurationsByPaperId[paperId] = newMins
                    },
                    onStartTopicPaper = onStartTopicTestPaper,
                    onOpenSavedReview = onOpenSavedReview,
                    selectedGroupId = selectedTopicGroupId,
                    onSelectGroupId = onSelectTopicGroupId
                )
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 680.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
            item(key = "mock_banner") {
                val prefs = uiState.preferences
                BhelCard(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "BHEL ST 2027 CBT Exam Engine",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(
                            onClick = onOpenExamSettings,
                            modifier = Modifier.testTag("mock_configure_rules_button")
                        ) {
                            Icon(Icons.Filled.Settings, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Rules")
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = String.format(
                            Locale.US,
                            "150 Qs · %d min · +%.2f Correct · -%.2f Incorrect · 0 Unanswered · Answers locked until submission.",
                            prefs.examDurationMinutes,
                            prefs.positiveMark,
                            prefs.negativeMark
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        item {
                            MetricPillBadge(
                                label = "Electrical: 100",
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                        item {
                            MetricPillBadge(
                                label = "Reasoning: 20",
                                containerColor = ext.tealSurface,
                                contentColor = ext.onTealSurface
                            )
                        }
                        item {
                            MetricPillBadge(
                                label = "GK: 10",
                                containerColor = ext.tealSurface,
                                contentColor = ext.onTealSurface
                            )
                        }
                        item {
                            MetricPillBadge(
                                label = "English: 20",
                                containerColor = ext.tealSurface,
                                contentColor = ext.onTealSurface
                            )
                        }
                    }
                    if (uiState.todayLatestTest != null) {
                        Spacer(modifier = Modifier.height(10.dp))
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

            // Official 11 Apr 2025 Shift 1 Paper Timed CBT Card
            item(key = "official_2025_cbt_card") {
                val prefs = uiState.preferences
                BhelCard(
                    containerColor = ext.tealSurface.copy(alpha = 0.72f),
                    borderColor = ext.tealAccent
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        MetricPillBadge(
                            label = "AUTHENTIC OFFICIAL PAPER",
                            containerColor = ext.tealAccent,
                            contentColor = Color.White,
                            icon = Icons.Filled.Verified
                        )
                        Text(
                            text = "${prefs.examDurationMinutes} min · 150 Qs",
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = ext.onTealSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "BHEL ST Electrical — 11 April 2025 (Shift 1)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Attempt all 150 real Shift-1 questions under full CBT exam conditions (100 Technical + 20 Reasoning + 10 GK + 20 English) with official key & detailed faculty explanations after submission.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = onStartOfficial2025Mock,
                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("start_official_2025_cbt_button")
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Start Official 2025 Paper CBT (${prefs.examDurationMinutes} min)")
                    }
                }
            }

            // Quick Sectional Timed Tests
            item(key = "sectional_tests_strip") {
                BhelCard {
                    Text(
                        text = "Sectional Timed Drills",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Targeted speed drills for each BHEL CBT section using your configured marking rules.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(
                            listOf(
                                Triple(BhelSubjects.ELECTRICAL_ENGINEERING, "Electrical (50Q · 50m)", "sectional_ee"),
                                Triple(BhelSubjects.REASONING, "Reasoning (20Q · 20m)", "sectional_reas"),
                                Triple(BhelSubjects.ENGLISH, "English (20Q · 15m)", "sectional_eng"),
                                Triple(BhelSubjects.GENERAL_KNOWLEDGE, "GK (10Q · 10m)", "sectional_gk")
                            )
                        ) { (subj, label, tag) ->
                            OutlinedButton(
                                onClick = { onStartSectionalMock(subj) },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag(tag)
                            ) {
                                Text(label, style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }
            }

            item(key = "mock_category_filters") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(MockHubFilter.entries) { filter ->
                        val count = if (filter.category == null) {
                            uiState.mockBlueprints.size
                        } else {
                            uiState.mockBlueprints.count { it.category == filter.category }
                        }
                        FilterChip(
                            selected = selectedFilter == filter,
                            onClick = { selectedFilter = filter },
                            label = { Text("${filter.label} ($count)") },
                            modifier = Modifier.testTag("mock_filter_${filter.name.lowercase()}")
                        )
                    }
                }
            }

            item(key = "mock_list_header") {
                SectionHeader(
                    title = when (selectedFilter) {
                        MockHubFilter.ALL -> "Full Mock, Mixed & Topic-Wise Tests"
                        MockHubFilter.FULL_MOCK -> "Full-Length 150-Question BHEL Mock"
                        MockHubFilter.MIXED -> "Mixed Subject Practice Tests"
                        MockHubFilter.TOPIC -> "Topic-Wise Timed Tests"
                    },
                    subtitle = "Original exam-style practice tests · All submissions saved for review"
                )
            }

            items(filteredBlueprints, key = { it.id }) { blueprint ->
                MockBlueprintCard(
                    blueprint = blueprint,
                    onStart = { onStartMock(blueprint) }
                )
            }

            item(key = "history_header") {
                SectionHeader(
                    title = "Saved Test History",
                    subtitle = if (uiState.mockResults.isEmpty()) {
                        "Submitted tests are saved here for full answer review"
                    } else {
                        "${uiState.mockResults.size} saved test${if (uiState.mockResults.size == 1) "" else "s"} · Tap any result to review answers"
                    }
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
                                    text = "No submitted tests yet",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = "Attempt a Topic-Wise, Mixed, or Full 150-Question BHEL Mock to track score, negative marks, and solutions.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            } else {
                items(uiState.mockResults, key = { "res_${it.id}" }) { res ->
                    MockHistoryRowCard(
                        result = res,
                        onOpenReview = { onOpenSavedReview(res) }
                    )
                }
            }

                item { Spacer(modifier = Modifier.height(12.dp)) }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MockBlueprintCard(
    blueprint: MockTestBlueprint,
    onStart: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val isFullMock = blueprint.category == MockTestCategory.FULL_MOCK || blueprint.category == MockTestCategory.OFFICIAL_PYQ
    val categoryLabel = when (blueprint.category) {
        MockTestCategory.FULL_MOCK -> "FULL BHEL PATTERN"
        MockTestCategory.OFFICIAL_PYQ -> "OFFICIAL 2025 PAPER"
        MockTestCategory.SECTIONAL_TEST -> "SECTIONAL DRILL"
        MockTestCategory.MIXED_TEST -> "MIXED SUBJECT"
        MockTestCategory.TOPIC_TEST -> "TOPIC-WISE"
    }

    BhelCard(
        borderColor = if (isFullMock) ext.tealAccent else ext.cardBorder
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MetricPillBadge(
                label = categoryLabel,
                containerColor = if (isFullMock) ext.tealAccent else MaterialTheme.colorScheme.primaryContainer,
                contentColor = if (isFullMock) Color.White else MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = "+1 / -0.25 / 0",
                style = MaterialTheme.typography.labelSmall,
                color = ext.warning
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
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
        Spacer(modifier = Modifier.height(12.dp))
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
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
                label = "Max ${blueprint.questionCount} Marks",
                containerColor = ext.warningSurface,
                contentColor = ext.warning
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        Button(
            onClick = onStart,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isFullMock) ext.tealAccent else MaterialTheme.colorScheme.primary
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("start_mock_${blueprint.id}")
        ) {
            Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(if (isFullMock) "Start 150-Question Mock (120 min)" else "Start Timed Exam")
        }
    }
}

@Composable
private fun MockHistoryRowCard(
    result: MockTestResultEntity,
    onOpenReview: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val negMarks = if (result.negativeMarksDeducted > 0f || result.wrongCount == 0) {
        result.negativeMarksDeducted
    } else {
        result.wrongCount * 0.25f
    }

    BhelCard(
        modifier = Modifier
            .clickable(onClick = onOpenReview)
            .testTag("saved_mock_card_${result.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = result.testTitle,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = String.format(
                        Locale.US,
                        "%s · %d✓  %d✗ (-%.2f)  %d skipped",
                        result.dayKey,
                        result.correctCount,
                        result.wrongCount,
                        negMarks,
                        result.unattemptedCount
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = String.format(Locale.US, "%.2f / %.0f", result.netScore, result.maxScore),
                    fontFamily = MonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = if (result.netScore < 0f) ext.danger else ext.tealAccent
                )
                Text(
                    text = "${result.accuracyPercent}% acc",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = buildString {
                    append("Time: ${BhelPrepViewModel.formatExamClock(result.durationSeconds)}")
                    if (result.autoSubmitted) append(" · Auto-submitted")
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            OutlinedButton(
                onClick = onOpenReview,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("review_saved_mock_${result.id}")
            ) {
                Icon(
                    imageVector = Icons.Filled.Visibility,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Review Answers", style = MaterialTheme.typography.labelMedium)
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
    var showFullPalette by remember { mutableStateOf(false) }

    BackHandler { showExitDialog = true }

    val question = session.questions.getOrNull(session.currentIndex) ?: return
    val pickedOption = session.answers[question.id]
    val isMarked = question.id in session.markedForReview
    val isLowTime = session.remainingSeconds <= 300

    val paletteListState = rememberLazyListState()
    LaunchedEffect(session.currentIndex) {
        paletteListState.animateScrollToItem(
            index = (session.currentIndex - 2).coerceAtLeast(0)
        )
    }

    val sectionStarts = remember(session.questions) {
        val list = mutableListOf<Pair<String, Int>>()
        var lastSubject: String? = null
        session.questions.forEachIndexed { idx, q ->
            if (q.subject != lastSubject) {
                list.add(q.subject to idx)
                lastSubject = q.subject
            }
        }
        list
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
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
                                style = MaterialTheme.typography.titleSmall,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Ans ${session.answers.size}/${session.questions.size} · Review ${session.markedForReview.size} · Answers hidden",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        MetricPillBadge(
                            label = BhelPrepViewModel.formatExamClock(session.remainingSeconds),
                            containerColor = if (isLowTime) ext.danger else ext.tealSurface,
                            contentColor = if (isLowTime) Color.White else ext.onTealSurface,
                            icon = Icons.Filled.Timer
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showFullPalette = true },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("mock_open_palette_button")
                        ) {
                            Icon(Icons.Filled.Apps, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Palette (${session.questions.size})", style = MaterialTheme.typography.labelMedium)
                        }
                        Button(
                            onClick = { showSubmitDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("mock_submit_button")
                        ) {
                            Text("Submit Exam", style = MaterialTheme.typography.labelMedium)
                        }
                    }

                    // Multi-section quick jump bar (e.g. Electrical / Reasoning / GK / English)
                    if (sectionStarts.size > 1) {
                        Spacer(modifier = Modifier.height(10.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(sectionStarts) { (subj, startIdx) ->
                                val isCurrentSec = question.subject == subj
                                FilterChip(
                                    selected = isCurrentSec,
                                    onClick = { onJumpToQuestion(startIdx) },
                                    label = {
                                        val secCount = session.questions.count { it.subject == subj }
                                        Text("${shortSubjectLabel(subj)} ($secCount)")
                                    },
                                    modifier = Modifier.testTag("mock_section_jump_${shortSubjectLabel(subj).lowercase()}")
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LazyRow(
                        state = paletteListState,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        itemsIndexed(session.questions) { idx, q ->
                            val answered = q.id in session.answers
                            val flagged = q.id in session.markedForReview
                            val current = idx == session.currentIndex

                            val pillBg = when {
                                current -> MaterialTheme.colorScheme.primary
                                answered && flagged -> ext.tealAccent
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
                                    .size(36.dp)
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
                                if (flagged && (answered || current)) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(3.dp)
                                            .size(6.dp)
                                            .clip(CircleShape)
                                            .background(ext.warning)
                                    )
                                }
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
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            MetricPillBadge(
                                label = shortSubjectLabel(question.subject),
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            MetricPillBadge(
                                label = String.format(
                                    Locale.US,
                                    "+%.2f / -%.2f",
                                    session.blueprint.positiveMark,
                                    session.blueprint.negativeMark
                                ),
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = question.question,
                        style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp, lineHeight = 24.sp),
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Strictly NO answer or explanation reveal during active mock test!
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
                            .testTag("mock_prev_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Previous")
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

    if (showFullPalette) {
        FullQuestionPaletteDialog(
            questions = session.questions,
            currentIndex = session.currentIndex,
            answers = session.answers,
            markedForReview = session.markedForReview,
            onSelectQuestion = onJumpToQuestion,
            onRequestSubmit = { showSubmitDialog = true },
            onDismiss = { showFullPalette = false }
        )
    }

    if (showSubmitDialog) {
        val unattempted = session.questions.size - session.answers.size
        AlertDialog(
            onDismissRequest = { showSubmitDialog = false },
            title = { Text("Submit Mock Test?") },
            text = {
                Text(
                    String.format(
                        Locale.US,
                        "Answered: %d / %d\nUnanswered: %d\nMarked for Review: %d\n\nScoring: +%.2f correct, -%.2f incorrect, 0 unanswered. Full solutions will be unlocked after submission.",
                        session.answers.size,
                        session.questions.size,
                        unattempted,
                        session.markedForReview.size,
                        session.blueprint.positiveMark,
                        session.blueprint.negativeMark
                    )
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSubmitDialog = false
                        onSubmitMock()
                    },
                    enabled = !session.isSubmitting && !session.isSubmitted,
                    modifier = Modifier.testTag("confirm_mock_submit_button")
                ) {
                    Text(if (session.isSubmitting) "Submitting..." else "Submit Now")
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
            text = { Text("If you exit without submitting, your current attempt will not be scored or saved.") },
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
