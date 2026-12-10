package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BhelSubjects
import com.example.data.model.SubjectProgressSummary
import com.example.data.model.SyllabusStatus
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

@Composable
fun LearnScreen(
    uiState: BhelUiState,
    selectedSubject: String?,
    selectedTopicId: String?,
    selectedSubtopicId: String?,
    onSelectSubject: (String?) -> Unit,
    onSelectTopic: (String) -> Unit,
    onCloseTopic: () -> Unit,
    onSelectSubtopic: (String) -> Unit,
    onCloseSubtopic: () -> Unit,
    onToggleWholeTopicCompleted: (SyllabusTopicEntity) -> Unit,
    onToggleTopicWeak: (String, Boolean) -> Unit,
    onToggleTopicRevision: (String, Boolean) -> Unit,
    onToggleSubtopicCompleted: (SyllabusSubtopicEntity) -> Unit,
    onToggleSubtopicRevisionDue: (SyllabusSubtopicEntity) -> Unit,
    onToggleSubtopicWeak: (SyllabusSubtopicEntity) -> Unit,
    onSaveSubtopicNotes: (String, String) -> Unit,
    onPracticeSubject: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeTopic = uiState.syllabusTopics.firstOrNull { it.id == selectedTopicId }
    val activeTopicSubtopics = remember(activeTopic, uiState.subtopicsByTopicId) {
        if (activeTopic != null) uiState.subtopicsByTopicId[activeTopic.id].orEmpty() else emptyList()
    }
    val activeSubtopic = activeTopicSubtopics.firstOrNull { it.id == selectedSubtopicId }

    // Level 3b: Dedicated Subtopic Page
    if (activeTopic != null && activeSubtopic != null) {
        BackHandler(onBack = onCloseSubtopic)
        SubtopicDetailPage(
            topic = activeTopic,
            subtopic = activeSubtopic,
            siblings = activeTopicSubtopics,
            onBack = onCloseSubtopic,
            onToggleCompleted = { onToggleSubtopicCompleted(activeSubtopic) },
            onToggleRevisionDue = { onToggleSubtopicRevisionDue(activeSubtopic) },
            onToggleWeak = { onToggleSubtopicWeak(activeSubtopic) },
            onSaveNotes = { notes -> onSaveSubtopicNotes(activeSubtopic.id, notes) },
            onNavigateSibling = onSelectSubtopic,
            modifier = modifier
        )
        return
    }

    // Level 3a: Topic Detail Page with all subtopics & checkboxes
    if (activeTopic != null) {
        BackHandler(onBack = onCloseTopic)
        TopicDetailPage(
            topic = activeTopic,
            subtopics = activeTopicSubtopics,
            onBack = onCloseTopic,
            onToggleWholeTopic = { onToggleWholeTopicCompleted(activeTopic) },
            onToggleTopicWeak = { onToggleTopicWeak(activeTopic.id, !activeTopic.isWeak) },
            onToggleTopicRevision = { onToggleTopicRevision(activeTopic.id, !activeTopic.needsRevision) },
            onToggleSubtopicCompleted = onToggleSubtopicCompleted,
            onOpenSubtopic = onSelectSubtopic,
            onPracticeSubject = { onPracticeSubject(activeTopic.subject) },
            modifier = modifier
        )
        return
    }

    // Level 2: Selected Subject -> Full Topic List with checkboxes
    if (selectedSubject != null) {
        BackHandler { onSelectSubject(null) }
        SubjectTopicsPage(
            subjectName = selectedSubject,
            uiState = uiState,
            onBack = { onSelectSubject(null) },
            onSelectTopic = onSelectTopic,
            onToggleWholeTopicCompleted = onToggleWholeTopicCompleted,
            modifier = modifier
        )
        return
    }

    // Level 1: 4 Main Subjects Overview + Global Subtopic Search
    var searchQuery by remember { mutableStateOf("") }
    var statusFilter by remember { mutableStateOf("All") }

    val matchingSubtopics = remember(uiState.allSubtopics, searchQuery, statusFilter) {
        if (searchQuery.isBlank() && statusFilter == "All") {
            emptyList()
        } else {
            uiState.allSubtopics.filter { sub ->
                val matchesStatus = when (statusFilter) {
                    "Completed" -> sub.status == SyllabusStatus.COMPLETED
                    "Pending" -> sub.status == SyllabusStatus.PENDING
                    "Revision Due" -> sub.status == SyllabusStatus.REVISION_DUE
                    else -> true
                }
                val matchesQuery = searchQuery.isBlank() ||
                    sub.title.contains(searchQuery, ignoreCase = true) ||
                    sub.subject.contains(searchQuery, ignoreCase = true)
                matchesStatus && matchesQuery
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
            item(key = "overall_syllabus_banner") {
                SyllabusOverviewCard(uiState = uiState)
            }

            item(key = "learn_search_field") {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search any topic or subtopic (e.g., 8085, Traction, Venn)…") },
                    leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("learn_search_input")
                )
            }

            item(key = "status_filter_row") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf("All", "Pending", "Completed", "Revision Due")) { filter ->
                        FilterChip(
                            selected = statusFilter == filter,
                            onClick = { statusFilter = filter },
                            label = { Text(filter) },
                            modifier = Modifier.testTag("learn_status_${filter.lowercase().replace(" ", "_")}")
                        )
                    }
                }
            }

            if (searchQuery.isNotBlank() || statusFilter != "All") {
                item(key = "filtered_subtopics_header") {
                    SectionHeader(
                        title = "Matching Subtopics",
                        subtitle = "${matchingSubtopics.size} syllabus items found · Tap checkbox or open page"
                    )
                }

                items(matchingSubtopics, key = { "search_${it.id}" }) { sub ->
                    val parentTopic = uiState.syllabusTopics.firstOrNull { it.id == sub.topicId }
                    SubtopicChecklistRow(
                        subtopic = sub,
                        subtitle = "${sub.subject} · ${parentTopic?.title.orEmpty()}",
                        onToggleChecked = { onToggleSubtopicCompleted(sub) },
                        onClickRow = {
                            onSelectTopic(sub.topicId)
                            onSelectSubtopic(sub.id)
                        }
                    )
                }
            } else {
                item(key = "four_subjects_header") {
                    SectionHeader(
                        title = "BHEL ST 2027 Official Syllabus",
                        subtitle = "4 main subjects · Tap a subject to inspect every topic & subtopic"
                    )
                }

                items(uiState.subjectSummaries, key = { it.subject }) { summary ->
                    MainSubjectCard(
                        summary = summary,
                        onClick = { onSelectSubject(summary.subject) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun SyllabusOverviewCard(uiState: BhelUiState) {
    val ext = BhelTheme.extendedColors
    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Complete BHEL ST 2027 Syllabus",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "${uiState.syllabusTopics.size} topics · ${uiState.totalSubtopicsCount} preserved subtopics",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = "${uiState.overallSyllabusPercent}%",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = ext.tealAccent
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        LinearMeterBar(
            progress = uiState.overallSyllabusPercent / 100f,
            height = 10.dp,
            activeColor = ext.tealAccent
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MetricPillBadge(
                label = "${uiState.completedSubtopicsCount} Completed",
                containerColor = ext.successSurface,
                contentColor = ext.success,
                icon = Icons.Filled.CheckCircle
            )
            MetricPillBadge(
                label = "${uiState.pendingSubtopicsCount} Pending",
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                icon = Icons.Filled.Schedule
            )
            MetricPillBadge(
                label = "${uiState.revisionDueSubtopicsCount} Rev. Due",
                containerColor = ext.warningSurface,
                contentColor = ext.warning,
                icon = Icons.Filled.Flag
            )
        }
    }
}

@Composable
private fun MainSubjectCard(
    summary: SubjectProgressSummary,
    onClick: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val icon = when (summary.subject) {
        BhelSubjects.ELECTRICAL_ENGINEERING -> Icons.Filled.Bolt
        BhelSubjects.REASONING -> Icons.Filled.Psychology
        BhelSubjects.ENGLISH -> Icons.Filled.MenuBook
        else -> Icons.Filled.Public
    }
    val subtitleText = when (summary.subject) {
        BhelSubjects.ELECTRICAL_ENGINEERING -> "11 Core Technical Topics · ${summary.subtopicCount} subtopics"
        BhelSubjects.REASONING -> "${summary.topicCount} Exam Sections · ${summary.subtopicCount} subtopics"
        BhelSubjects.ENGLISH -> "${summary.topicCount} Exam Sections · ${summary.subtopicCount} subtopics"
        else -> "${summary.topicCount} Knowledge Domains · ${summary.subtopicCount} subtopics"
    }

    BhelCard(
        onClick = onClick,
        modifier = Modifier.testTag("main_subject_${summary.subject.lowercase().take(10).replace(" ", "_")}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MetricPillBadge(
                label = if (summary.isTechnical) "TECHNICAL" else "COMMON SECTION",
                containerColor = if (summary.isTechnical) MaterialTheme.colorScheme.primaryContainer else ext.tealSurface,
                contentColor = if (summary.isTechnical) MaterialTheme.colorScheme.onPrimaryContainer else ext.onTealSurface,
                icon = icon
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = "${summary.progressPercent}%",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = ext.tealAccent
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Open subject",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = summary.subject,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(3.dp))
        Text(
            text = subtitleText,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))
        LinearMeterBar(
            progress = summary.progressPercent / 100f,
            height = 7.dp,
            activeColor = if (summary.progressPercent >= 100) ext.success else ext.tealAccent
        )

        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MetricPillBadge(
                label = "${summary.completedSubtopics} Done",
                containerColor = ext.successSurface,
                contentColor = ext.success
            )
            MetricPillBadge(
                label = "${summary.pendingSubtopics} Pending",
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (summary.revisionDueSubtopics > 0) {
                MetricPillBadge(
                    label = "${summary.revisionDueSubtopics} Rev. Due",
                    containerColor = ext.warningSurface,
                    contentColor = ext.warning
                )
            }
        }
    }
}

@Composable
private fun SubjectTopicsPage(
    subjectName: String,
    uiState: BhelUiState,
    onBack: () -> Unit,
    onSelectTopic: (String) -> Unit,
    onToggleWholeTopicCompleted: (SyllabusTopicEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    var statusFilter by remember { mutableStateOf("All") }

    val subjectSummary = uiState.subjectSummaries.firstOrNull { it.subject == subjectName }
    val allSubjectTopics = remember(uiState.syllabusTopics, subjectName) {
        uiState.syllabusTopics
            .filter { it.subject == subjectName }
            .sortedBy { it.topicNumber }
    }
    val filteredTopics = remember(allSubjectTopics, statusFilter) {
        allSubjectTopics.filter { topic ->
            when (statusFilter) {
                "Completed" -> topic.status == SyllabusStatus.COMPLETED
                "Pending" -> topic.status == SyllabusStatus.PENDING
                "Revision Due" -> topic.status == SyllabusStatus.REVISION_DUE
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "subject_nav_header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("subject_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to all subjects"
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "BHEL ST 2027 SYLLABUS",
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.tealAccent
                        )
                        Text(
                            text = subjectName,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            if (subjectSummary != null) {
                item(key = "subject_summary_banner") {
                    BhelCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${subjectSummary.topicCount} Topics · ${subjectSummary.subtopicCount} Subtopics",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = "${subjectSummary.progressPercent}%",
                                fontFamily = MonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = ext.tealAccent
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        LinearMeterBar(
                            progress = subjectSummary.progressPercent / 100f,
                            height = 8.dp,
                            activeColor = ext.tealAccent
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            MetricPillBadge(
                                label = "${subjectSummary.completedSubtopics} Completed",
                                containerColor = ext.successSurface,
                                contentColor = ext.success
                            )
                            MetricPillBadge(
                                label = "${subjectSummary.pendingSubtopics} Pending",
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            MetricPillBadge(
                                label = "${subjectSummary.revisionDueSubtopics} Rev. Due",
                                containerColor = ext.warningSurface,
                                contentColor = ext.warning
                            )
                        }
                    }
                }
            }

            item(key = "subject_topic_filters") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf("All", "Pending", "Completed", "Revision Due")) { chip ->
                        FilterChip(
                            selected = statusFilter == chip,
                            onClick = { statusFilter = chip },
                            label = { Text(chip) }
                        )
                    }
                }
            }

            items(filteredTopics, key = { it.id }) { topic ->
                val subs = uiState.subtopicsByTopicId[topic.id].orEmpty()
                val doneSubs = subs.count { it.isCompleted }
                val revDueSubs = subs.count { it.needsRevision }
                val isFullyDone = subs.isNotEmpty() && doneSubs == subs.size

                BhelCard(
                    onClick = { onSelectTopic(topic.id) },
                    modifier = Modifier.testTag("syllabus_topic_card_${topic.id}")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Checkbox(
                            checked = isFullyDone,
                            onCheckedChange = { onToggleWholeTopicCompleted(topic) },
                            colors = CheckboxDefaults.colors(checkedColor = ext.tealAccent),
                            modifier = Modifier.testTag("topic_checkbox_${topic.id}")
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "TOPIC ${topic.topicNumber} · ${topic.questionWeightLabel}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ext.tealAccent
                                )
                                StatusBadgePill(status = topic.status)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = topic.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "$doneSubs / ${subs.size} subtopics completed" +
                                    if (revDueSubs > 0) " · $revDueSubs revision due" else "",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                LinearMeterBar(
                                    progress = topic.progressPercent / 100f,
                                    height = 6.dp,
                                    activeColor = if (isFullyDone) ext.success else ext.tealAccent,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = "${topic.progressPercent}%",
                                    fontFamily = MonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
