package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.AiTeacherProgressEntity
import com.example.data.model.AiWeakConceptEntity
import com.example.data.model.BhelSubjects
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import com.example.ui.components.BhelCard
import com.example.ui.components.MetricPillBadge
import com.example.ui.theme.BhelTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiSubtopicPickerSheet(
    topics: List<SyllabusTopicEntity>,
    subtopics: List<SyllabusSubtopicEntity>,
    progressBySubtopicId: Map<String, AiTeacherProgressEntity>,
    currentSubtopicId: String?,
    onSelectSubtopic: (SyllabusSubtopicEntity) -> Unit,
    onDismiss: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var selectedSubject by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }

    val topicsById = remember(topics) { topics.associateBy { it.id } }
    val filteredSubtopics = remember(subtopics, selectedSubject, searchQuery) {
        subtopics.filter { sub ->
            val matchSubject = selectedSubject == "All" || sub.subject == selectedSubject
            val topicTitle = topicsById[sub.topicId]?.title.orEmpty()
            val matchQuery = searchQuery.isBlank() ||
                sub.title.contains(searchQuery, ignoreCase = true) ||
                topicTitle.contains(searchQuery, ignoreCase = true)
            matchSubject && matchQuery
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Choose Any Syllabus Subtopic",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "All ${subtopics.size} official BHEL ST 2027 subtopics — taught 1 step at a time",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, contentDescription = "Close subtopic picker")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search topic or subtopic (e.g., Transformer, 8085, Venn)...") },
                leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("ai_picker_search")
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val options = listOf("All") + BhelSubjects.orderedMainSubjects
                items(options) { subj ->
                    val shortLabel = when (subj) {
                        BhelSubjects.ELECTRICAL_ENGINEERING -> "Electrical (11)"
                        BhelSubjects.REASONING -> "Reasoning"
                        BhelSubjects.ENGLISH -> "English"
                        BhelSubjects.GENERAL_KNOWLEDGE -> "GK"
                        else -> "All (${subtopics.size})"
                    }
                    FilterChip(
                        selected = selectedSubject == subj,
                        onClick = { selectedSubject = subj },
                        label = { Text(shortLabel) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(color = ext.cardBorder)

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 420.dp),
                contentPadding = PaddingValues(vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredSubtopics, key = { it.id }) { sub ->
                    val parentTopic = topicsById[sub.topicId]
                    val aiProg = progressBySubtopicId[sub.id]
                    val isCurrent = sub.id == currentSubtopicId

                    Surface(
                        onClick = { onSelectSubtopic(sub) },
                        shape = RoundedCornerShape(12.dp),
                        color = if (isCurrent) ext.tealSurface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                        border = BorderStroke(1.dp, if (isCurrent) ext.tealAccent else ext.cardBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ai_pick_subtopic_${sub.id}")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = parentTopic?.title ?: sub.subject,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ext.tealAccent,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = sub.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            when {
                                aiProg?.isMastered == true -> {
                                    MetricPillBadge(
                                        label = "Mastered",
                                        containerColor = ext.successSurface,
                                        contentColor = ext.success,
                                        icon = Icons.Filled.CheckCircle
                                    )
                                }
                                aiProg != null -> {
                                    MetricPillBadge(
                                        label = "Step ${aiProg.currentStep}/10",
                                        containerColor = ext.tealSurface,
                                        contentColor = ext.onTealSurface
                                    )
                                }
                                sub.isWeak -> {
                                    MetricPillBadge(
                                        label = "Weak",
                                        containerColor = ext.dangerSurface,
                                        contentColor = ext.danger
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiWeakConceptsSheet(
    weakConcepts: List<AiWeakConceptEntity>,
    subtopicsById: Map<String, SyllabusSubtopicEntity>,
    onRelearnSubtopic: (SyllabusSubtopicEntity) -> Unit,
    onDismiss: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val unresolved = weakConcepts.filter { !it.isResolved }
    val resolved = weakConcepts.filter { it.isResolved }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Saved Weak Concepts",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "${unresolved.size} active · ${resolved.size} resolved through AI re-teaching",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, contentDescription = "Close weak concepts")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (weakConcepts.isEmpty()) {
                BhelCard(
                    containerColor = ext.successSurface,
                    borderColor = ext.success.copy(alpha = 0.35f)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = ext.success)
                        Text(
                            text = "No weak concepts logged yet. Whenever you miss a Step 9 or Step 10 check, your AI Teacher saves it here so you never forget to revise it.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 420.dp),
                    contentPadding = PaddingValues(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(weakConcepts, key = { it.id }) { weak ->
                        val linkedSub = subtopicsById[weak.subtopicId]
                        BhelCard(
                            containerColor = if (weak.isResolved) {
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                            } else {
                                ext.warningSurface.copy(alpha = 0.45f)
                            },
                            borderColor = if (weak.isResolved) ext.cardBorder else ext.warning.copy(alpha = 0.4f)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                MetricPillBadge(
                                    label = if (weak.isResolved) "Resolved" else "Needs Revision (${weak.mistakeCount}x)",
                                    containerColor = if (weak.isResolved) ext.successSurface else ext.dangerSurface,
                                    contentColor = if (weak.isResolved) ext.success else ext.danger,
                                    icon = if (weak.isResolved) Icons.Filled.CheckCircle else Icons.Filled.WarningAmber
                                )
                                Text(
                                    text = weak.subject.substringBefore(" –"),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = weak.conceptTitle,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (weak.remedialTip.isNotBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = weak.remedialTip,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (linkedSub != null) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = { onRelearnSubtopic(linkedSub) },
                                    colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 48.dp)
                                ) {
                                    Icon(Icons.Filled.School, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Re-learn with AI Teacher")
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
