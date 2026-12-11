package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.mastery.MasteryState
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.pathway.PathwayLessonNode
import com.example.data.pathway.PathwayStage
import com.example.data.pathway.PathwayTopicNode
import com.example.ui.components.BhelCard
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MasteryStateBadge
import com.example.ui.components.MetricPillBadge
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun PathwayTopicCard(
    topicNode: PathwayTopicNode,
    stageFilter: PathwayStage?,
    isExpanded: Boolean,
    onToggleExpanded: () -> Unit,
    onOpenSubtopicLesson: (String) -> Unit,
    onToggleSubtopicCompleted: (SyllabusSubtopicEntity) -> Unit,
    onOpenAiTeacherAction: (String, Int) -> Unit,
    onOpenFormulaBook: () -> Unit,
    onPracticeElectrical: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val stepNumText = topicNode.spec.pathwayOrder.toString().padStart(2, '0')

    BhelCard(
        onClick = onToggleExpanded,
        borderColor = when {
            topicNode.masteryState == MasteryState.MASTERED -> ext.success.copy(alpha = 0.5f)
            topicNode.masteryState == MasteryState.REVISION_DUE -> ext.warning.copy(alpha = 0.55f)
            isExpanded -> ext.tealAccent.copy(alpha = 0.55f)
            else -> ext.cardBorder
        },
        modifier = Modifier.testTag("pathway_topic_card_${topicNode.topic.id}")
    ) {
        // Header Row: Prerequisite Order Badge + Title + Mastery State + Expand Chevron
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(
                        when (topicNode.masteryState) {
                            MasteryState.MASTERED -> ext.successSurface
                            MasteryState.REVISION_DUE -> ext.warningSurface
                            else -> ext.tealSurface
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stepNumText,
                    fontFamily = MonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = when (topicNode.masteryState) {
                        MasteryState.MASTERED -> ext.success
                        MasteryState.REVISION_DUE -> ext.warning
                        else -> ext.onTealSurface
                    }
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "STEP $stepNumText OF 11 · ${topicNode.topic.weightagePercent}% WEIGHT",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = ext.tealAccent
                    )
                    MasteryStateBadge(state = topicNode.masteryState)
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = topicNode.topic.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${topicNode.masteredLessons}/${topicNode.totalLessons} mastered · ${topicNode.completedLessons}/${topicNode.totalLessons} lessons done · B:${topicNode.beginnerLessons.size} I:${topicNode.intermediateLessons.size} E:${topicNode.examLevelLessons.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(6.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (topicNode.prerequisiteTopicTitles.isEmpty()) {
                        MetricPillBadge(
                            label = "Start Here · Zero Prerequisites",
                            containerColor = ext.successSurface,
                            contentColor = ext.success,
                            icon = Icons.Filled.CheckCircle
                        )
                    } else if (topicNode.prerequisitesSatisfied) {
                        MetricPillBadge(
                            label = "Prerequisites Ready",
                            containerColor = ext.successSurface,
                            contentColor = ext.success,
                            icon = Icons.Filled.LockOpen
                        )
                    } else {
                        MetricPillBadge(
                            label = "Study First: ${topicNode.unmetPrerequisiteTopicTitles.joinToString(", ")}",
                            containerColor = ext.warningSurface,
                            contentColor = ext.warning,
                            icon = Icons.Filled.WarningAmber
                        )
                    }
                }
            }

            Icon(
                imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                contentDescription = if (isExpanded) "Collapse topic lessons" else "Expand topic lessons",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            LinearMeterBar(
                progress = topicNode.masteryPercent / 100f,
                height = 6.dp,
                activeColor = if (topicNode.masteryState == MasteryState.MASTERED) ext.success else ext.tealAccent,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "${topicNode.masteryPercent}%",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        AnimatedVisibility(visible = isExpanded) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Spacer(modifier = Modifier.height(6.dp))
                HorizontalDivider(color = ext.cardBorder)

                // Must Understand First Box
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    border = BorderStroke(1.dp, ext.cardBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "CONCEPTS YOU MUST UNDERSTAND FIRST",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = ext.tealAccent
                        )
                        topicNode.spec.mustUnderstandFirstConcepts.forEach { concept ->
                            Text(
                                text = "• $concept",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // Formula Revision & Numerical Practice Strip for this Topic
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = ext.tealSurface.copy(alpha = 0.35f),
                    border = BorderStroke(1.dp, ext.tealAccent.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "FORMULA REVISION: ${topicNode.spec.formulaRevisionHighlight}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "NUMERICAL PRACTICE: ${topicNode.spec.numericalPracticeHighlight}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = onOpenFormulaBook,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                            ) {
                                Icon(Icons.Filled.Functions, contentDescription = null, modifier = Modifier.size(15.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Revise Formulas", style = MaterialTheme.typography.labelSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            OutlinedButton(
                                onClick = onPracticeElectrical,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                            ) {
                                Icon(Icons.Filled.Calculate, contentDescription = null, modifier = Modifier.size(15.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Drill MCQs", style = MaterialTheme.typography.labelSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                }

                // 3 Stages: Beginner, Intermediate, Exam-Level
                val stagesToShow = if (stageFilter != null) listOf(stageFilter) else PathwayStage.entries
                stagesToShow.forEach { stage ->
                    val stageLessons = when (stage) {
                        PathwayStage.BEGINNER -> topicNode.beginnerLessons
                        PathwayStage.INTERMEDIATE -> topicNode.intermediateLessons
                        PathwayStage.EXAM_LEVEL -> topicNode.examLevelLessons
                    }
                    if (stageLessons.isNotEmpty()) {
                        StageSectionHeader(
                            stage = stage,
                            masteredCount = stageLessons.count { it.masteryState == MasteryState.MASTERED },
                            totalCount = stageLessons.size
                        )
                        stageLessons.forEach { lessonNode ->
                            PathwayLessonItemRow(
                                lessonNode = lessonNode,
                                onToggleCompleted = { onToggleSubtopicCompleted(lessonNode.subtopic) },
                                onOpenLesson = { onOpenSubtopicLesson(lessonNode.subtopic.id) },
                                onOpenAiTeacher = {
                                    onOpenAiTeacherAction(lessonNode.subtopic.id, lessonNode.recommendedAiStep)
                                },
                                onOpenFormulas = {
                                    onOpenAiTeacherAction(lessonNode.subtopic.id, 5)
                                },
                                onOpenNumericals = {
                                    onOpenAiTeacherAction(lessonNode.subtopic.id, 6)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StageSectionHeader(
    stage: PathwayStage,
    masteredCount: Int,
    totalCount: Int
) {
    val ext = BhelTheme.extendedColors
    val (bg, fg) = when (stage) {
        PathwayStage.BEGINNER -> ext.tealSurface to ext.onTealSurface
        PathwayStage.INTERMEDIATE -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        PathwayStage.EXAM_LEVEL -> ext.warningSurface to ext.warning
    }
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = bg.copy(alpha = 0.7f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 7.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stage.label,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = fg
                )
                Text(
                    text = stage.description,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                text = "$masteredCount/$totalCount",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                color = fg
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PathwayLessonItemRow(
    lessonNode: PathwayLessonNode,
    onToggleCompleted: () -> Unit,
    onOpenLesson: () -> Unit,
    onOpenAiTeacher: () -> Unit,
    onOpenFormulas: () -> Unit,
    onOpenNumericals: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val isMastered = lessonNode.masteryState == MasteryState.MASTERED

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (isMastered) {
            ext.successSurface.copy(alpha = 0.25f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        border = BorderStroke(
            width = 1.dp,
            color = if (lessonNode.masteryState == MasteryState.REVISION_DUE) {
                ext.warning.copy(alpha = 0.5f)
            } else {
                ext.cardBorder
            }
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pathway_lesson_${lessonNode.subtopic.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Checkbox(
                    checked = lessonNode.subtopic.isCompleted,
                    onCheckedChange = { onToggleCompleted() },
                    colors = CheckboxDefaults.colors(checkedColor = ext.tealAccent),
                    modifier = Modifier.testTag("pathway_lesson_check_${lessonNode.subtopic.id}")
                )
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Lesson ${lessonNode.spec.lessonOrderInTopic} · ${lessonNode.spec.estimatedMinutes} min",
                            fontFamily = MonoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ext.tealAccent
                        )
                        MasteryStateBadge(state = lessonNode.masteryState)
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = lessonNode.subtopic.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = if (isMastered) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                        textDecoration = if (isMastered) TextDecoration.LineThrough else TextDecoration.None
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (lessonNode.prerequisitesSatisfied) {
                            MetricPillBadge(
                                label = "Prereq Ready",
                                containerColor = ext.successSurface,
                                contentColor = ext.success
                            )
                        } else {
                            MetricPillBadge(
                                label = "First: ${lessonNode.unmetPrerequisiteTitles.firstOrNull().orEmpty()}",
                                containerColor = ext.warningSurface,
                                contentColor = ext.warning
                            )
                        }
                        if (lessonNode.retentionPercent > 0) {
                            MetricPillBadge(
                                label = "${lessonNode.retentionPercent}% Ret.",
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Prerequisite concept + Formula + Numerical details
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 10.dp, vertical = 7.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                lessonNode.spec.mustUnderstandFirst.firstOrNull()?.let { first ->
                    Text(
                        text = "First: $first",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Text(
                    text = "Formulas: ${lessonNode.spec.formulaRevisionFocus}",
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.tealAccent,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "Numericals: ${lessonNode.spec.numericalPracticeFocus}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // 1-Tap Action Chips (Lesson, AI Teacher, Formula Step, Numerical Step)
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                PathwayActionChip(
                    label = lessonNode.recommendedActionLabel,
                    icon = Icons.Filled.AutoAwesome,
                    highlighted = true,
                    onClick = onOpenAiTeacher,
                    testTag = "pathway_lesson_ai_${lessonNode.subtopic.id}"
                )
                PathwayActionChip(
                    label = "Lesson",
                    icon = Icons.Filled.MenuBook,
                    highlighted = false,
                    onClick = onOpenLesson,
                    testTag = "pathway_lesson_open_${lessonNode.subtopic.id}"
                )
                PathwayActionChip(
                    label = "Formulas",
                    icon = Icons.Filled.Functions,
                    highlighted = false,
                    onClick = onOpenFormulas,
                    testTag = "pathway_lesson_formula_${lessonNode.subtopic.id}"
                )
                PathwayActionChip(
                    label = "Numericals",
                    icon = Icons.Filled.Calculate,
                    highlighted = false,
                    onClick = onOpenNumericals,
                    testTag = "pathway_lesson_num_${lessonNode.subtopic.id}"
                )
            }
        }
    }
}

@Composable
private fun PathwayActionChip(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    highlighted: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val ext = BhelTheme.extendedColors
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        color = if (highlighted) ext.tealAccent else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        border = if (highlighted) null else BorderStroke(1.dp, ext.cardBorder),
        modifier = Modifier
            .heightIn(min = 40.dp)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (highlighted) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = if (highlighted) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
