package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.PlannerTaskType
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudyBlockType
import com.example.data.model.SyllabusTopicEntity
import com.example.ui.ActiveFocusTimer
import com.example.ui.BhelPrepViewModel
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.CircularProgressRing
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MasteryFiveStatePillRow
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.NextRecommendedActionStrip
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatMiniCard
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily
import java.util.Locale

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
    modifier: Modifier = Modifier
) {
    var showAddBlockDialog by remember { mutableStateOf(false) }
    var showEditHoursDialog by remember { mutableStateOf(false) }
    var scoreDialogTask by remember { mutableStateOf<PlannerTaskEntity?>(null) }
    val todayPlannerTasks = uiState.plannerTasksByDay[uiState.currentStudyDay].orEmpty()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Exam Countdown & 1-Tap Open Next Lesson Hero Banner
            item(key = "hero_countdown") {
                val nextLesson = remember(uiState.allSubtopics, uiState.syllabusTopics) {
                    val eeTopics = uiState.syllabusTopics
                        .filter { it.subject == com.example.data.model.BhelSubjects.ELECTRICAL_ENGINEERING }
                        .sortedBy { it.topicNumber }
                    eeTopics.firstNotNullOfOrNull { t ->
                        uiState.subtopicsByTopicId[t.id].orEmpty()
                            .sortedBy { it.sortOrder }
                            .firstOrNull { !it.isCompleted }
                    } ?: uiState.allSubtopics.firstOrNull { !it.isCompleted }
                        ?: uiState.allSubtopics.firstOrNull()
                }
                ExamCountdownHeroCard(
                    uiState = uiState,
                    nextLessonTitle = nextLesson?.title,
                    onContinueLearning = {
                        if (nextLesson != null) {
                            onOpenLearnSubtopic(nextLesson.id)
                        } else {
                            uiState.continueTopic?.let { onContinueLearning(it.id) } ?: onOpenLearnTab()
                        }
                    }
                )
            }

            // 1a. YOUR LESSONS — 1-Tap Direct Access (eliminates hunting through folders!)
            item(key = "dashboard_direct_lessons_card") {
                YourNextLessonsCard(
                    uiState = uiState,
                    onOpenSubtopic = onOpenLearnSubtopic,
                    onBrowseAllLessons = onOpenLearnTab
                )
            }

            // 1b. Compact 3-Tile Quick Shortcuts (2025 Official Paper · AI Teacher · Pathway)
            item(key = "bhel_quick_shortcuts_row") {
                QuickStudyShortcutsRow(
                    paperQuestionCount = uiState.official2025PaperSummary.totalQuestions,
                    masteredLessons = uiState.electricalPathway.masteredLessons,
                    totalLessons = uiState.electricalPathway.totalLessons,
                    onOpenPreviousPaper = onOpenPreviousPaper,
                    onOpenAiTeacher = onOpenAiTeacher,
                    onOpenLearningPathway = onOpenLearningPathway
                )
            }

            // 1c. Dedicated TESTS Column Shortcut (Topic Question Papers)
            item(key = "dashboard_topic_tests_shortcut") {
                val ext = BhelTheme.extendedColors
                val paperCount = uiState.topicTestPapers.size
                BhelCard(
                    containerColor = ext.tealSurface.copy(alpha = 0.72f),
                    borderColor = ext.tealAccent.copy(alpha = 0.55f),
                    onClick = onOpenMockTestTab,
                    modifier = Modifier.testTag("dashboard_topic_tests_shortcut_card")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "TESTS · TOPIC QUESTION PAPERS",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = ext.onTealSurface
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "DC Machines Papers 1 & 2 ($paperCount Papers · 30 MCQs each)",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Editable timer · Answers revealed only after submit",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open TESTS",
                            tint = ext.tealAccent
                        )
                    }
                }
            }

            // Active Focus Timer Banner (when studying a block)
            if (focusTimer != null) {
                item(key = "focus_timer") {
                    ActiveFocusTimerCard(
                        timer = focusTimer,
                        onTogglePause = onToggleTimerPause,
                        onComplete = onCompleteTimerBlock,
                        onStop = onStopTimer
                    )
                }
            }

            // 2. Daily Completion % & Key Metrics Grid (Technical Syllabus Progress + Today's Test Score)
            item(key = "daily_progress_overview") {
                DailyCompletionSummaryCard(
                    uiState = uiState,
                    onOpenMockTest = onOpenMockTestTab
                )
            }

            item(key = "kpi_row") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val techSummary = uiState.subjectSummaries.firstOrNull { it.isTechnical }
                    val doneTechSubs = techSummary?.completedSubtopics ?: 0
                    val totalTechSubs = techSummary?.subtopicCount ?: 0
                    StatMiniCard(
                        icon = Icons.Outlined.AutoStories,
                        iconTint = BhelTheme.extendedColors.tealAccent,
                        iconBg = BhelTheme.extendedColors.tealSurface,
                        label = "Technical Syllabus",
                        value = "${uiState.technicalSyllabusPercent}%",
                        supporting = "$doneTechSubs/$totalTechSubs subtopics · 11 topics",
                        onClick = onOpenLearnTab,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("kpi_technical_syllabus_card")
                    )

                    val todayTest = uiState.todayLatestTest
                    StatMiniCard(
                        icon = Icons.Outlined.Assessment,
                        iconTint = if (todayTest != null) BhelTheme.extendedColors.success else MaterialTheme.colorScheme.primary,
                        iconBg = if (todayTest != null) BhelTheme.extendedColors.successSurface else MaterialTheme.colorScheme.primaryContainer,
                        label = "Today's Test Score",
                        value = if (todayTest != null) {
                            String.format(Locale.US, "%.1f/%.0f", todayTest.netScore, todayTest.maxScore)
                        } else {
                            "—"
                        },
                        supporting = if (todayTest != null) {
                            "${todayTest.accuracyPercent}% acc · ${todayTest.correctCount}/${todayTest.totalQuestions} right"
                        } else {
                            "Tap to start daily sprint"
                        },
                        onClick = onOpenMockTestTab,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("kpi_todays_test_score_card")
                    )
                }
            }

            item(key = "daily_allocation_and_targets") {
                DailyAllocationAndTargetCard(
                    uiState = uiState,
                    onOpenPerformanceTab = onOpenPerformanceTab
                )
            }

            // 3. Today's Personalised Study Plan (Day X of Timetable)
            item(key = "study_plan_header") {
                val plannedHrs = uiState.plannedStudyMinutes / 60f
                val doneHrs = uiState.completedStudyMinutes / 60f
                SectionHeader(
                    title = "Today's Study Plan (Day ${uiState.currentStudyDay})",
                    subtitle = String.format(
                        Locale.US,
                        "%.1f / %.1f hrs · %d/%d tasks · Overall syllabus %d%%",
                        doneHrs,
                        plannedHrs,
                        todayPlannerTasks.count { it.isCompleted },
                        todayPlannerTasks.size,
                        uiState.overallSyllabusPercent
                    ),
                    actionLabel = "Full Planner →",
                    actionTestTag = "open_full_planner_button",
                    onActionClick = onOpenFullPlanner
                )
            }

            if (todayPlannerTasks.isNotEmpty()) {
                items(todayPlannerTasks, key = { "dash_plan_${it.id}" }) { task ->
                    PlannerTaskCard(
                        task = task,
                        liveTopicScore = uiState.topicPracticeScores[task.topicId],
                        onToggleCompleted = { onTogglePlannerTask(task) },
                        onOpenLearn = { onOpenLearnSubtopic(task.subtopicId) },
                        onOpenPractice = {
                            if (task.typeEnum == PlannerTaskType.WEEKLY_TEST) {
                                onOpenMockTestTab()
                            } else {
                                onOpenPracticeWeak(task.subject)
                            }
                        },
                        onClickScore = { scoreDialogTask = task },
                        onClickRevisionStatus = { onCyclePlannerRevision(task) },
                        onStartTimer = { onStartPlannerTimer(task) }
                    )
                }

                item(key = "dashboard_planner_quick_actions") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showEditHoursDialog = true },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("dashboard_edit_hours_button")
                        ) {
                            Text(
                                text = "Edit ${formatHoursReadable(uiState.preferences.dailyTargetMinutes)}/day",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Button(
                            onClick = onOpenFullPlanner,
                            colors = ButtonDefaults.buttonColors(containerColor = BhelTheme.extendedColors.tealAccent),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("dashboard_view_timetable_button")
                        ) {
                            Text(
                                text = "Day-Wise Timetable",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            } else {
                items(uiState.studyBlocks, key = { "block_${it.id}" }) { block ->
                    StudyPlanBlockRow(
                        block = block,
                        isTimerActive = focusTimer?.blockId == block.id,
                        onToggleComplete = { onToggleBlock(block) },
                        onStartTimer = { onStartBlockTimer(block) },
                        onOpenLinkedTopic = { onOpenTopicDetail(block.topicId) }
                    )
                }
            }

            // 4. Weak Topics & Revision Due
            item(key = "weak_topics_header") {
                SectionHeader(
                    title = "Weak Topics & Revision Due",
                    subtitle = "${uiState.weakAndRevisionTopics.size} priority areas flagged for BHEL ST",
                    actionLabel = "All Topics",
                    actionTestTag = "view_all_topics_button",
                    onActionClick = onOpenLearnTab
                )
            }

            if (uiState.weakAndRevisionTopics.isEmpty()) {
                item(key = "no_weak_topics") {
                    BhelCard(
                        containerColor = BhelTheme.extendedColors.successSurface,
                        borderColor = BhelTheme.extendedColors.success.copy(alpha = 0.35f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = BhelTheme.extendedColors.success,
                                modifier = Modifier.size(28.dp)
                            )
                            Column {
                                Text(
                                    text = "All revision topics caught up!",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Take a timed sectional mock to discover new weak spots.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            } else {
                items(uiState.weakAndRevisionTopics.take(4), key = { "weak_${it.id}" }) { topic ->
                    val subs = uiState.subtopicsByTopicId[topic.id].orEmpty()
                    WeakTopicActionCard(
                        topic = topic,
                        completedSubtopics = subs.count { it.isCompleted },
                        totalSubtopics = subs.size,
                        onRevise = { onOpenTopicDetail(topic.id) },
                        onPractice = { onOpenPracticeWeak(topic.subject) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }

    if (showAddBlockDialog) {
        AddStudyBlockDialog(
            onDismiss = { showAddBlockDialog = false },
            onAdd = { slot, title, subject, minutes, type ->
                onAddStudyBlock(slot, title, subject, minutes, type)
                showAddBlockDialog = false
            }
        )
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
                onRecordPlannerTaskScore(task, correct, total)
                scoreDialogTask = null
            }
        )
    }
}

@Composable
private fun ExamCountdownHeroCard(
    uiState: BhelUiState,
    nextLessonTitle: String? = null,
    onContinueLearning: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = ext.heroStart,
        shadowElevation = 2.dp
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.img_bhel_hero_banner_1796916867400),
                contentDescription = stringResource(id = R.string.cd_hero_banner),
                contentScale = ContentScale.Crop,
                alpha = 0.42f,
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                ext.heroStart.copy(alpha = 0.94f),
                                ext.heroStart.copy(alpha = 0.72f),
                                ext.heroEnd.copy(alpha = 0.45f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MetricPillBadge(
                        label = "BHEL ST 2027 · ELECTRICAL",
                        containerColor = ext.tealAccent.copy(alpha = 0.22f),
                        contentColor = Color.White,
                        icon = Icons.Filled.Bolt
                    )
                    Text(
                        text = uiState.examDateFormatted,
                        style = MaterialTheme.typography.labelSmall,
                        color = ext.onHeroMuted
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "EXAM COUNTDOWN",
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.tealAccent
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = "${uiState.daysRemaining}",
                                fontFamily = MonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 42.sp,
                                lineHeight = 44.sp,
                                color = ext.onHero
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Days Left",
                                style = MaterialTheme.typography.titleMedium,
                                color = ext.onHeroMuted,
                                modifier = Modifier.padding(bottom = 7.dp)
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color.White.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.18f))
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalAlignment = Alignment.End
                        ) {
                            Text(
                                text = "TARGET",
                                style = MaterialTheme.typography.labelSmall,
                                color = ext.onHeroMuted
                            )
                            Text(
                                text = "${uiState.preferences.dailyTargetMinutes / 60}h / Day",
                                fontFamily = MonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                val nextTopicTitle = nextLessonTitle ?: uiState.continueTopic?.title ?: "Basic terminology and their concept"

                Button(
                    onClick = onContinueLearning,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("continue_learning_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ext.tealAccent,
                        contentColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = if (uiState.completedSubtopicsCount == 0) "Start Lesson 1 Now" else "Continue Next Lesson",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White
                        )
                        Text(
                            text = nextTopicTitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.92f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ActiveFocusTimerCard(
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
                Spacer(modifier = Modifier.height(2.dp))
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
                fontSize = 22.sp,
                color = ext.onTealSurface
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        val progress = if (timer.totalSeconds > 0) {
            1f - (timer.remainingSeconds.toFloat() / timer.totalSeconds.toFloat())
        } else 0f
        LinearMeterBar(progress = progress, activeColor = ext.tealAccent)
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = onTogglePause,
                modifier = Modifier
                    .weight(1f)
                    .testTag("focus_timer_pause_button")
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
                    .testTag("focus_timer_complete_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Mark Done")
            }
            IconButton(
                onClick = onStop,
                modifier = Modifier.testTag("focus_timer_stop_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.Stop,
                    contentDescription = "Stop study timer",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DailyCompletionSummaryCard(
    uiState: BhelUiState,
    onOpenMockTest: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val todayTasks = uiState.plannerTasksByDay[uiState.currentStudyDay].orEmpty()
    val completedBlocks = if (todayTasks.isNotEmpty()) todayTasks.count { it.isCompleted } else uiState.studyBlocks.count { it.isCompleted }
    val totalBlocks = if (todayTasks.isNotEmpty()) todayTasks.size else uiState.studyBlocks.size

    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CircularProgressRing(
                progress = uiState.dailyCompletionPercent / 100f,
                size = 82.dp,
                strokeWidth = 8.dp,
                activeColor = ext.tealAccent,
                centerValue = "${uiState.dailyCompletionPercent}%",
                centerCaption = "TODAY"
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Daily Completion",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                val doneHours = uiState.completedStudyMinutes / 60f
                val totalHours = uiState.plannedStudyMinutes / 60f
                Text(
                    text = String.format(
                        Locale.US,
                        "%.1f of %.1f study hours logged (%d/%d tasks)",
                        doneHours,
                        totalHours,
                        completedBlocks,
                        totalBlocks
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    MetricPillBadge(
                        label = "${uiState.totalPracticeSolved} MCQs Solved",
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    if (uiState.todayLatestTest == null) {
                        Text(
                            text = "Take Daily Test →",
                            style = MaterialTheme.typography.labelMedium,
                            color = ext.tealAccent,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable(onClick = onOpenMockTest)
                                .padding(horizontal = 4.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StudyPlanBlockRow(
    block: StudyBlockEntity,
    isTimerActive: Boolean,
    onToggleComplete: () -> Unit,
    onStartTimer: () -> Unit,
    onOpenLinkedTopic: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val typeEnum = StudyBlockType.entries.firstOrNull { it.name == block.blockType } ?: StudyBlockType.CONCEPT
    val badgeBg = when (typeEnum) {
        StudyBlockType.CONCEPT -> MaterialTheme.colorScheme.primaryContainer
        StudyBlockType.PRACTICE -> ext.tealSurface
        StudyBlockType.REVISION -> ext.warningSurface
        StudyBlockType.TEST -> ext.successSurface
    }
    val badgeFg = when (typeEnum) {
        StudyBlockType.CONCEPT -> MaterialTheme.colorScheme.onPrimaryContainer
        StudyBlockType.PRACTICE -> ext.onTealSurface
        StudyBlockType.REVISION -> ext.warning
        StudyBlockType.TEST -> ext.success
    }

    BhelCard(
        containerColor = if (block.isCompleted) {
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        borderColor = if (isTimerActive) ext.tealAccent else ext.cardBorder,
        onClick = onToggleComplete,
        modifier = Modifier.testTag("study_block_${block.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            IconButton(
                onClick = onToggleComplete,
                modifier = Modifier
                    .size(40.dp)
                    .testTag("study_block_check_${block.id}")
            ) {
                Icon(
                    imageVector = if (block.isCompleted) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                    contentDescription = if (block.isCompleted) "Completed study block" else "Mark study block complete",
                    tint = if (block.isCompleted) ext.tealAccent else MaterialTheme.colorScheme.outline,
                    modifier = Modifier.size(26.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Schedule,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = "${block.timeSlot} · ${formatMinutesShort(block.durationMinutes)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    MetricPillBadge(
                        label = typeEnum.label,
                        containerColor = badgeBg,
                        contentColor = badgeFg
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = block.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (block.isCompleted) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                    textDecoration = if (block.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = block.subject,
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.tealAccent,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable(onClick = onOpenLinkedTopic)
                            .padding(vertical = 4.dp)
                    )

                    AnimatedVisibility(visible = !block.isCompleted) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = ext.tealSurface,
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .clickable(onClick = onStartTimer)
                                .testTag("start_timer_block_${block.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Timer,
                                    contentDescription = null,
                                    tint = ext.onTealSurface,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = if (isTimerActive) "Running" else "Focus",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = ext.onTealSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WeakTopicActionCard(
    topic: SyllabusTopicEntity,
    completedSubtopics: Int,
    totalSubtopics: Int,
    onRevise: () -> Unit,
    onPractice: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    BhelCard(
        onClick = onRevise,
        modifier = Modifier.testTag("weak_topic_${topic.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StatusBadgePill(status = topic.status)
                    if (topic.isWeak) {
                        MetricPillBadge(
                            label = "Weak Topic",
                            containerColor = ext.dangerSurface,
                            contentColor = ext.danger,
                            icon = Icons.Filled.WarningAmber
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = topic.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "${topic.subject} · $completedSubtopics/$totalSubtopics subtopics done",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = "${topic.progressPercent}%",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        LinearMeterBar(
            progress = topic.progressPercent / 100f,
            height = 6.dp,
            activeColor = if (topic.isWeak) ext.warning else ext.tealAccent
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = onRevise,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Text("Revise Notes", style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Button(
                onClick = onPractice,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Text("Drill MCQs", style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun AddStudyBlockDialog(
    onDismiss: () -> Unit,
    onAdd: (String, String, String, Int, StudyBlockType) -> Unit
) {
    var timeSlot by remember { mutableStateOf("21:00 – 22:00") }
    var title by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("Electrical Machines") }
    var durationMinutes by remember { mutableIntStateOf(60) }
    var selectedType by remember { mutableStateOf(StudyBlockType.CONCEPT) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Study Plan Block") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Study Goal / Topic") },
                    placeholder = { Text("e.g., Synchronous Motor V-Curves") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("add_block_title_input")
                )
                OutlinedTextField(
                    value = timeSlot,
                    onValueChange = { timeSlot = it },
                    label = { Text("Time Slot") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = subject,
                    onValueChange = { subject = it },
                    label = { Text("Subject") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = "Duration: ${formatMinutesShort(durationMinutes)}",
                    style = MaterialTheme.typography.labelMedium
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(30, 60, 90, 120).forEach { mins ->
                        FilterChip(
                            selected = durationMinutes == mins,
                            onClick = { durationMinutes = mins },
                            label = { Text(formatMinutesShort(mins)) }
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    StudyBlockType.entries.take(3).forEach { type ->
                        FilterChip(
                            selected = selectedType == type,
                            onClick = { selectedType = type },
                            label = { Text(type.label.substringBefore(" ")) }
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onAdd(timeSlot, title, subject, durationMinutes, selectedType) },
                enabled = title.isNotBlank(),
                modifier = Modifier.testTag("confirm_add_block_button")
            ) {
                Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Add Block")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
private fun YourNextLessonsCard(
    uiState: BhelUiState,
    onOpenSubtopic: (String) -> Unit,
    onBrowseAllLessons: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val orderedLessons = remember(uiState.syllabusTopics, uiState.subtopicsByTopicId) {
        val eeTopics = uiState.syllabusTopics
            .filter { it.subject == com.example.data.model.BhelSubjects.ELECTRICAL_ENGINEERING }
            .sortedBy { it.topicNumber }
        val flattened = eeTopics.flatMap { topic ->
            uiState.subtopicsByTopicId[topic.id].orEmpty()
                .sortedBy { it.sortOrder }
                .mapIndexed { idx, sub -> Triple(topic, idx + 1, sub) }
        }
        val upcoming = flattened.filter { !it.third.isCompleted }
        (if (upcoming.isNotEmpty()) upcoming else flattened).take(3)
    }

    BhelCard(
        borderColor = ext.tealAccent.copy(alpha = 0.45f),
        modifier = Modifier.testTag("dashboard_your_next_lessons_card")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Your Lessons (Start Here)",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Tap any lesson below to open full notes, diagrams & solved numericals",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            orderedLessons.forEachIndexed { idx, (topic, lessonNum, sub) ->
                val isFirst = idx == 0
                Surface(
                    onClick = { onOpenSubtopic(sub.id) },
                    shape = RoundedCornerShape(12.dp),
                    color = if (isFirst) ext.tealSurface.copy(alpha = 0.7f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.42f),
                    border = BorderStroke(
                        width = if (isFirst) 1.2.dp else 1.dp,
                        color = if (isFirst) ext.tealAccent else ext.cardBorder
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("dashboard_direct_lesson_${sub.id}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(if (isFirst) ext.tealAccent else MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${topic.topicNumber}.$lessonNum",
                                fontFamily = MonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                color = if (isFirst) Color.White else MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = sub.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Module ${topic.topicNumber}: ${topic.title}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open lesson",
                            tint = if (isFirst) ext.tealAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onBrowseAllLessons,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("dashboard_browse_all_lessons_button")
        ) {
            Icon(Icons.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("View All 11 Electrical Modules & Non-Tech Lessons")
        }
    }
}

@Composable
private fun QuickStudyShortcutsRow(
    paperQuestionCount: Int,
    masteredLessons: Int,
    totalLessons: Int,
    onOpenPreviousPaper: () -> Unit,
    onOpenAiTeacher: () -> Unit,
    onOpenLearningPathway: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ShortcutMiniTile(
            icon = Icons.Filled.Verified,
            title = "2025 Paper",
            subtitle = "$paperQuestionCount Qs",
            accent = ext.tealAccent,
            onClick = onOpenPreviousPaper,
            modifier = Modifier
                .weight(1f)
                .testTag("dashboard_official_2025_paper_card")
        )
        ShortcutMiniTile(
            icon = Icons.Filled.AutoAwesome,
            title = "AI Teacher",
            subtitle = "1-on-1 Tutor",
            accent = MaterialTheme.colorScheme.primary,
            onClick = onOpenAiTeacher,
            modifier = Modifier
                .weight(1f)
                .testTag("dashboard_shortcut_ai_teacher")
        )
        ShortcutMiniTile(
            icon = Icons.Filled.Timeline,
            title = "Pathway",
            subtitle = "$masteredLessons/$totalLessons done",
            accent = ext.warning,
            onClick = onOpenLearningPathway,
            modifier = Modifier
                .weight(1f)
                .testTag("dashboard_shortcut_pathway")
        )
    }
}

@Composable
private fun ShortcutMiniTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, BhelTheme.extendedColors.cardBorder),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun DailyAllocationAndTargetCard(
    uiState: BhelUiState,
    onOpenPerformanceTab: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val alloc = uiState.dailyAllocation
    val targetQ = uiState.preferences.dailyQuestionTarget.coerceAtLeast(1)
    val qProgress = (uiState.todayQuestionsSolvedCount.toFloat() / targetQ.toFloat()).coerceIn(0f, 1f)

    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Daily 4h / 2h / 1h / 1h Allocation",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "${uiState.todayQuestionsSolvedCount}/$targetQ Qs today",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = ext.tealAccent
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        LinearMeterBar(progress = qProgress, activeColor = ext.tealAccent, height = 6.dp)
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            AllocationMiniPill(
                title = "Tech Concepts",
                value = formatMinutesShort(alloc.techConceptMinutes),
                accent = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f)
            )
            AllocationMiniPill(
                title = "Tech MCQs",
                value = formatMinutesShort(alloc.techPracticeMinutes),
                accent = ext.tealAccent,
                modifier = Modifier.weight(1f)
            )
            AllocationMiniPill(
                title = "Non-Tech",
                value = formatMinutesShort(alloc.nonTechMinutes),
                accent = ext.warning,
                modifier = Modifier.weight(1f)
            )
            AllocationMiniPill(
                title = "Revision",
                value = formatMinutesShort(alloc.revisionAndMistakeMinutes),
                accent = ext.success,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = alloc.recommendedBreaksNote,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Analytics →",
                style = MaterialTheme.typography.labelMedium,
                color = ext.tealAccent,
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .clickable(onClick = onOpenPerformanceTab)
                    .padding(horizontal = 4.dp, vertical = 2.dp)
            )
        }
    }
}

@Composable
private fun AllocationMiniPill(
    title: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = accent.copy(alpha = 0.10f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.28f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 7.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = accent,
                maxLines = 1
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun PersonalAiTeacherDashboardCard(
    overallMastery: com.example.data.mastery.OverallMasterySummary,
    weakConceptsCount: Int,
    onOpenAiTeacher: () -> Unit,
    onOpenAiTeacherAction: (String, Int) -> Unit
) {
    val ext = BhelTheme.extendedColors
    Surface(
        onClick = onOpenAiTeacher,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.2.dp, ext.tealAccent.copy(alpha = 0.55f)),
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("open_ai_teacher_dashboard_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            ext.tealSurface.copy(alpha = 0.65f),
                            MaterialTheme.colorScheme.surface
                        )
                    )
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(ext.tealAccent.copy(alpha = 0.18f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        tint = ext.tealAccent,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "MY PERSONAL AI TEACHER · MASTERY SYSTEM",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.7.sp
                        ),
                        color = ext.tealAccent
                    )
                    Text(
                        text = "Lesson → Concept Test → Mastery Test (≥80%)",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            MasteryFiveStatePillRow(
                notStartedCount = overallMastery.notStartedCount,
                learningCount = overallMastery.learningCount,
                practisingCount = overallMastery.practisingCount,
                revisionDueCount = overallMastery.revisionDueCount,
                masteredCount = overallMastery.masteredCount
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                MetricPillBadge(
                    label = "Avg Retention ${overallMastery.averageRetentionPercent}%",
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (weakConceptsCount > 0) {
                    MetricPillBadge(
                        label = "$weakConceptsCount Weak Concepts",
                        containerColor = ext.warning.copy(alpha = 0.16f),
                        contentColor = ext.warning
                    )
                }
            }

            val topAction = overallMastery.topRecommendedAction
            if (topAction != null) {
                val actionWithSubtopic = if (overallMastery.topRecommendedSubtopicTitle.isNotBlank()) {
                    topAction.copy(
                        headline = "${overallMastery.topRecommendedSubtopicTitle}: ${topAction.headline}"
                    )
                } else {
                    topAction
                }
                NextRecommendedActionStrip(
                    action = actionWithSubtopic,
                    compact = true,
                    onActionClick = {
                        onOpenAiTeacherAction(topAction.targetSubtopicId, topAction.targetStepNumber)
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BeginnerToBhelPathwayDashboardCard(
    pathway: com.example.data.pathway.ElectricalPathwaySnapshot,
    onOpenPathway: () -> Unit,
    onStartRecommendedLesson: (String, Int) -> Unit
) {
    val ext = BhelTheme.extendedColors
    val rec = pathway.recommendation
    BhelCard(
        onClick = onOpenPathway,
        borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
        modifier = Modifier.testTag("dashboard_open_pathway_card")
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
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Timeline,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Column {
                    Text(
                        text = "BEGINNER-TO-BHEL PATHWAY",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.7.sp
                        ),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "11 Electrical Topics · ${pathway.masteredLessons}/${pathway.totalLessons} Mastered",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            Text(
                text = "Open →",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = ext.tealAccent
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            pathway.stageSummaries.forEach { stage ->
                MetricPillBadge(
                    label = "${stage.stage.shortLabel}: ${stage.masteredLessons}/${stage.totalLessons}",
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (rec?.lesson != null) {
            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                onClick = { onStartRecommendedLesson(rec.lesson.subtopic.id, rec.targetAiStep) },
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("dashboard_pathway_next_lesson_btn")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "NEXT RECOMMENDED · ${rec.reason.badge.uppercase()}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = rec.headline,
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = rec.ctaLabel,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

private fun formatMinutesShort(minutes: Int): String {
    return when {
        minutes < 60 -> "${minutes}m"
        minutes % 60 == 0 -> "${minutes / 60}h"
        else -> String.format(Locale.US, "%.1fh", minutes / 60f)
    }
}
