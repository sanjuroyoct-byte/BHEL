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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Save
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.example.data.model.SyllabusStatus
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import com.example.ui.components.BhelCard
import com.example.ui.components.FormulaBlock
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MetricPillBadge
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
    onToggleChecked: () -> Unit,
    onClickRow: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    BhelCard(
        containerColor = if (subtopic.isCompleted) {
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
            horizontalArrangement = Arrangement.spacedBy(8.dp)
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
                    color = if (subtopic.isCompleted) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                    textDecoration = if (subtopic.isCompleted) TextDecoration.LineThrough else TextDecoration.None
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
                    StatusBadgePill(status = subtopic.status)
                    if (subtopic.isWeak) {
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
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Open subtopic details",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun TopicDetailPage(
    topic: SyllabusTopicEntity,
    subtopics: List<SyllabusSubtopicEntity>,
    onBack: () -> Unit,
    onToggleWholeTopic: () -> Unit,
    onToggleTopicWeak: () -> Unit,
    onToggleTopicRevision: () -> Unit,
    onToggleSubtopicCompleted: (SyllabusSubtopicEntity) -> Unit,
    onOpenSubtopic: (String) -> Unit,
    onPracticeSubject: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    var filter by remember { mutableStateOf("All") }

    val completedCount = subtopics.count { it.status == SyllabusStatus.COMPLETED }
    val pendingCount = subtopics.count { it.status == SyllabusStatus.PENDING }
    val revDueCount = subtopics.count { it.status == SyllabusStatus.REVISION_DUE }
    val allChecked = subtopics.isNotEmpty() && subtopics.all { it.isCompleted }

    val filteredSubtopics = remember(subtopics, filter) {
        subtopics.filter { sub ->
            when (filter) {
                "Completed" -> sub.status == SyllabusStatus.COMPLETED
                "Pending" -> sub.status == SyllabusStatus.PENDING
                "Revision Due" -> sub.status == SyllabusStatus.REVISION_DUE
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
                        StatusBadgePill(status = topic.status)
                        Text(
                            text = "${subtopics.count { it.isCompleted }} / ${subtopics.size} Checked (${topic.progressPercent}%)",
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = ext.tealAccent
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    LinearMeterBar(
                        progress = topic.progressPercent / 100f,
                        height = 8.dp,
                        activeColor = if (allChecked) ext.success else ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))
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
                    title = "Official Syllabus Subtopics (${subtopics.size})",
                    subtitle = "Check off each subtopic or tap to open its study page"
                )
            }

            item(key = "subtopic_status_chips") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf("All", "Pending", "Completed", "Revision Due")) { chip ->
                        FilterChip(
                            selected = filter == chip,
                            onClick = { filter = chip },
                            label = { Text(chip) }
                        )
                    }
                }
            }

            items(filteredSubtopics, key = { it.id }) { subtopic ->
                SubtopicChecklistRow(
                    subtopic = subtopic,
                    subtitle = "Subtopic ${subtopic.sortOrder} of ${subtopics.size}",
                    onToggleChecked = { onToggleSubtopicCompleted(subtopic) },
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
                            text = "High-Yield Formulas",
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

@Composable
fun SubtopicDetailPage(
    topic: SyllabusTopicEntity,
    subtopic: SyllabusSubtopicEntity,
    siblings: List<SyllabusSubtopicEntity>,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit,
    onToggleRevisionDue: () -> Unit,
    onToggleWeak: () -> Unit,
    onSaveNotes: (String) -> Unit,
    onNavigateSibling: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val currentIdx = siblings.indexOfFirst { it.id == subtopic.id }
    val prevSibling = siblings.getOrNull(currentIdx - 1)
    val nextSibling = siblings.getOrNull(currentIdx + 1)

    var notesDraft by remember(subtopic.id) { mutableStateOf(subtopic.personalNotes) }
    var savedFeedback by remember(subtopic.id) { mutableStateOf(false) }

    LaunchedEffect(subtopic.personalNotes) {
        if (notesDraft != subtopic.personalNotes && !savedFeedback) {
            notesDraft = subtopic.personalNotes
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
            item(key = "subtopic_header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("subtopic_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to topic checklist"
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${topic.subject} › ${topic.title}",
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.tealAccent,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Subtopic ${subtopic.sortOrder} of ${siblings.size}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    StatusBadgePill(status = subtopic.status)
                }
            }

            item(key = "subtopic_main_card") {
                BhelCard {
                    Text(
                        text = subtopic.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = subtopic.isCompleted,
                            onCheckedChange = { onToggleCompleted() },
                            colors = CheckboxDefaults.colors(checkedColor = ext.tealAccent),
                            modifier = Modifier.testTag("subtopic_page_checkbox")
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (subtopic.isCompleted) "Subtopic Completed" else "Mark Subtopic Completed",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = "Updates Topic ${topic.topicNumber} & Dashboard syllabus progress automatically",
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
                        OutlinedButton(
                            onClick = onToggleRevisionDue,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("subtopic_revision_toggle")
                        ) {
                            Icon(
                                imageVector = if (subtopic.needsRevision) Icons.Filled.Flag else Icons.Outlined.Flag,
                                contentDescription = null,
                                tint = if (subtopic.needsRevision) ext.warning else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (subtopic.needsRevision) "Revision Due" else "Set Rev. Due")
                        }
                        OutlinedButton(
                            onClick = onToggleWeak,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("subtopic_weak_toggle")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.WarningAmber,
                                contentDescription = null,
                                tint = if (subtopic.isWeak) ext.danger else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (subtopic.isWeak) "Weak Marked" else "Flag Weak")
                        }
                    }
                }
            }

            item(key = "subtopic_notes_card") {
                BhelCard {
                    Text(
                        text = "Personal Revision Notes & Formulas",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Saved locally on this device for quick last-week revision.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = notesDraft,
                        onValueChange = {
                            notesDraft = it
                            savedFeedback = false
                        },
                        placeholder = { Text("Jot down shortcuts, textbook page numbers, tricky MCQ points…") },
                        minLines = 4,
                        maxLines = 8,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("subtopic_notes_input")
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (savedFeedback) "Saved locally" else "",
                            style = MaterialTheme.typography.labelMedium,
                            color = ext.success
                        )
                        Button(
                            onClick = {
                                onSaveNotes(notesDraft)
                                savedFeedback = true
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                            modifier = Modifier.testTag("save_subtopic_notes_button")
                        ) {
                            Icon(Icons.Filled.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Save Notes")
                        }
                    }
                }
            }

            item(key = "parent_topic_formulas") {
                BhelCard {
                    Text(
                        text = "Topic Reference Formulas (${topic.title})",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        topic.formulas.forEach { formula ->
                            FormulaBlock(formula = formula)
                        }
                    }
                }
            }

            item(key = "sibling_nav") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { prevSibling?.let { onNavigateSibling(it.id) } },
                        enabled = prevSibling != null,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("prev_subtopic_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Previous")
                    }
                    Button(
                        onClick = { nextSibling?.let { onNavigateSibling(it.id) } },
                        enabled = nextSibling != null,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("next_subtopic_button")
                    ) {
                        Text("Next Subtopic")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
