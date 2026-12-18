package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Rule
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudyBlockType
import com.example.data.planner.SprintScheduleRepository
import com.example.data.planner.SprintScheduleRow
import com.example.ui.ActiveFocusTimer
import com.example.ui.BhelPrepViewModel
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MetricPillBadge
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

private enum class SprintFilter(val label: String) {
    ALL("All (11)"),
    PENDING("Pending"),
    DONE("Done")
}

@Suppress("UNUSED_PARAMETER")
@Composable
fun DashboardScreen(
    uiState: BhelUiState,
    focusTimer: ActiveFocusTimer?,
    onContinueLearning: (String) -> Unit,
    onToggleBlock: (StudyBlockEntity) -> Unit,
    onStartBlockTimer: (StudyBlockEntity) -> Unit,
    onToggleTimerPause: () -> Unit,
    onCompleteTimerBlock: () -> Unit,
    onStopTimer: () -> Unit,
    onAddStudyBlock: (String, String, String, Int, StudyBlockType) -> Unit,
    onResetTodayPlan: () -> Unit,
    onOpenLearnTab: () -> Unit,
    onOpenLearnSubtopic: (String) -> Unit,
    onOpenTopicDetail: (String) -> Unit,
    onOpenPracticeWeak: (String) -> Unit,
    onOpenMockTestTab: () -> Unit,
    onOpenFullPlanner: () -> Unit,
    onTogglePlannerTask: (PlannerTaskEntity) -> Unit,
    onRecordPlannerTaskScore: (PlannerTaskEntity, Int, Int) -> Unit,
    onCyclePlannerRevision: (PlannerTaskEntity) -> Unit,
    onStartPlannerTimer: (PlannerTaskEntity) -> Unit,
    onUpdateDailyStudyMinutes: (Int) -> Unit,
    aiMasteredCount: Int = 0,
    aiWeakConceptsCount: Int = 0,
    onOpenAiTeacher: () -> Unit = {},
    onOpenAiTeacherAction: (String, Int) -> Unit = { _, _ -> onOpenAiTeacher() },
    onOpenLearningPathway: () -> Unit = onOpenLearnTab,
    onOpenPreviousPaper: () -> Unit = {},
    onOpenGoldModule1: () -> Unit = { onOpenTopicDetail("ee_01_basic_ee") },
    onOpenPerformanceTab: () -> Unit = {},
    onToggleSprintItem: (String) -> Unit = {},
    onOpenTopicTestsGroup: (String) -> Unit = { onOpenMockTestTab() },
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val rows = SprintScheduleRepository.scheduleRows
    val completedIds = uiState.preferences.completedSprintIds
    val completedCount = rows.count { it.id in completedIds }
    var selectedFilter by remember { mutableStateOf(SprintFilter.ALL) }
    var showStrategyDrawer by remember { mutableStateOf(false) }
    var showRulesCard by remember { mutableStateOf(false) }

    val visibleRows = remember(rows, completedIds, selectedFilter) {
        when (selectedFilter) {
            SprintFilter.ALL -> rows
            SprintFilter.PENDING -> rows.filter { it.id !in completedIds }
            SprintFilter.DONE -> rows.filter { it.id in completedIds }
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .testTag("sprint_schedule_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "sprint_header_card") {
                SprintOverviewHeaderCard(
                    completedCount = completedCount,
                    totalCount = rows.size,
                    daysRemaining = uiState.daysRemaining,
                    showStrategyDrawer = showStrategyDrawer,
                    onToggleStrategyDrawer = { showStrategyDrawer = !showStrategyDrawer }
                )
            }

            if (focusTimer != null) {
                item(key = "active_focus_timer") {
                    ActiveFocusTimerBanner(
                        timer = focusTimer,
                        onTogglePause = onToggleTimerPause,
                        onComplete = onCompleteTimerBlock,
                        onStop = onStopTimer
                    )
                }
            }

            item(key = "sprint_filter_row") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Your Sprint Roadmap",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "$completedCount / ${rows.size} Done",
                        fontFamily = MonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = ext.tealAccent
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(SprintFilter.entries) { filter ->
                        val count = when (filter) {
                            SprintFilter.ALL -> rows.size
                            SprintFilter.PENDING -> rows.size - completedCount
                            SprintFilter.DONE -> completedCount
                        }
                        val label = when (filter) {
                            SprintFilter.ALL -> "All (${rows.size})"
                            SprintFilter.PENDING -> "Pending ($count)"
                            SprintFilter.DONE -> "Done ($count)"
                        }
                        FilterChip(
                            selected = selectedFilter == filter,
                            onClick = { selectedFilter = filter },
                            label = { Text(label) },
                            modifier = Modifier.testTag("sprint_filter_${filter.name.lowercase()}")
                        )
                    }
                }
            }

            if (visibleRows.isEmpty()) {
                item(key = "sprint_empty_filter") {
                    BhelCard(
                        containerColor = ext.successSurface.copy(alpha = 0.7f),
                        borderColor = ext.success.copy(alpha = 0.35f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = ext.success,
                                modifier = Modifier.size(26.dp)
                            )
                            Text(
                                text = if (selectedFilter == SprintFilter.PENDING) {
                                    "Every single sprint item is checked off! Use Mixed Mock Tests & Mistake Notebook to stay sharp."
                                } else {
                                    "No completed sprint items yet. Tap the checkbox on any topic card after finishing its notes and tests."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            } else {
                items(visibleRows, key = { it.id }) { row ->
                    val isChecked = row.id in completedIds
                    SprintScheduleRowCard(
                        row = row,
                        isCompleted = isChecked,
                        onToggleChecked = { onToggleSprintItem(row.id) },
                        onOpenStudyNotes = {
                            if (row.linkedSubtopicId != null) {
                                onOpenLearnSubtopic(row.linkedSubtopicId)
                            } else {
                                onOpenTopicDetail(row.linkedTopicId)
                            }
                        },
                        onOpenTests = {
                            val groupId = row.linkedTestGroupId
                            if (groupId != null) {
                                onOpenTopicTestsGroup(groupId)
                            } else {
                                onOpenMockTestTab()
                            }
                        },
                        onOpenMistakeNotebook = onOpenPerformanceTab
                    )
                }
            }

            item(key = "execution_rules_footer") {
                DailyExecutionRulesCard(
                    expanded = showRulesCard,
                    onToggleExpanded = { showRulesCard = !showRulesCard }
                )
            }

            item(key = "bottom_spacer") {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SprintOverviewHeaderCard(
    completedCount: Int,
    totalCount: Int,
    daysRemaining: Int,
    showStrategyDrawer: Boolean,
    onToggleStrategyDrawer: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val progressFraction = if (totalCount > 0) completedCount.toFloat() / totalCount.toFloat() else 0f

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("sprint_overview_header"),
        shape = MaterialTheme.shapes.large,
        color = ext.heroStart,
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(ext.heroStart, ext.heroEnd)
                    )
                )
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                MetricPillBadge(
                    label = "40-DAY SPRINT PLAN",
                    containerColor = ext.tealAccent.copy(alpha = 0.25f),
                    contentColor = Color.White,
                    icon = Icons.Filled.Bolt
                )
                Text(
                    text = "$daysRemaining Days Left",
                    fontFamily = MonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = ext.onHeroMuted
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = SprintScheduleRepository.PLAN_TITLE,
                style = MaterialTheme.typography.headlineSmall,
                color = ext.onHero
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = SprintScheduleRepository.PLAN_TIMELINE,
                fontFamily = MonoFontFamily,
                fontSize = 13.sp,
                color = ext.onHeroMuted
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Sprint Progress",
                    style = MaterialTheme.typography.labelMedium,
                    color = ext.onHeroMuted
                )
                Text(
                    text = "$completedCount of $totalCount Milestones",
                    fontFamily = MonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = Color.White
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            LinearMeterBar(
                progress = progressFraction,
                height = 8.dp,
                activeColor = Color(0xFF34D399),
                trackColor = Color.White.copy(alpha = 0.16f)
            )

            Spacer(modifier = Modifier.height(12.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                MetricPillBadge(
                    label = "${SprintScheduleRepository.BASELINE_STATUS_TITLE} · ${SprintScheduleRepository.BASELINE_SCORE_SUMMARY}",
                    containerColor = Color(0xFF065F46).copy(alpha = 0.85f),
                    contentColor = Color(0xFFD1FAE5),
                    icon = Icons.Filled.CheckCircle
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                onClick = onToggleStrategyDrawer,
                shape = RoundedCornerShape(12.dp),
                color = Color.White.copy(alpha = 0.10f),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("toggle_weightage_drawer_button")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Lightbulb,
                            contentDescription = null,
                            tint = Color(0xFFFDE68A),
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "80/20 Golden Rule & Exam Weightage",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Icon(
                        imageVector = if (showStrategyDrawer) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = if (showStrategyDrawer) "Collapse strategy" else "Expand strategy",
                        tint = Color.White
                    )
                }
            }

            AnimatedVisibility(visible = showStrategyDrawer) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = SprintScheduleRepository.GOLDEN_RULE_TEXT,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.92f)
                    )
                    HorizontalDivider(thickness = 1.dp, color = Color.White.copy(alpha = 0.16f))
                    Text(
                        text = "Topic-Wise Priority & Weightage",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White
                    )
                    SprintScheduleRepository.weightageSnapshot.forEach { item ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.subjectArea,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White
                                )
                                Text(
                                    text = item.highYieldFocusAreas,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ext.onHeroMuted
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = item.approxQuestions,
                                fontFamily = MonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = Color(0xFF6EE7B7)
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SprintScheduleRowCard(
    row: SprintScheduleRow,
    isCompleted: Boolean,
    onToggleChecked: () -> Unit,
    onOpenStudyNotes: () -> Unit,
    onOpenTests: () -> Unit,
    onOpenMistakeNotebook: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val cardContainer = if (isCompleted) {
        ext.successSurface.copy(alpha = 0.45f)
    } else {
        MaterialTheme.colorScheme.surface
    }
    val cardBorder = if (isCompleted) {
        ext.success.copy(alpha = 0.45f)
    } else {
        ext.cardBorder
    }

    BhelCard(
        containerColor = cardContainer,
        borderColor = cardBorder,
        modifier = Modifier.testTag("sprint_card_${row.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    MetricPillBadge(
                        label = row.dateRange,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    MetricPillBadge(
                        label = row.daysLabel,
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    MetricPillBadge(
                        label = row.phase,
                        containerColor = ext.tealSurface,
                        contentColor = ext.onTealSurface
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "${row.orderNumber}. ${row.topicTitle}",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (isCompleted) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                    textDecoration = if (isCompleted) TextDecoration.LineThrough else TextDecoration.None
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = row.dailyTargets,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(
                onClick = onToggleChecked,
                modifier = Modifier.testTag("sprint_check_${row.id}")
            ) {
                Icon(
                    imageVector = if (isCompleted) Icons.Filled.CheckBox else Icons.Filled.CheckBoxOutlineBlank,
                    contentDescription = if (isCompleted) {
                        "Completed ${row.topicTitle}, tap to uncheck"
                    } else {
                        "Mark ${row.topicTitle} complete"
                    },
                    tint = if (isCompleted) ext.success else MaterialTheme.colorScheme.outline,
                    modifier = Modifier.size(26.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (row.linkedTestGroupId == null) {
                OutlinedButton(
                    onClick = onOpenMistakeNotebook,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("sprint_mistakes_btn_${row.id}")
                ) {
                    Text(
                        text = "Mistake Book",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Button(
                    onClick = onOpenTests,
                    colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("sprint_tests_btn_${row.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Assignment,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Full Mocks",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            } else {
                OutlinedButton(
                    onClick = onOpenStudyNotes,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("sprint_notes_btn_${row.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Study Notes",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Button(
                    onClick = onOpenTests,
                    colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("sprint_tests_btn_${row.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Assignment,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (row.linkedTestGroupId == "dc_machines") "DC Tests (2×30Q)" else "Tests (2×30Q)",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun DailyExecutionRulesCard(
    expanded: Boolean,
    onToggleExpanded: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    BhelCard(
        onClick = onToggleExpanded,
        borderColor = ext.cardBorder,
        modifier = Modifier.testTag("sprint_execution_rules_card")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Rule,
                    contentDescription = null,
                    tint = ext.tealAccent,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "Daily Execution Rules (Prevent Burnout)",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Icon(
                imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                contentDescription = if (expanded) "Hide rules" else "Show rules",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        AnimatedVisibility(visible = expanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SprintScheduleRepository.dailyExecutionRules.forEachIndexed { idx, rule ->
                    Text(
                        text = "${idx + 1}. $rule",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun ActiveFocusTimerBanner(
    timer: ActiveFocusTimer,
    onTogglePause: () -> Unit,
    onComplete: () -> Unit,
    onStop: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    BhelCard(
        containerColor = ext.tealSurface,
        borderColor = ext.tealAccent.copy(alpha = 0.5f)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (timer.isRunning) "STUDY SESSION ACTIVE" else "SESSION PAUSED",
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.onTealSurface
                )
                Text(
                    text = timer.blockTitle,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = BhelPrepViewModel.formatDurationClock(timer.remainingSeconds),
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = ext.onTealSurface
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = onTogglePause,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Icon(
                    imageVector = if (timer.isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(if (timer.isRunning) "Pause" else "Resume")
            }
            Button(
                onClick = onComplete,
                colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Done")
            }
            IconButton(onClick = onStop) {
                Icon(
                    imageVector = Icons.Filled.Stop,
                    contentDescription = "Stop study timer",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
