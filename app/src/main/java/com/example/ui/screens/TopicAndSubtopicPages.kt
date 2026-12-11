package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.mastery.MasteryState
import com.example.data.mastery.SubtopicMasterySnapshot
import com.example.data.mastery.TopicMasterySnapshot
import com.example.data.model.SyllabusStatus
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import com.example.ui.components.BhelCard
import com.example.ui.components.FormulaBlock
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MasteryFiveStatePillRow
import com.example.ui.components.MasteryStateBadge
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.NextRecommendedActionStrip
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

@Composable
fun StatusBadgePill(
    status: SyllabusStatus,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val (bg, fg, icon) = when (status) {
        SyllabusStatus.COMPLETED -> Triple(ext.successSurface, ext.success, Icons.Filled.CheckCircle)
        SyllabusStatus.REVISION_DUE -> Triple(ext.warningSurface, ext.warning, Icons.Filled.Flag)
        SyllabusStatus.PENDING -> Triple(
            MaterialTheme.colorScheme.surfaceVariant,
            MaterialTheme.colorScheme.onSurfaceVariant,
            Icons.Filled.Schedule
        )
    }
    MetricPillBadge(
        label = status.label,
        containerColor = bg,
        contentColor = fg,
        icon = icon,
        modifier = modifier
    )
}

@Composable
fun SubtopicChecklistRow(
    subtopic: SyllabusSubtopicEntity,
    subtitle: String? = null,
    masterySnapshot: SubtopicMasterySnapshot? = null,
    onRecommendedActionClick: (() -> Unit)? = null,
    onToggleChecked: () -> Unit,
    onToggleBookmark: () -> Unit,
    onClickRow: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val isMastered = masterySnapshot?.state == MasteryState.MASTERED
    BhelCard(
        containerColor = if (isMastered || subtopic.isCompleted) {
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        onClick = onClickRow,
        modifier = modifier.testTag("subtopic_row_${subtopic.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Checkbox(
                checked = subtopic.isCompleted,
                onCheckedChange = { onToggleChecked() },
                colors = CheckboxDefaults.colors(checkedColor = ext.tealAccent),
                modifier = Modifier.testTag("subtopic_checkbox_${subtopic.id}")
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = subtopic.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (isMastered) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                    textDecoration = if (isMastered) TextDecoration.LineThrough else TextDecoration.None
                )
                if (subtitle != null) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (masterySnapshot != null) {
                        MasteryStateBadge(state = masterySnapshot.state)
                        if (masterySnapshot.retentionPercent > 0) {
                            MetricPillBadge(
                                label = "${masterySnapshot.retentionPercent}% Ret.",
                                containerColor = if (masterySnapshot.retentionPercent >= 80) ext.successSurface else MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = if (masterySnapshot.retentionPercent >= 80) ext.success else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        StatusBadgePill(status = subtopic.status)
                    }
                    if (subtopic.isWeak || (masterySnapshot?.unresolvedWeakConcepts?.isNotEmpty() == true)) {
                        MetricPillBadge(
                            label = "Weak",
                            containerColor = ext.dangerSurface,
                            contentColor = ext.danger
                        )
                    }
                    if (subtopic.personalNotes.isNotBlank()) {
                        MetricPillBadge(
                            label = "Notes",
                            containerColor = ext.tealSurface,
                            contentColor = ext.onTealSurface
                        )
                    }
                }
            }
            IconButton(
                onClick = onToggleBookmark,
                modifier = Modifier.testTag("subtopic_bookmark_${subtopic.id}")
            ) {
                Icon(
                    imageVector = if (subtopic.isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                    contentDescription = if (subtopic.isBookmarked) "Remove bookmark" else "Bookmark lesson",
                    tint = if (subtopic.isBookmarked) ext.tealAccent else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Open subtopic lesson",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (masterySnapshot != null && onRecommendedActionClick != null) {
            Spacer(modifier = Modifier.height(8.dp))
            NextRecommendedActionStrip(
                action = masterySnapshot.nextAction,
                compact = true,
                onActionClick = onRecommendedActionClick
            )
        }
    }
}

@Composable
fun TopicDetailPage(
    topic: SyllabusTopicEntity,
    subtopics: List<SyllabusSubtopicEntity>,
    topicMastery: TopicMasterySnapshot? = null,
    subtopicMasteryById: Map<String, SubtopicMasterySnapshot> = emptyMap(),
    onBack: () -> Unit,
    onToggleWholeTopic: () -> Unit,
    onToggleTopicWeak: () -> Unit,
    onToggleTopicRevision: () -> Unit,
    onToggleSubtopicCompleted: (SyllabusSubtopicEntity) -> Unit,
    onToggleSubtopicBookmark: (SyllabusSubtopicEntity) -> Unit,
    onOpenSubtopic: (String) -> Unit,
    onPracticeSubject: () -> Unit,
    onOpenAiTeacherAction: (String, Int) -> Unit = { _, _ -> },
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    var filter by remember { mutableStateOf("All") }

    val completedCount = subtopics.count { it.status == SyllabusStatus.COMPLETED }
    val pendingCount = subtopics.count { it.status == SyllabusStatus.PENDING }
    val revDueCount = subtopics.count { it.status == SyllabusStatus.REVISION_DUE }
    val allChecked = subtopics.isNotEmpty() && subtopics.all { it.isCompleted }

    val filteredSubtopics = remember(subtopics, subtopicMasteryById, filter) {
        subtopics.filter { sub ->
            val state = subtopicMasteryById[sub.id]?.state
            when (filter) {
                "Not Started" -> state == MasteryState.NOT_STARTED
                "Learning" -> state == MasteryState.LEARNING
                "Practising" -> state == MasteryState.PRACTISING
                "Revision Due" -> state == MasteryState.REVISION_DUE || (state == null && sub.status == SyllabusStatus.REVISION_DUE)
                "Mastered" -> state == MasteryState.MASTERED
                "Bookmarked" -> sub.isBookmarked
                else -> true
            }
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
            item(key = "topic_top_bar") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("topic_detail_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to subject topics"
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${topic.subject} · Topic ${topic.topicNumber}",
                            style = MaterialTheme.typography.labelMedium,
                            color = ext.tealAccent
                        )
                        Text(
                            text = topic.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }

            item(key = "topic_progress_card") {
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (topicMastery != null) {
                            MasteryStateBadge(state = topicMastery.state)
                        } else {
                            StatusBadgePill(status = topic.status)
                        }
                        Text(
                            text = if (topicMastery != null) {
                                "${topicMastery.masteredCount}/${subtopics.size} Mastered (${topicMastery.masteryPercent}%)"
                            } else {
                                "${subtopics.count { it.isCompleted }} / ${subtopics.size} Checked (${topic.progressPercent}%)"
                            },
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = ext.tealAccent
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    LinearMeterBar(
                        progress = (topicMastery?.masteryPercent ?: topic.progressPercent) / 100f,
                        height = 8.dp,
                        activeColor = if (topicMastery?.state == MasteryState.MASTERED) ext.success else ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    if (topicMastery != null) {
                        MasteryFiveStatePillRow(
                            notStartedCount = topicMastery.notStartedCount,
                            learningCount = topicMastery.learningCount,
                            practisingCount = topicMastery.practisingCount,
                            revisionDueCount = topicMastery.revisionDueCount,
                            masteredCount = topicMastery.masteredCount
                        )
                        topicMastery.nextAction?.let { nextAction ->
                            Spacer(modifier = Modifier.height(10.dp))
                            NextRecommendedActionStrip(
                                action = nextAction,
                                onActionClick = {
                                    onOpenAiTeacherAction(
                                        nextAction.targetSubtopicId,
                                        nextAction.targetStepNumber
                                    )
                                }
                            )
                        }
                    } else {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            MetricPillBadge(
                                label = "$completedCount Completed",
                                containerColor = ext.successSurface,
                                contentColor = ext.success
                            )
                            MetricPillBadge(
                                label = "$pendingCount Pending",
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            MetricPillBadge(
                                label = "$revDueCount Rev. Due",
                                containerColor = ext.warningSurface,
                                contentColor = ext.warning
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onToggleWholeTopic,
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("mark_topic_mastered_button")
                        ) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (allChecked) "Uncheck All" else "Complete All")
                        }
                        OutlinedButton(
                            onClick = onPracticeSubject,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("topic_practice_now_button")
                        ) {
                            Icon(Icons.Outlined.Quiz, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Practice")
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onToggleTopicWeak,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("toggle_weak_topic_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.WarningAmber,
                                contentDescription = null,
                                tint = if (topic.isWeak) ext.danger else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (topic.isWeak) "Weak Flagged" else "Flag Weak")
                        }
                        OutlinedButton(
                            onClick = onToggleTopicRevision,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("toggle_revision_topic_button")
                        ) {
                            Icon(
                                imageVector = if (topic.needsRevision) Icons.Filled.Flag else Icons.Outlined.Flag,
                                contentDescription = null,
                                tint = if (topic.needsRevision) ext.warning else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (topic.needsRevision) "Rev. Due" else "Mark Rev. Due")
                        }
                    }
                }
            }

            item(key = "subtopics_header") {
                SectionHeader(
                    title = "Syllabus Lessons (${subtopics.size})",
                    subtitle = "Master each subtopic: Lesson → Concept Test (≥80%) → Mastery Test (≥80%)"
                )
            }

            item(key = "subtopic_status_chips") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(
                        listOf("All", "Not Started", "Learning", "Practising", "Revision Due", "Mastered", "Bookmarked")
                    ) { chip ->
                        FilterChip(
                            selected = filter == chip,
                            onClick = { filter = chip },
                            label = { Text(chip) }
                        )
                    }
                }
            }

            items(filteredSubtopics, key = { it.id }) { subtopic ->
                val snap = subtopicMasteryById[subtopic.id]
                SubtopicChecklistRow(
                    subtopic = subtopic,
                    subtitle = "Lesson ${subtopic.sortOrder} of ${subtopics.size} · Tap to study",
                    masterySnapshot = snap,
                    onRecommendedActionClick = snap?.let { s ->
                        { onOpenAiTeacherAction(s.nextAction.targetSubtopicId, s.nextAction.targetStepNumber) }
                    },
                    onToggleChecked = { onToggleSubtopicCompleted(subtopic) },
                    onToggleBookmark = { onToggleSubtopicBookmark(subtopic) },
                    onClickRow = { onOpenSubtopic(subtopic.id) }
                )
            }

            item(key = "topic_concepts_card") {
                BhelCard {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.MenuBook,
                            contentDescription = null,
                            tint = ext.tealAccent,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "Key Concepts & Syllabus Scope",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = topic.summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        topic.keyConcepts.forEachIndexed { idx, concept ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(
                                    text = "0${idx + 1}",
                                    fontFamily = MonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = ext.tealAccent
                                )
                                Text(
                                    text = concept,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }

            item(key = "topic_formulas_card") {
                BhelCard {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Psychology,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "Quick Topic Formulas",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        topic.formulas.forEach { formula ->
                            FormulaBlock(formula = formula)
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
