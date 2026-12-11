package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.BookmarkAdded
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.CalendarMonth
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.analytics.EnrichedMistakeEntry
import com.example.data.analytics.PerformanceAnalyticsSnapshot
import com.example.data.analytics.RevisionRecommendation
import com.example.data.analytics.SubjectPerformanceMetric
import com.example.data.analytics.TopicPerformanceMetric
import com.example.data.analytics.WeakAreaInsight
import com.example.data.analytics.WeeklyPerformanceReport
import com.example.data.model.BhelSubjects
import com.example.data.model.PracticeQuestion
import com.example.ui.ActiveMistakeRetestSession
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatMiniCard
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily
import java.util.Locale
import kotlin.math.roundToInt

private enum class AnalyticsSectionTab(val label: String) {
    OVERVIEW("Overview"),
    WEAK_AREAS("Weak Areas"),
    MISTAKES("Mistakes"),
    WEEKLY("Weekly Report")
}

private enum class MistakeFilter(val label: String) {
    ALL("All"),
    ACTIVE("Active"),
    REPEATED("Repeated 2+×"),
    RESOLVED("Mastered")
}

@Composable
fun AnalyticsScreen(
    uiState: BhelUiState,
    activeRetest: ActiveMistakeRetestSession?,
    onStartMistakeRetest: (onlyRepeated: Boolean, singleQuestionId: String?) -> Unit,
    onSubmitMistakeRetestAnswer: (PracticeQuestion, Int, Int) -> Unit,
    onAdvanceMistakeRetest: () -> Unit,
    onPreviousMistakeRetest: () -> Unit,
    onCloseMistakeRetest: () -> Unit,
    onSaveMistakeNote: (String, String) -> Unit,
    onLogManualStudyMinutes: (Int, String) -> Unit,
    onScheduleRecommendedRevision: (String) -> Unit,
    onOpenTopicInLearn: (String) -> Unit,
    onOpenPracticeSubject: (String) -> Unit,
    onOpenMockTestTab: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (activeRetest != null) {
        MistakeRetestView(
            session = activeRetest,
            onSubmitAnswer = onSubmitMistakeRetestAnswer,
            onNext = onAdvanceMistakeRetest,
            onPrevious = onPreviousMistakeRetest,
            onClose = onCloseMistakeRetest,
            modifier = modifier
        )
        return
    }

    val analytics = uiState.analytics
    val ext = BhelTheme.extendedColors
    var activeTab by remember { mutableStateOf(AnalyticsSectionTab.OVERVIEW) }
    var mistakeFilter by remember { mutableStateOf(MistakeFilter.ACTIVE) }
    var showLogStudyDialog by remember { mutableStateOf(false) }
    var editingNoteEntry by remember { mutableStateOf<EnrichedMistakeEntry?>(null) }
    var selectedWeekIndex by remember { mutableIntStateOf(0) } // 0 = This Week, 1 = Previous Week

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
            item(key = "analytics_tabs") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(AnalyticsSectionTab.entries) { tab ->
                        val badge = when (tab) {
                            AnalyticsSectionTab.WEAK_AREAS -> if (analytics.weakAreas.isNotEmpty()) " (${analytics.weakAreas.size})" else ""
                            AnalyticsSectionTab.MISTAKES -> if (analytics.activeMistakeCount > 0) " (${analytics.activeMistakeCount})" else ""
                            else -> ""
                        }
                        FilterChip(
                            selected = activeTab == tab,
                            onClick = { activeTab = tab },
                            label = { Text("${tab.label}$badge") },
                            modifier = Modifier.testTag("analytics_tab_${tab.name.lowercase()}")
                        )
                    }
                }
            }

            when (activeTab) {
                AnalyticsSectionTab.OVERVIEW -> {
                    item(key = "kpi_row_1") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StatMiniCard(
                                icon = Icons.Filled.Schedule,
                                iconTint = ext.tealAccent,
                                iconBg = ext.tealSurface,
                                label = "Today Study",
                                value = String.format(Locale.US, "%.1fh", analytics.todayStudyHours),
                                supporting = "${analytics.todayStudyMinutes}m logged today",
                                modifier = Modifier.weight(1f)
                            )
                            StatMiniCard(
                                icon = Icons.Outlined.AutoStories,
                                iconTint = MaterialTheme.colorScheme.primary,
                                iconBg = MaterialTheme.colorScheme.primaryContainer,
                                label = "Syllabus Done",
                                value = "${analytics.overallSyllabusPercent}%",
                                supporting = "${analytics.completedSubtopics}/${analytics.totalSubtopics} subtopics",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    item(key = "kpi_row_2") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StatMiniCard(
                                icon = Icons.Filled.CheckCircle,
                                iconTint = ext.success,
                                iconBg = ext.successSurface,
                                label = "Revision Done",
                                value = "${analytics.revisionCompletionPercent}%",
                                supporting = "${analytics.completedRevisionTasks}/${analytics.totalRevisionTasks} tasks",
                                modifier = Modifier.weight(1f)
                            )
                            StatMiniCard(
                                icon = Icons.Filled.Speed,
                                iconTint = ext.warning,
                                iconBg = ext.warningSurface,
                                label = "Avg Response",
                                value = analytics.overallAvgResponseSeconds?.let {
                                    String.format(Locale.US, "%.1fs", it)
                                } ?: "—",
                                supporting = if (analytics.totalQuestionsAttempted > 0) {
                                    "${analytics.overallAccuracyPercent ?: 0}% acc · ${analytics.totalQuestionsAttempted} Qs"
                                } else "No timed Qs yet",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    item(key = "daily_hours_chart") {
                        DailyStudyHoursChartCard(
                            bars = analytics.dailyHoursChart,
                            dailyTargetMinutes = analytics.dailyTargetMinutes,
                            onRequestLogStudy = { showLogStudyDialog = true }
                        )
                    }

                    item(key = "mock_trend_chart") {
                        MockScoreTrendChartCard(
                            points = analytics.mockScoreTrend,
                            onOpenMockTab = onOpenMockTestTab
                        )
                    }

                    item(key = "subject_marks_header") {
                        SectionHeader(
                            title = "Subject-Wise Marks & Accuracy",
                            subtitle = "Real +1 / -0.25 performance across Practice & Mock attempts"
                        )
                    }

                    item(key = "subject_marks_card") {
                        SubjectMarksCard(metrics = analytics.subjectMetrics)
                    }

                    item(key = "topic_accuracy_header") {
                        SectionHeader(
                            title = "Topic-Wise Accuracy",
                            subtitle = if (analytics.attemptedTopicMetrics.isEmpty()) {
                                "Attempt practice MCQs or mock tests to populate real topic accuracy"
                            } else {
                                "${analytics.attemptedTopicMetrics.size} of ${analytics.topicMetrics.size} topics tested"
                            }
                        )
                    }

                    if (analytics.attemptedTopicMetrics.isEmpty()) {
                        item(key = "topic_acc_empty") {
                            BhelCard {
                                Text(
                                    text = "No topic test data yet. Start practicing MCQs or take a topic-wise test to track real accuracy and response speed per topic.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    } else {
                        items(analytics.attemptedTopicMetrics, key = { "top_acc_${it.topicId}" }) { tm ->
                            TopicAccuracyRowCard(
                                metric = tm,
                                onLearn = { onOpenTopicInLearn(tm.topicId) }
                            )
                        }
                    }
                }

                AnalyticsSectionTab.WEAK_AREAS -> {
                    item(key = "weak_banner") {
                        BhelCard(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                        ) {
                            Text(
                                text = "Weak Areas & Revision Advisor",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Automatically detects low-accuracy topics (<65%), active mistakes, repeated mistakes, and slow response areas from your real test history.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                MetricPillBadge(
                                    label = "${analytics.weakAreas.size} Weak Areas",
                                    containerColor = if (analytics.weakAreas.isEmpty()) ext.tealAccent else ext.danger,
                                    contentColor = Color.White
                                )
                                MetricPillBadge(
                                    label = "${analytics.activeRepeatedMistakeCount} Repeated Mistakes",
                                    containerColor = ext.warningSurface,
                                    contentColor = ext.warning
                                )
                            }
                        }
                    }

                    item(key = "rec_header") {
                        SectionHeader(
                            title = "Recommended Next Topics to Revise",
                            subtitle = "Prioritized automatically from your real test & practice performance"
                        )
                    }

                    if (analytics.revisionRecommendations.isEmpty()) {
                        item(key = "rec_empty") {
                            BhelCard {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.AutoFixHigh,
                                        contentDescription = null,
                                        tint = ext.tealAccent,
                                        modifier = Modifier.size(28.dp)
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (analytics.totalQuestionsAttempted == 0) {
                                                "No Test Data Yet"
                                            } else {
                                                "Strong Accuracy Across Tested Topics!"
                                            },
                                            style = MaterialTheme.typography.titleSmall
                                        )
                                        Text(
                                            text = if (analytics.totalQuestionsAttempted == 0) {
                                                "Take a topic quiz or mock exam so the advisor can recommend which topics to revise first."
                                            } else {
                                                "No weak areas or unresolved mistakes detected right now. Try a full 150-question mock to test remaining topics."
                                            },
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    } else {
                        items(analytics.revisionRecommendations, key = { "rec_${it.topicId}" }) { rec ->
                            RevisionRecommendationCard(
                                rec = rec,
                                onLearn = { onOpenTopicInLearn(rec.topicId) },
                                onSchedule = { onScheduleRecommendedRevision(rec.topicId) }
                            )
                        }
                    }

                    item(key = "weak_list_header") {
                        SectionHeader(
                            title = "Weak Areas Breakdown",
                            subtitle = "Ranked by severity (repeated mistakes, active errors, low accuracy)"
                        )
                    }

                    if (analytics.weakAreas.isEmpty()) {
                        item(key = "weak_empty") {
                            BhelCard {
                                Text(
                                    text = "No weak areas recorded yet. Any topic with accuracy below 65% or unresolved mistakes will appear here automatically.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    } else {
                        items(analytics.weakAreas, key = { "weak_${it.topicId}" }) { weak ->
                            WeakAreaCard(
                                insight = weak,
                                onLearn = { onOpenTopicInLearn(weak.topicId) },
                                onPractice = { onOpenPracticeSubject(weak.subject) },
                                onAddToPlanner = { onScheduleRecommendedRevision(weak.topicId) }
                            )
                        }
                    }
                }

                AnalyticsSectionTab.MISTAKES -> {
                    item(key = "mistake_summary") {
                        BhelCard {
                            Text(
                                text = "Mistake Notebook",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Every incorrect MCQ from Practice and Mock Tests is logged automatically. Retest mistakes until mastered.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            @OptIn(ExperimentalLayoutApi::class)
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                MetricPillBadge(
                                    label = "Active: ${analytics.activeMistakeCount}",
                                    containerColor = ext.dangerSurface,
                                    contentColor = ext.danger
                                )
                                MetricPillBadge(
                                    label = "Repeated: ${analytics.repeatedMistakeCount}",
                                    containerColor = ext.warningSurface,
                                    contentColor = ext.warning,
                                    icon = Icons.Filled.Repeat
                                )
                                MetricPillBadge(
                                    label = "Mastered: ${analytics.resolvedMistakeCount}",
                                    containerColor = ext.successSurface,
                                    contentColor = ext.success,
                                    icon = Icons.Filled.CheckCircle
                                )
                            }
                            if (analytics.mistakeEntries.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(14.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = { onStartMistakeRetest(false, null) },
                                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .testTag("retest_all_mistakes_button")
                                    ) {
                                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Retest Mistakes", style = MaterialTheme.typography.labelLarge)
                                    }
                                    if (analytics.activeRepeatedMistakeCount > 0) {
                                        OutlinedButton(
                                            onClick = { onStartMistakeRetest(true, null) },
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(48.dp)
                                                .testTag("retest_repeated_mistakes_button")
                                        ) {
                                            Icon(Icons.Filled.Repeat, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Repeated Only")
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item(key = "mistake_filters") {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(MistakeFilter.entries) { filter ->
                                val count = when (filter) {
                                    MistakeFilter.ALL -> analytics.mistakeEntries.size
                                    MistakeFilter.ACTIVE -> analytics.activeMistakeCount
                                    MistakeFilter.REPEATED -> analytics.repeatedMistakeCount
                                    MistakeFilter.RESOLVED -> analytics.resolvedMistakeCount
                                }
                                FilterChip(
                                    selected = mistakeFilter == filter,
                                    onClick = { mistakeFilter = filter },
                                    label = { Text("${filter.label} ($count)") },
                                    modifier = Modifier.testTag("mistake_filter_${filter.name.lowercase()}")
                                )
                            }
                        }
                    }

                    val filteredMistakes = when (mistakeFilter) {
                        MistakeFilter.ALL -> analytics.mistakeEntries
                        MistakeFilter.ACTIVE -> analytics.mistakeEntries.filter { !it.note.isResolved }
                        MistakeFilter.REPEATED -> analytics.mistakeEntries.filter { it.isRepeated }
                        MistakeFilter.RESOLVED -> analytics.mistakeEntries.filter { it.note.isResolved }
                    }

                    if (filteredMistakes.isEmpty()) {
                        item(key = "mistakes_empty") {
                            BhelCard {
                                Text(
                                    text = if (analytics.mistakeEntries.isEmpty()) {
                                        "Your Mistake Notebook is empty. Any wrong answers from Practice MCQs or Mock Tests will be saved here for review and retesting."
                                    } else {
                                        "No mistakes match the '${mistakeFilter.label}' filter."
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    } else {
                        items(filteredMistakes, key = { "mistake_${it.question.id}" }) { entry ->
                            MistakeNotebookCard(
                                entry = entry,
                                onEditNote = { editingNoteEntry = entry },
                                onRetestSingle = { onStartMistakeRetest(false, entry.question.id) }
                            )
                        }
                    }
                }

                AnalyticsSectionTab.WEEKLY -> {
                    item(key = "week_selector") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = selectedWeekIndex == 0,
                                onClick = { selectedWeekIndex = 0 },
                                label = { Text("This Week (7 Days)") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("weekly_tab_current")
                            )
                            FilterChip(
                                selected = selectedWeekIndex == 1,
                                onClick = { selectedWeekIndex = 1 },
                                label = { Text("Previous Week") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("weekly_tab_previous")
                            )
                        }
                    }

                    val report = if (selectedWeekIndex == 0) analytics.currentWeekReport else analytics.previousWeekReport
                    if (report != null) {
                        item(key = "weekly_report_card") {
                            WeeklyReportDetailCard(
                                report = report,
                                dailyTargetMinutes = analytics.dailyTargetMinutes
                            )
                        }
                        item(key = "weekly_hours_chart") {
                            DailyStudyHoursChartCard(
                                bars = report.dailyBars,
                                dailyTargetMinutes = analytics.dailyTargetMinutes,
                                title = "Study Hours (${report.dateRangeLabel})"
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }

    if (showLogStudyDialog) {
        LogStudySessionDialog(
            onDismiss = { showLogStudyDialog = false },
            onConfirm = { mins, subj ->
                onLogManualStudyMinutes(mins, subj)
                showLogStudyDialog = false
            }
        )
    }

    editingNoteEntry?.let { entry ->
        var noteDraft by remember(entry.question.id) { mutableStateOf(entry.note.personalNote) }
        AlertDialog(
            onDismissRequest = { editingNoteEntry = null },
            title = { Text("Mistake Takeaway Note") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Write why this went wrong or the exact formula/rule to remember:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = noteDraft,
                        onValueChange = { noteDraft = it },
                        label = { Text("Your takeaway note") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    onSaveMistakeNote(entry.question.id, noteDraft)
                    editingNoteEntry = null
                }) { Text("Save Note") }
            },
            dismissButton = {
                TextButton(onClick = { editingNoteEntry = null }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun SubjectMarksCard(metrics: List<SubjectPerformanceMetric>) {
    val ext = BhelTheme.extendedColors
    BhelCard {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            metrics.forEach { m ->
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = shortSubjectLabel(m.subject) + " (${m.officialQuestionQuota}Q exam weight)",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (m.hasData) {
                                String.format(Locale.US, "%.2f marks · %d%%", m.netMarks, m.accuracyPercent ?: 0)
                            } else "No attempts yet",
                            fontFamily = MonoFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = when {
                                !m.hasData -> MaterialTheme.colorScheme.onSurfaceVariant
                                m.netMarks < 0f -> ext.danger
                                else -> ext.tealAccent
                            }
                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))
                    LinearMeterBar(
                        progress = if (m.hasData) (m.accuracyPercent ?: 0) / 100f else 0f,
                        activeColor = when {
                            !m.hasData -> MaterialTheme.colorScheme.surfaceVariant
                            (m.accuracyPercent ?: 0) >= 70 -> ext.success
                            (m.accuracyPercent ?: 0) >= 50 -> ext.warning
                            else -> ext.danger
                        }
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (m.hasData) {
                            val respStr = m.avgResponseSeconds?.let { String.format(Locale.US, " · %.1fs/Q", it) } ?: ""
                            String.format(
                                Locale.US,
                                "%d✓  %d✗ (-%.2f neg) · %d active mistakes%s",
                                m.correctCount,
                                m.incorrectCount,
                                m.negativeMarksDeducted,
                                m.activeMistakeCount,
                                respStr
                            )
                        } else {
                            "Attempt practice or mock questions in this subject to see real marks."
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun TopicAccuracyRowCard(
    metric: TopicPerformanceMetric,
    onLearn: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val acc = metric.accuracyPercent ?: 0
    val barColor = when {
        acc >= 75 -> ext.success
        acc >= 55 -> ext.warning
        else -> ext.danger
    }
    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = metric.topicTitle,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = buildString {
                        append("${shortSubjectLabel(metric.subject)} · ${metric.correctCount}/${metric.attemptedCount} correct")
                        metric.avgResponseSeconds?.let { append(String.format(Locale.US, " · %.1fs/Q", it)) }
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            MetricPillBadge(
                label = "$acc%",
                containerColor = barColor.copy(alpha = 0.16f),
                contentColor = barColor
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        LinearMeterBar(progress = acc / 100f, activeColor = barColor)
        if (metric.activeMistakeCount > 0 || metric.repeatedMistakeCount > 0) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${metric.activeMistakeCount} active mistake(s) · ${metric.repeatedMistakeCount} repeated",
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.danger
                )
                TextButton(onClick = onLearn) {
                    Text("Revise Lesson")
                }
            }
        }
    }
}

@Composable
private fun RevisionRecommendationCard(
    rec: RevisionRecommendation,
    onLearn: () -> Unit,
    onSchedule: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val isUrgent = rec.priorityLabel == "Urgent Revision"
    BhelCard(
        borderColor = if (isUrgent) ext.danger.copy(alpha = 0.5f) else ext.cardBorder
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MetricPillBadge(
                label = rec.priorityLabel,
                containerColor = if (isUrgent) ext.dangerSurface else ext.warningSurface,
                contentColor = if (isUrgent) ext.danger else ext.warning,
                icon = Icons.Filled.TrendingUp
            )
            MetricPillBadge(
                label = "${rec.suggestedMinutes} min rev.",
                containerColor = ext.tealSurface,
                contentColor = ext.onTealSurface,
                icon = Icons.Filled.Schedule
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = rec.topicTitle,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = rec.reason,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onLearn,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Icon(Icons.Outlined.AutoStories, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Revise Now", maxLines = 1)
            }
            OutlinedButton(
                onClick = onSchedule,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Icon(Icons.Outlined.CalendarMonth, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Add to Plan", maxLines = 1)
            }
        }
    }
}

@Composable
private fun WeakAreaCard(
    insight: WeakAreaInsight,
    onLearn: () -> Unit,
    onPractice: () -> Unit,
    onAddToPlanner: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.weight(1f)
            ) {
                Icon(Icons.Filled.WarningAmber, contentDescription = null, tint = ext.danger, modifier = Modifier.size(18.dp))
                Text(
                    text = insight.topicTitle,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            MetricPillBadge(
                label = insight.accuracyPercent?.let { "$it% acc" } ?: "Mistakes",
                containerColor = ext.dangerSurface,
                contentColor = ext.danger
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = insight.reasonSummary,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            OutlinedButton(
                onClick = onLearn,
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Text("Learn", style = MaterialTheme.typography.labelMedium, maxLines = 1)
            }
            OutlinedButton(
                onClick = onPractice,
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Icon(Icons.Outlined.Quiz, contentDescription = null, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Drill", style = MaterialTheme.typography.labelMedium, maxLines = 1)
            }
            Button(
                onClick = onAddToPlanner,
                colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Text("Plan Rev.", style = MaterialTheme.typography.labelMedium, maxLines = 1)
            }
        }
    }
}

@Composable
private fun MistakeNotebookCard(
    entry: EnrichedMistakeEntry,
    onEditNote: () -> Unit,
    onRetestSingle: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val q = entry.question
    val wrongOptionText = q.options.getOrNull(entry.note.lastWrongOptionIndex) ?: "—"
    val correctOptionText = q.options.getOrNull(q.correctIndex) ?: "—"

    BhelCard(
        borderColor = when {
            entry.note.isResolved -> ext.success.copy(alpha = 0.45f)
            entry.isRepeated -> ext.danger.copy(alpha = 0.6f)
            else -> ext.cardBorder
        }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${entry.topicTitle} · ${shortSubjectLabel(q.subject)}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                if (entry.isRepeated) {
                    MetricPillBadge(
                        label = "Repeated ${entry.note.wrongCount}×",
                        containerColor = ext.danger,
                        contentColor = Color.White,
                        icon = Icons.Filled.Repeat
                    )
                } else {
                    MetricPillBadge(
                        label = "Wrong ${entry.note.wrongCount}×",
                        containerColor = ext.dangerSurface,
                        contentColor = ext.danger
                    )
                }
                if (entry.note.isResolved) {
                    MetricPillBadge(
                        label = "Mastered",
                        containerColor = ext.successSurface,
                        contentColor = ext.success,
                        icon = Icons.Filled.BookmarkAdded
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = q.question,
            style = MaterialTheme.typography.titleSmall.copy(lineHeight = 22.sp),
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(8.dp))
        val wrongLetter = ('A' + entry.note.lastWrongOptionIndex.coerceIn(0, 3))
        val correctLetter = ('A' + q.correctIndex.coerceIn(0, 3))
        Text(
            text = "Last Wrong Answer: $wrongLetter. $wrongOptionText",
            style = MaterialTheme.typography.bodySmall,
            color = ext.danger
        )
        Text(
            text = "Correct Answer: $correctLetter. $correctOptionText",
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
            color = ext.success
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = q.explanation,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        if (entry.note.personalNote.isNotBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = ext.formulaSurface,
                border = BorderStroke(1.dp, ext.cardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = "Your Mistake Note",
                        style = MaterialTheme.typography.labelSmall,
                        color = ext.tealAccent
                    )
                    Text(
                        text = entry.note.personalNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = onEditNote,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Icon(Icons.Filled.EditNote, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(if (entry.note.personalNote.isBlank()) "Add Note" else "Edit Note", maxLines = 1)
            }
            Button(
                onClick = onRetestSingle,
                colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("retest_single_${q.id}")
            ) {
                Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Retest Now", maxLines = 1)
            }
        }
    }
}

@Composable
private fun WeeklyReportDetailCard(
    report: WeeklyPerformanceReport,
    dailyTargetMinutes: Int
) {
    val ext = BhelTheme.extendedColors
    val weeklyTargetHrs = (dailyTargetMinutes * 7) / 60f

    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = report.weekLabel,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = report.dateRangeLabel,
                    style = MaterialTheme.typography.bodySmall,
                    color = ext.tealAccent
                )
            }
            MetricPillBadge(
                label = "${report.targetAchievementPercent}% of Target",
                containerColor = if (report.targetAchievementPercent >= 70) ext.successSurface else ext.tealSurface,
                contentColor = if (report.targetAchievementPercent >= 70) ext.success else ext.onTealSurface
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        LinearMeterBar(
            progress = report.targetAchievementPercent / 100f,
            activeColor = ext.tealAccent
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = String.format(
                Locale.US,
                "Logged %.1f hrs out of %.0f hr weekly target",
                report.studyHoursLogged,
                weeklyTargetHrs
            ),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            WeeklyStatTile(
                label = "MCQs Practiced",
                value = "${report.questionsAttempted}",
                sub = report.accuracyPercent?.let { "$it% acc" } ?: "—",
                modifier = Modifier.weight(1f)
            )
            WeeklyStatTile(
                label = "Mocks Taken",
                value = "${report.mocksCompleted}",
                sub = report.avgMockScorePercent?.let { "Avg $it%" } ?: "None",
                modifier = Modifier.weight(1f)
            )
            WeeklyStatTile(
                label = "Avg Speed",
                value = report.avgResponseSeconds?.let { String.format(Locale.US, "%.1fs", it) } ?: "—",
                sub = "per question",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            WeeklyStatTile(
                label = "Subtopics Done",
                value = "${report.subtopicsCompleted}",
                sub = "Rev: ${report.revisionsCompleted}",
                modifier = Modifier.weight(1f)
            )
            WeeklyStatTile(
                label = "Mistakes",
                value = "${report.newMistakesLogged}",
                sub = "${report.mistakesMastered} mastered",
                modifier = Modifier.weight(1f)
            )
            WeeklyStatTile(
                label = "Neg. Marks",
                value = String.format(Locale.US, "-%.2f", report.negativeMarksLost),
                sub = "in mocks",
                modifier = Modifier.weight(1f)
            )
        }

        if (report.strongestTopic != null || report.focusTopicForNextWeek != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = ext.formulaSurface,
                border = BorderStroke(1.dp, ext.cardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    report.strongestTopic?.let { best ->
                        Text(
                            text = "Strongest Topic: ${best.topicTitle} (${best.accuracyPercent}% over ${best.attemptedCount} Qs)",
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.success
                        )
                    }
                    report.focusTopicForNextWeek?.let { focus ->
                        Text(
                            text = "Next Week Focus: ${focus.topicTitle} (${focus.accuracyPercent}% accuracy)",
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.warning
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WeeklyStatTile(
    label: String,
    value: String,
    sub: String,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        border = BorderStroke(1.dp, ext.cardBorder)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = sub,
                style = MaterialTheme.typography.labelSmall,
                color = ext.tealAccent
            )
        }
    }
}

@Composable
private fun LogStudySessionDialog(
    onDismiss: () -> Unit,
    onConfirm: (Int, String) -> Unit
) {
    var selectedMinutes by remember { mutableIntStateOf(60) }
    var selectedSubject by remember { mutableStateOf(BhelSubjects.ELECTRICAL_ENGINEERING) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Log Real Study Session") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Record offline textbook, notes, or revision study time completed today:",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(30, 60, 90, 120).forEach { mins ->
                        FilterChip(
                            selected = selectedMinutes == mins,
                            onClick = { selectedMinutes = mins },
                            label = { Text("${mins}m") },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(BhelSubjects.orderedMainSubjects) { subj ->
                        FilterChip(
                            selected = selectedSubject == subj,
                            onClick = { selectedSubject = subj },
                            label = { Text(shortSubjectLabel(subj)) }
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(selectedMinutes, selectedSubject) },
                modifier = Modifier.testTag("confirm_log_study_button")
            ) {
                Text("Save ${selectedMinutes}m")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
