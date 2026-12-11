package com.example.ui.screens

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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BhelSubjects
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.pathway.DailyPathwayWorkloadPlan
import com.example.data.pathway.DailyWorkloadItem
import com.example.data.pathway.DailyWorkloadKind
import com.example.data.pathway.ElectricalPathwaySnapshot
import com.example.data.pathway.PathwayRecommendation
import com.example.data.pathway.PathwayRecommendationReason
import com.example.data.pathway.PathwayStage
import com.example.data.pathway.StageProgressSummary
import com.example.ui.components.BhelCard
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MasteryStateBadge
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily
import java.util.Locale

@Composable
fun LearningPathwayScreen(
    pathway: ElectricalPathwaySnapshot,
    onOpenSubtopicLesson: (String) -> Unit,
    onToggleSubtopicCompleted: (SyllabusSubtopicEntity) -> Unit,
    onOpenAiTeacherAction: (String, Int) -> Unit,
    onOpenFormulaBook: () -> Unit,
    onPracticeElectrical: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedStageFilter by remember { mutableStateOf<PathwayStage?>(null) }
    val recommendedTopicId = pathway.recommendation?.lesson?.spec?.topicId
        ?: pathway.topics.firstOrNull()?.topic?.id

    val expandedTopics = remember(recommendedTopicId) {
        mutableStateMapOf<String, Boolean>().apply {
            if (recommendedTopicId != null) {
                put(recommendedTopicId, true)
            }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 680.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Pathway Hero Overview & 3-Stage Progress
        item(key = "pathway_hero") {
            PathwayHeroOverviewCard(pathway = pathway)
        }

        // 2. Adaptive Next-Lesson Recommendation based on actual student understanding
        pathway.recommendation?.let { rec ->
            item(key = "pathway_recommendation") {
                PathwayRecommendationCard(
                    recommendation = rec,
                    onStartWithAiTeacher = {
                        rec.lesson?.let { onOpenAiTeacherAction(it.subtopic.id, rec.targetAiStep) }
                    },
                    onOpenLesson = {
                        rec.lesson?.let { onOpenSubtopicLesson(it.subtopic.id) }
                    }
                )
            }
        }

        // 3. Manageable Daily Workload Card (scaled to student's daily hours)
        pathway.dailyWorkload?.let { workload ->
            item(key = "pathway_daily_workload") {
                ManageableDailyWorkloadCard(
                    workload = workload,
                    onLaunchItem = { item ->
                        when (item.kind) {
                            DailyWorkloadKind.FORMULA_REVISION -> {
                                if (item.subtopicId != null) {
                                    onOpenAiTeacherAction(item.subtopicId, 5)
                                } else {
                                    onOpenFormulaBook()
                                }
                            }
                            DailyWorkloadKind.NUMERICAL_PRACTICE -> {
                                if (item.subtopicId != null) {
                                    onOpenAiTeacherAction(item.subtopicId, 6)
                                } else {
                                    onPracticeElectrical()
                                }
                            }
                            DailyWorkloadKind.WEAK_RECOVERY,
                            DailyWorkloadKind.NEW_LESSON -> {
                                item.subtopicId?.let { subId ->
                                    onOpenAiTeacherAction(subId, item.targetAiStep)
                                }
                            }
                        }
                    },
                    onOpenFormulaBook = onOpenFormulaBook,
                    onPracticeElectrical = onPracticeElectrical
                )
            }
        }

        // 4. All 11 Electrical Topics Roadmap Header + Stage Filter Chips
        item(key = "pathway_roadmap_header") {
            SectionHeader(
                title = "11-Topic Prerequisite Roadmap",
                subtitle = "Every official Electrical subtopic arranged Beginner → Intermediate → BHEL Exam-Level"
            )
        }

        item(key = "pathway_stage_filters") {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedStageFilter == null,
                        onClick = { selectedStageFilter = null },
                        label = { Text("All Stages (${pathway.totalLessons})") },
                        modifier = Modifier.testTag("pathway_stage_all")
                    )
                }
                items(PathwayStage.entries) { stage ->
                    val summary = pathway.stageSummaries.firstOrNull { it.stage == stage }
                    FilterChip(
                        selected = selectedStageFilter == stage,
                        onClick = { selectedStageFilter = stage },
                        label = { Text("${stage.shortLabel} (${summary?.totalLessons ?: 0})") },
                        modifier = Modifier.testTag("pathway_stage_${stage.name.lowercase()}")
                    )
                }
            }
        }

        // 5. All 11 Electrical Topics in Prerequisite Order (never skipping any topic!)
        items(pathway.topics, key = { "pathway_topic_${it.topic.id}" }) { topicNode ->
            val isExpanded = expandedTopics[topicNode.topic.id] == true
            PathwayTopicCard(
                topicNode = topicNode,
                stageFilter = selectedStageFilter,
                isExpanded = isExpanded,
                onToggleExpanded = {
                    expandedTopics[topicNode.topic.id] = !isExpanded
                },
                onOpenSubtopicLesson = onOpenSubtopicLesson,
                onToggleSubtopicCompleted = onToggleSubtopicCompleted,
                onOpenAiTeacherAction = onOpenAiTeacherAction,
                onOpenFormulaBook = onOpenFormulaBook,
                onPracticeElectrical = onPracticeElectrical
            )
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun PathwayHeroOverviewCard(pathway: ElectricalPathwaySnapshot) {
    val ext = BhelTheme.extendedColors
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = ext.heroStart,
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pathway_hero_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(ext.heroStart, ext.heroEnd)
                    )
                )
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                MetricPillBadge(
                    label = "BEGINNER → BHEL ST 2027",
                    containerColor = ext.tealAccent.copy(alpha = 0.24f),
                    contentColor = Color.White,
                    icon = Icons.Filled.Timeline
                )
                Text(
                    text = "${pathway.topics.size} Topics · ${pathway.totalLessons} Lessons",
                    fontFamily = MonoFontFamily,
                    fontSize = 11.sp,
                    color = ext.onHeroMuted
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Electrical Mastery Pathway",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = ext.onHero
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${pathway.masteredLessons} mastered · ${pathway.completedLessons} lessons done · ${pathway.revisionDueLessons} rev. due",
                        style = MaterialTheme.typography.bodySmall,
                        color = ext.onHeroMuted
                    )
                }
                Text(
                    text = "${pathway.overallMasteryPercent}%",
                    fontFamily = MonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp,
                    color = ext.tealAccent
                )
            }

            LinearMeterBar(
                progress = pathway.overallMasteryPercent / 100f,
                height = 8.dp,
                activeColor = ext.tealAccent,
                trackColor = Color.White.copy(alpha = 0.16f)
            )

            // 3 Stage Progress Mini-Meters
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                pathway.stageSummaries.forEach { stageSummary ->
                    StageHeroTile(
                        summary = stageSummary,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun StageHeroTile(
    summary: StageProgressSummary,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val accent = when (summary.stage) {
        PathwayStage.BEGINNER -> ext.tealAccent
        PathwayStage.INTERMEDIATE -> Color(0xFF60A5FA)
        PathwayStage.EXAM_LEVEL -> Color(0xFFFBBF24)
    }
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color.White.copy(alpha = 0.09f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.15f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = summary.stage.shortLabel.uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp
                ),
                color = accent,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "${summary.masteredLessons}/${summary.totalLessons}",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = Color.White
            )
            LinearMeterBar(
                progress = summary.masteryPercent / 100f,
                height = 4.dp,
                activeColor = accent,
                trackColor = Color.White.copy(alpha = 0.16f)
            )
            Text(
                text = "${summary.completedLessons} done",
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                color = ext.onHeroMuted
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PathwayRecommendationCard(
    recommendation: PathwayRecommendation,
    onStartWithAiTeacher: () -> Unit,
    onOpenLesson: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val isUrgent = recommendation.reason == PathwayRecommendationReason.RECOVER_WEAK_CONCEPT ||
        recommendation.reason == PathwayRecommendationReason.FIX_PREREQUISITE ||
        recommendation.reason == PathwayRecommendationReason.REFRESH_RETENTION

    val accent = if (isUrgent) ext.warning else ext.tealAccent
    val containerBg = if (isUrgent) ext.warningSurface.copy(alpha = 0.45f) else ext.tealSurface.copy(alpha = 0.45f)

    BhelCard(
        containerColor = containerBg,
        borderColor = accent.copy(alpha = 0.55f),
        modifier = Modifier.testTag("pathway_recommended_next_card")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MetricPillBadge(
                label = recommendation.reason.badge.uppercase(),
                containerColor = accent.copy(alpha = 0.18f),
                contentColor = accent,
                icon = if (isUrgent) Icons.Filled.WarningAmber else Icons.Filled.AutoAwesome
            )
            recommendation.lesson?.let { lesson ->
                MasteryStateBadge(state = lesson.masteryState)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = recommendation.headline,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = recommendation.rationale,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        recommendation.lesson?.let { lesson ->
            Spacer(modifier = Modifier.height(10.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                MetricPillBadge(
                    label = lesson.spec.stage.shortLabel,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
                MetricPillBadge(
                    label = "${lesson.spec.estimatedMinutes} min",
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    icon = Icons.Filled.Schedule
                )
            }

            if (lesson.spec.mustUnderstandFirst.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                    border = BorderStroke(1.dp, ext.cardBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "UNDERSTAND FIRST",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = accent
                        )
                        lesson.spec.mustUnderstandFirst.forEach { concept ->
                            Text(
                                text = "• $concept",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Formula: ${lesson.spec.formulaRevisionFocus}",
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.tealAccent
                        )
                        Text(
                            text = "Numerical: ${lesson.spec.numericalPracticeFocus}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onStartWithAiTeacher,
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1.3f)
                        .heightIn(min = 48.dp)
                        .testTag("pathway_rec_ai_teacher_button")
                ) {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = recommendation.ctaLabel,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                OutlinedButton(
                    onClick = onOpenLesson,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("pathway_rec_open_lesson_button")
                ) {
                    Icon(Icons.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Read Lesson", maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
        }
    }
}

@Composable
private fun ManageableDailyWorkloadCard(
    workload: DailyPathwayWorkloadPlan,
    onLaunchItem: (DailyWorkloadItem) -> Unit,
    onOpenFormulaBook: () -> Unit,
    onPracticeElectrical: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val plannedHrs = String.format(Locale.US, "%.1f", workload.totalPlannedMinutes / 60f)
    val dailyHrs = String.format(Locale.US, "%.0f", workload.studentDailyMinutes / 60f)

    BhelCard(modifier = Modifier.testTag("pathway_daily_workload_card")) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "MANAGEABLE DAILY WORKLOAD",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.7.sp
                    ),
                    color = ext.tealAccent
                )
                Text(
                    text = "Today's Balanced Electrical Plan ($plannedHrs h of $dailyHrs h/day)",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            if (workload.estimatedDaysToFinishElectrical > 0) {
                MetricPillBadge(
                    label = "~${workload.estimatedDaysToFinishElectrical}d left",
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "${workload.newLessonsCount} bite-sized lessons + ${workload.formulaRevisionMinutes}m formula revision + ${workload.numericalPracticeMinutes}m numericals · leaves room for Reasoning, English & GK.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(10.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            workload.items.forEach { item ->
                val (icon, tint, bg) = when (item.kind) {
                    DailyWorkloadKind.WEAK_RECOVERY -> Triple(Icons.Filled.WarningAmber, ext.warning, ext.warningSurface)
                    DailyWorkloadKind.NEW_LESSON -> Triple(Icons.Filled.Bolt, ext.tealAccent, ext.tealSurface)
                    DailyWorkloadKind.FORMULA_REVISION -> Triple(Icons.Filled.Functions, MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primaryContainer)
                    DailyWorkloadKind.NUMERICAL_PRACTICE -> Triple(Icons.Filled.Calculate, ext.success, ext.successSurface)
                }
                Surface(
                    onClick = { onLaunchItem(item) },
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                    border = BorderStroke(1.dp, ext.cardBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("workload_item_${item.id}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .background(bg, RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = item.kind.label,
                                tint = tint,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = item.kind.label.uppercase(),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp
                                    ),
                                    color = tint
                                )
                                Text(
                                    text = "${item.durationMinutes} min",
                                    fontFamily = MonoFontFamily,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = item.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Start ${item.title}",
                            tint = tint,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = onOpenFormulaBook,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("pathway_open_formula_book_button")
            ) {
                Icon(Icons.Filled.Functions, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Formula Book", maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            OutlinedButton(
                onClick = onPracticeElectrical,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("pathway_open_numerical_mcqs_button")
            ) {
                Icon(Icons.Filled.Calculate, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Electrical MCQs", maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}
