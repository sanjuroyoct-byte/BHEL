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
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EventRepeat
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Score
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PlannerRevisionStatus
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.PlannerTaskType
import com.example.ui.BhelPrepViewModel
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun StudyPlannerScreen(
    uiState: BhelUiState,
    selectedDay: Int,
    onSelectDay: (Int) -> Unit,
    onToggleTaskCompleted: (PlannerTaskEntity) -> Unit,
    onRecordTaskScore: (PlannerTaskEntity, Int, Int) -> Unit,
    onCycleRevisionStatus: (PlannerTaskEntity) -> Unit,
    onUpdateDailyStudyMinutes: (Int) -> Unit,
    onRescheduleMissedDays: () -> Unit,
    onShiftSelectedDayForward: () -> Unit,
    onSyncWeakRevisions: () -> Unit,
    onStartTaskTimer: (PlannerTaskEntity) -> Unit,
    onOpenLearnSubtopic: (String) -> Unit,
    onOpenPracticeForTask: (PlannerTaskEntity) -> Unit,
    onOpenWeeklyMockTest: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    var dayFilter by remember { mutableStateOf("All Days") }
    var showEditHoursDialog by remember { mutableStateOf(false) }
    var scoreDialogTask by remember { mutableStateOf<PlannerTaskEntity?>(null) }

    val safeSelectedDay = selectedDay.coerceIn(1, uiState.totalPlannerDays.coerceAtLeast(1))
    val allDayNumbers = remember(uiState.totalPlannerDays) {
        (1..uiState.totalPlannerDays.coerceAtLeast(1)).toList()
    }
    val visibleDays = remember(allDayNumbers, dayFilter, uiState.plannerTasksByDay, uiState.currentStudyDay) {
        when (dayFilter) {
            "Weekly Tests" -> allDayNumbers.filter { d ->
                uiState.plannerTasksByDay[d].orEmpty().any { it.typeEnum == PlannerTaskType.WEEKLY_TEST }
            }
            "Spaced Rev." -> allDayNumbers.filter { d ->
                uiState.plannerTasksByDay[d].orEmpty().any { it.typeEnum == PlannerTaskType.SPACED_REVISION }
            }
            "Weak Rev." -> allDayNumbers.filter { d ->
                uiState.plannerTasksByDay[d].orEmpty().any { it.typeEnum == PlannerTaskType.WEAK_REVISION }
            }
            "Missed" -> allDayNumbers.filter { d ->
                d < uiState.currentStudyDay && uiState.plannerTasksByDay[d].orEmpty().any { !it.isCompleted }
            }
            else -> allDayNumbers
        }
    }

    val dayTasks = uiState.plannerTasksByDay[safeSelectedDay].orEmpty()
    val dayPlannedMinutes = dayTasks.sumOf { it.durationMinutes }
    val dayCompletedMinutes = dayTasks.filter { it.isCompleted }.sumOf { it.durationMinutes }
    val dayCompletedCount = dayTasks.count { it.isCompleted }
    val dayCompletionPct = if (dayPlannedMinutes > 0) {
        ((dayCompletedMinutes.toFloat() / dayPlannedMinutes.toFloat()) * 100f).roundToInt().coerceIn(0, 100)
    } else 0
    val selectedDayEpoch = uiState.plannerStartEpochDay + (safeSelectedDay - 1L)
    val selectedDayDateLabel = BhelPrepViewModel.formatShortDate(selectedDayEpoch)
    val isSelectedWeeklyTestDay = dayTasks.any { it.typeEnum == PlannerTaskType.WEEKLY_TEST }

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
            // 1. Personalised Study Planner Summary & Overall Syllabus % Card
            item(key = "planner_overview_card") {
                BhelCard(
                    containerColor = ext.heroStart,
                    borderColor = ext.tealAccent.copy(alpha = 0.35f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        MetricPillBadge(
                            label = "BEGINNER · BHEL ST 2027",
                            containerColor = ext.tealAccent.copy(alpha = 0.24f),
                            contentColor = Color.White,
                            icon = Icons.Filled.School
                        )
                        Text(
                            text = "${uiState.totalPlannerDays}-Day Plan",
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = ext.onHeroMuted
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "OVERALL SYLLABUS COMPLETION",
                                style = MaterialTheme.typography.labelSmall,
                                color = ext.tealAccent
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "${uiState.completedSubtopicsCount} of ${uiState.totalSubtopicsCount} subtopics completed",
                                style = MaterialTheme.typography.bodySmall,
                                color = ext.onHeroMuted
                            )
                        }
                        Text(
                            text = "${uiState.overallSyllabusPercent}%",
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 28.sp,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    LinearMeterBar(
                        progress = uiState.overallSyllabusPercent / 100f,
                        height = 8.dp,
                        activeColor = ext.tealAccent,
                        trackColor = Color.White.copy(alpha = 0.16f)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Editable Daily Study Time Row
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White.copy(alpha = 0.10f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f)),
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
                                    text = "DAILY STUDY AVAILABILITY",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ext.onHeroMuted
                                )
                                Text(
                                    text = "${formatHoursReadable(uiState.preferences.dailyTargetMinutes)} / day · Rebalances timetable",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = Color.White
                                )
                            }
                            Button(
                                onClick = { showEditHoursDialog = true },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = ext.tealAccent,
                                    contentColor = Color.White
                                ),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                modifier = Modifier.testTag("edit_daily_study_time_button")
                            ) {
                                Icon(Icons.Filled.Edit, contentDescription = null, modifier = Modifier.size(15.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Edit Time")
                            }
                        }
                    }
                }
            }

            // 2. Missed-Day Rescheduling & Automatic Weak-Topic Revision Controls
            item(key = "smart_reschedule_and_weak_card") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (uiState.missedTasksCount > 0) {
                        BhelCard(
                            containerColor = ext.warningSurface,
                            borderColor = ext.warning.copy(alpha = 0.45f)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.EventRepeat,
                                    contentDescription = null,
                                    tint = ext.warning,
                                    modifier = Modifier.size(24.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${uiState.missedTasksCount} Missed Task(s) Detected",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "Shift missed unfinished tasks to Day ${uiState.currentStudyDay} and cascade future days cleanly.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Button(
                                onClick = onRescheduleMissedDays,
                                colors = ButtonDefaults.buttonColors(containerColor = ext.warning),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("reschedule_missed_days_button")
                            ) {
                                Icon(Icons.Filled.EventRepeat, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Reschedule Missed Tasks")
                            }
                        }
                    }

                    BhelCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = onShiftSelectedDayForward,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("shift_day_forward_button")
                            ) {
                                Icon(Icons.Filled.EventRepeat, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Missed Day $safeSelectedDay?",
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            OutlinedButton(
                                onClick = onSyncWeakRevisions,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("sync_weak_revisions_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoFixHigh,
                                    contentDescription = null,
                                    tint = ext.tealAccent,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Weak Rev (${uiState.weakRevisionTasksCount})",
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Missed-day shift pushes unfinished tasks forward cleanly. Scores below 60% or weak flags automatically add Weak-Topic Revision tasks.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // 3. Filter Chips + Day-Wise Calendar Strip
            item(key = "planner_filter_chips") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf("All Days", "Weekly Tests", "Spaced Rev.", "Weak Rev.", "Missed")) { chip ->
                        FilterChip(
                            selected = dayFilter == chip,
                            onClick = {
                                dayFilter = chip
                                if (chip == "Weekly Tests" && uiState.weeklyTestDays.isNotEmpty()) {
                                    onSelectDay(uiState.weeklyTestDays.first())
                                }
                            },
                            label = { Text(chip) },
                            modifier = Modifier.testTag("planner_filter_${chip.lowercase().replace(" ", "_").replace(".", "")}")
                        )
                    }
                }
            }

            item(key = "day_selector_strip") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Day-Wise Timetable (${visibleDays.size} days shown)",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        if (safeSelectedDay != uiState.currentStudyDay) {
                            TextButton(
                                onClick = { onSelectDay(uiState.currentStudyDay) },
                                modifier = Modifier.testTag("jump_to_today_day_button")
                            ) {
                                Text("Jump to Today (Day ${uiState.currentStudyDay})")
                            }
                        }
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(visibleDays, key = { "day_chip_$it" }) { dayNum ->
                            val tasksForDay = uiState.plannerTasksByDay[dayNum].orEmpty()
                            val allDone = tasksForDay.isNotEmpty() && tasksForDay.all { it.isCompleted }
                            val isToday = dayNum == uiState.currentStudyDay
                            val isWeeklyTest = tasksForDay.any { it.typeEnum == PlannerTaskType.WEEKLY_TEST }
                            val hasMissed = dayNum < uiState.currentStudyDay && tasksForDay.any { !it.isCompleted }
                            val isSelected = dayNum == safeSelectedDay
                            val dateStr = BhelPrepViewModel.formatShortDate(uiState.plannerStartEpochDay + (dayNum - 1L))

                            Surface(
                                onClick = { onSelectDay(dayNum) },
                                shape = RoundedCornerShape(14.dp),
                                color = when {
                                    isSelected -> ext.tealAccent
                                    allDone -> ext.successSurface
                                    hasMissed -> ext.warningSurface
                                    isWeeklyTest -> MaterialTheme.colorScheme.primaryContainer
                                    else -> MaterialTheme.colorScheme.surface
                                },
                                border = BorderStroke(
                                    width = if (isSelected || isToday) 1.5.dp else 1.dp,
                                    color = when {
                                        isSelected -> ext.tealAccent
                                        isToday -> ext.tealAccent
                                        hasMissed -> ext.warning
                                        else -> ext.cardBorder
                                    }
                                ),
                                modifier = Modifier
                                    .width(82.dp)
                                    .testTag("planner_day_chip_$dayNum")
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        text = if (isToday) "TODAY" else dateStr.uppercase(Locale.US),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isSelected) Color.White.copy(alpha = 0.9f) else MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1
                                    )
                                    Text(
                                        text = "Day $dayNum",
                                        fontFamily = MonoFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                                    )
                                    val statusCaption = when {
                                        allDone -> "Done"
                                        isWeeklyTest -> "Test"
                                        hasMissed -> "Missed"
                                        else -> "${tasksForDay.count { it.isCompleted }}/${tasksForDay.size}"
                                    }
                                    Text(
                                        text = statusCaption,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = when {
                                            isSelected -> Color.White
                                            allDone -> ext.success
                                            hasMissed -> ext.warning
                                            isWeeklyTest -> MaterialTheme.colorScheme.primary
                                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 4. Selected Day Target Card
            item(key = "selected_day_target_card") {
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (isSelectedWeeklyTestDay) Icons.Filled.Assignment else Icons.Filled.CalendarMonth,
                                    contentDescription = null,
                                    tint = ext.tealAccent,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "Day $safeSelectedDay · $selectedDayDateLabel",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = if (isSelectedWeeklyTestDay) {
                                    "Weekly Test & Spaced Revision Day"
                                } else {
                                    "Daily Target: ${formatHoursReadable(dayPlannedMinutes)} (${dayCompletedCount}/${dayTasks.size} tasks)"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "$dayCompletionPct%",
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = if (dayCompletionPct >= 100) ext.success else ext.tealAccent
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    LinearMeterBar(
                        progress = dayCompletionPct / 100f,
                        height = 8.dp,
                        activeColor = if (dayCompletionPct >= 100) ext.success else ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "${formatHoursReadable(dayCompletedMinutes)} completed of ${formatHoursReadable(dayPlannedMinutes)} scheduled",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 5. Day Tasks List
            item(key = "day_tasks_header") {
                SectionHeader(
                    title = "Day $safeSelectedDay Study Tasks (${dayTasks.size})",
                    subtitle = "Learn first, then drill MCQs & log your test score. Manual checkboxes only."
                )
            }

            if (dayTasks.isEmpty()) {
                item(key = "empty_day_tasks") {
                    BhelCard {
                        Text(
                            text = "No tasks scheduled on Day $safeSelectedDay (all tasks may have been shifted forward).",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                items(dayTasks, key = { it.id }) { task ->
                    PlannerTaskCard(
                        task = task,
                        liveTopicScore = uiState.topicPracticeScores[task.topicId],
                        onToggleCompleted = { onToggleTaskCompleted(task) },
                        onOpenLearn = { onOpenLearnSubtopic(task.subtopicId) },
                        onOpenPractice = {
                            if (task.typeEnum == PlannerTaskType.WEEKLY_TEST) {
                                onOpenWeeklyMockTest()
                            } else {
                                onOpenPracticeForTask(task)
                            }
                        },
                        onClickScore = { scoreDialogTask = task },
                        onClickRevisionStatus = { onCycleRevisionStatus(task) },
                        onStartTimer = { onStartTaskTimer(task) }
                    )
                }
            }

            item(key = "manual_policy_note") {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Manual-Only Completion Guarantee: Topics and daily tasks are never marked complete automatically. Every checkbox, score, revision status, and schedule change is saved immediately on your device.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }

    if (showEditHoursDialog) {
        EditDailyStudyTimeDialog(
            currentMinutes = uiState.preferences.dailyTargetMinutes,
            onDismiss = { showEditHoursDialog = false },
            onSaveMinutes = { mins ->
                onUpdateDailyStudyMinutes(mins)
                showEditHoursDialog = false
            }
        )
    }

    scoreDialogTask?.let { task ->
        LogTaskScoreDialog(
            task = task,
            onDismiss = { scoreDialogTask = null },
            onSaveScore = { correct, total ->
                onRecordTaskScore(task, correct, total)
                scoreDialogTask = null
            }
        )
    }
}

@Composable
fun PlannerTaskCard(
    task: PlannerTaskEntity,
    liveTopicScore: Pair<Int, Int>?,
    onToggleCompleted: () -> Unit,
    onOpenLearn: () -> Unit,
    onOpenPractice: () -> Unit,
    onClickScore: () -> Unit,
    onClickRevisionStatus: () -> Unit,
    onStartTimer: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val (typeBg, typeFg) = when (task.typeEnum) {
        PlannerTaskType.CORE_STUDY -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        PlannerTaskType.SPACED_REVISION -> ext.tealSurface to ext.onTealSurface
        PlannerTaskType.WEAK_REVISION -> ext.dangerSurface to ext.danger
        PlannerTaskType.WEEKLY_TEST -> ext.successSurface to ext.success
    }

    val revStatus = task.revisionStatusEnum
    val (revBg, revFg) = when (revStatus) {
        PlannerRevisionStatus.REVISED -> ext.successSurface to ext.success
        PlannerRevisionStatus.FIRST_PASS -> ext.tealSurface to ext.onTealSurface
        PlannerRevisionStatus.SPACED_DUE -> ext.warningSurface to ext.warning
        PlannerRevisionStatus.WEAK_REVISION -> ext.dangerSurface to ext.danger
        PlannerRevisionStatus.NOT_STARTED -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
    }

    val scoreText = when {
        task.testScoreCorrect != null && task.testScoreTotal != null -> {
            val pct = task.scorePercent ?: 0
            "Score: ${task.testScoreCorrect}/${task.testScoreTotal} ($pct%)"
        }
        liveTopicScore != null && liveTopicScore.second > 0 -> {
            val pct = ((liveTopicScore.first.toFloat() / liveTopicScore.second.toFloat()) * 100f).roundToInt()
            "MCQ Avg: ${liveTopicScore.first}/${liveTopicScore.second} ($pct%)"
        }
        else -> "Log Score"
    }
    val scoreIsLow = (task.scorePercent ?: 100) < 60

    BhelCard(
        containerColor = if (task.isCompleted) {
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        borderColor = when {
            task.typeEnum == PlannerTaskType.WEAK_REVISION && !task.isCompleted -> ext.danger.copy(alpha = 0.45f)
            task.typeEnum == PlannerTaskType.WEEKLY_TEST -> ext.success.copy(alpha = 0.45f)
            else -> ext.cardBorder
        },
        modifier = modifier.testTag("planner_task_${task.id}")
    ) {
        // Top row: Manual Completion Checkbox + Badges + Duration
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = { onToggleCompleted() },
                colors = CheckboxDefaults.colors(checkedColor = ext.tealAccent),
                modifier = Modifier.testTag("planner_task_checkbox_${task.id}")
            )
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        MetricPillBadge(
                            label = if (task.spacedLabel.isNotBlank()) task.spacedLabel else task.typeEnum.label,
                            containerColor = typeBg,
                            contentColor = typeFg,
                            icon = when (task.typeEnum) {
                                PlannerTaskType.WEAK_REVISION -> Icons.Filled.WarningAmber
                                PlannerTaskType.WEEKLY_TEST -> Icons.Filled.Assignment
                                PlannerTaskType.SPACED_REVISION -> Icons.Filled.Sync
                                else -> null
                            }
                        )
                        if (task.isRescheduled) {
                            MetricPillBadge(
                                label = "Rescheduled",
                                containerColor = ext.warningSurface,
                                contentColor = ext.warning
                            )
                        }
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Schedule,
                            contentDescription = null,
                            tint = ext.tealAccent,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = formatMinutesPretty(task.durationMinutes),
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = ext.tealAccent
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Subject & Topic
                Text(
                    text = "${task.subject} · ${task.topicTitle}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))

                // Subtopic Title
                Text(
                    text = task.subtopicTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (task.isCompleted) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Interactive Test Score + Revision Status + Focus Timer row
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                Surface(
                    onClick = onClickScore,
                    shape = RoundedCornerShape(10.dp),
                    color = if (scoreIsLow && task.testScoreCorrect != null) ext.dangerSurface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                    border = BorderStroke(
                        1.dp,
                        if (scoreIsLow && task.testScoreCorrect != null) ext.danger.copy(alpha = 0.45f) else ext.cardBorder
                    ),
                    modifier = Modifier.testTag("planner_task_score_${task.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Score,
                            contentDescription = "Record test score",
                            tint = if (scoreIsLow && task.testScoreCorrect != null) ext.danger else ext.tealAccent,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = scoreText,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (scoreIsLow && task.testScoreCorrect != null) ext.danger else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            item {
                Surface(
                    onClick = onClickRevisionStatus,
                    shape = RoundedCornerShape(10.dp),
                    color = revBg,
                    modifier = Modifier.testTag("planner_task_revision_${task.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = if (revStatus == PlannerRevisionStatus.REVISED) Icons.Filled.CheckCircle else Icons.Filled.Flag,
                            contentDescription = "Cycle revision status",
                            tint = revFg,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "Rev: ${revStatus.label}",
                            style = MaterialTheme.typography.labelMedium,
                            color = revFg
                        )
                    }
                }
            }

            if (!task.isCompleted) {
                item {
                    Surface(
                        onClick = onStartTimer,
                        shape = RoundedCornerShape(10.dp),
                        color = ext.tealSurface,
                        modifier = Modifier.testTag("planner_task_timer_${task.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Timer,
                                contentDescription = "Start focus timer",
                                tint = ext.onTealSurface,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "Timer",
                                style = MaterialTheme.typography.labelMedium,
                                color = ext.onTealSurface
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Action Buttons: Learn + Practice MCQ
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onOpenLearn,
                colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("planner_task_learn_${task.id}")
            ) {
                Icon(Icons.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Learn", maxLines = 1)
            }
            OutlinedButton(
                onClick = onOpenPractice,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("planner_task_practice_${task.id}")
            ) {
                Icon(
                    imageVector = if (task.typeEnum == PlannerTaskType.WEEKLY_TEST) Icons.Filled.Assignment else Icons.Filled.Quiz,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (task.typeEnum == PlannerTaskType.WEEKLY_TEST) "Take Test" else "Practice MCQ",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun EditDailyStudyTimeDialog(
    currentMinutes: Int,
    onDismiss: () -> Unit,
    onSaveMinutes: (Int) -> Unit
) {
    val ext = BhelTheme.extendedColors
    var hoursFloat by remember { mutableFloatStateOf((currentMinutes.coerceIn(120, 720) / 60f)) }
    val selectedMinutes = ((hoursFloat * 2f).roundToInt() * 30).coerceIn(120, 720)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Daily Study Time") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Changing your daily study availability automatically rebalances all remaining days in your BHEL ST timetable while preserving completed tasks.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Daily Availability",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(
                        text = "${formatHoursReadable(selectedMinutes)} / day",
                        fontFamily = MonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = ext.tealAccent
                    )
                }
                Slider(
                    value = selectedMinutes / 60f,
                    onValueChange = { hoursFloat = it },
                    valueRange = 2f..12f,
                    steps = 19,
                    colors = SliderDefaults.colors(
                        thumbColor = ext.tealAccent,
                        activeTrackColor = ext.tealAccent
                    ),
                    modifier = Modifier.testTag("daily_study_time_slider")
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(4, 6, 8, 10, 12).forEach { hrs ->
                        FilterChip(
                            selected = selectedMinutes == hrs * 60,
                            onClick = { hoursFloat = hrs.toFloat() },
                            label = { Text("${hrs}h") },
                            modifier = Modifier.testTag("preset_hours_$hrs")
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSaveMinutes(selectedMinutes) },
                colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                modifier = Modifier.testTag("save_daily_study_time_button")
            ) {
                Text("Save & Rebalance")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
fun LogTaskScoreDialog(
    task: PlannerTaskEntity,
    onDismiss: () -> Unit,
    onSaveScore: (Int, Int) -> Unit
) {
    val ext = BhelTheme.extendedColors
    var total by remember { mutableIntStateOf(task.testScoreTotal ?: 10) }
    var correct by remember { mutableIntStateOf((task.testScoreCorrect ?: 7).coerceIn(0, total)) }
    val pct = if (total > 0) ((correct.toFloat() / total.toFloat()) * 100f).roundToInt() else 0

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Record Task Test Score") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "${task.topicTitle} · ${task.subtopicTitle}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = "Total Questions: $total",
                    style = MaterialTheme.typography.labelLarge
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(5, 10, 20, 25).forEach { qCount ->
                        FilterChip(
                            selected = total == qCount,
                            onClick = {
                                total = qCount
                                correct = correct.coerceIn(0, qCount)
                            },
                            label = { Text("$qCount Qs") }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Correct: $correct / $total",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(
                        text = "$pct%",
                        fontFamily = MonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = if (pct < 60) ext.danger else ext.success
                    )
                }

                Slider(
                    value = correct.toFloat(),
                    onValueChange = { correct = it.roundToInt().coerceIn(0, total) },
                    valueRange = 0f..total.toFloat(),
                    steps = (total - 1).coerceAtLeast(0),
                    colors = SliderDefaults.colors(
                        thumbColor = if (pct < 60) ext.danger else ext.tealAccent,
                        activeTrackColor = if (pct < 60) ext.danger else ext.tealAccent
                    ),
                    modifier = Modifier.testTag("task_score_slider")
                )

                if (pct < 60) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = ext.dangerSurface,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Score is below 60% — saving will automatically schedule a Weak-Topic Revision task for this topic.",
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.danger,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSaveScore(correct, total) },
                colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                modifier = Modifier.testTag("save_task_score_button")
            ) {
                Text("Save Score")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

fun formatHoursReadable(minutes: Int): String {
    val hrs = minutes / 60
    val rem = minutes % 60
    return when {
        rem == 0 -> "${hrs}.0 hrs"
        else -> String.format(Locale.US, "%.1f hrs", minutes / 60f)
    }
}

fun formatMinutesPretty(minutes: Int): String {
    val h = minutes / 60
    val m = minutes % 60
    return when {
        h == 0 -> "${m}m"
        m == 0 -> "${h}h"
        else -> "${h}h ${m}m"
    }
}
