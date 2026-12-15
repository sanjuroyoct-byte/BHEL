package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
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
import com.example.data.mastery.MasteryState
import com.example.data.model.BhelSubjects
import com.example.data.model.SubjectProgressSummary
import com.example.data.model.SyllabusStatus
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import com.example.ui.BhelUiState
import com.example.ui.LearnWorkspaceSection
import com.example.ui.components.BhelCard
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MasteryFiveStatePillRow
import com.example.ui.components.MasteryStateBadge
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.NextRecommendedActionStrip
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

@Composable
fun LearnScreen(
    uiState: BhelUiState,
    activeSection: LearnWorkspaceSection,
    selectedSubject: String?,
    selectedTopicId: String?,
    selectedSubtopicId: String?,
    onSelectSection: (LearnWorkspaceSection) -> Unit,
    onSelectSubject: (String?) -> Unit,
    onSelectTopic: (String) -> Unit,
    onCloseTopic: () -> Unit,
    onSelectSubtopic: (String) -> Unit,
    onCloseSubtopic: () -> Unit,
    onToggleWholeTopicCompleted: (SyllabusTopicEntity) -> Unit,
    onToggleTopicWeak: (String, Boolean) -> Unit,
    onToggleTopicRevision: (String, Boolean) -> Unit,
    onToggleSubtopicCompleted: (SyllabusSubtopicEntity) -> Unit,
    onToggleSubtopicBookmark: (SyllabusSubtopicEntity) -> Unit,
    onToggleSubtopicRevisionDue: (SyllabusSubtopicEntity) -> Unit,
    onMarkSubtopicRevised: (SyllabusSubtopicEntity) -> Unit,
    onToggleSubtopicWeak: (SyllabusSubtopicEntity) -> Unit,
    onSaveSubtopicNotes: (String, String) -> Unit,
    onPracticeSubject: (String) -> Unit,
    onOpenAiTeacher: (String?) -> Unit = {},
    onOpenAiTeacherAction: (String, Int) -> Unit = { subId, _ -> onOpenAiTeacher(subId) },
    modifier: Modifier = Modifier
) {
    val activeTopic = uiState.syllabusTopics.firstOrNull { it.id == selectedTopicId }
    val activeTopicSubtopics = remember(activeTopic, uiState.subtopicsByTopicId) {
        if (activeTopic != null) uiState.subtopicsByTopicId[activeTopic.id].orEmpty() else emptyList()
    }
    val activeSubtopic = activeTopicSubtopics.firstOrNull { it.id == selectedSubtopicId }

    // Level 3b: Full 9-section Beginner Lesson Page
    if (activeSection == LearnWorkspaceSection.LEARN && activeTopic != null && activeSubtopic != null) {
        BackHandler(onBack = onCloseSubtopic)
        SubtopicDetailPage(
            topic = activeTopic,
            subtopic = activeSubtopic,
            siblings = activeTopicSubtopics,
            masterySnapshot = uiState.subtopicMasteryById[activeSubtopic.id],
            onBack = onCloseSubtopic,
            onToggleCompleted = { onToggleSubtopicCompleted(activeSubtopic) },
            onToggleBookmark = { onToggleSubtopicBookmark(activeSubtopic) },
            onToggleRevisionDue = { onToggleSubtopicRevisionDue(activeSubtopic) },
            onToggleWeak = { onToggleSubtopicWeak(activeSubtopic) },
            onSaveNotes = { notes -> onSaveSubtopicNotes(activeSubtopic.id, notes) },
            onNavigateSibling = onSelectSubtopic,
            onOpenAiTeacher = { onOpenAiTeacher(activeSubtopic.id) },
            onOpenMasteryAction = { step -> onOpenAiTeacherAction(activeSubtopic.id, step) },
            modifier = modifier
        )
        return
    }

    // Level 3a: Topic Detail Page with all subtopics, bookmarks & checkboxes
    if (activeSection == LearnWorkspaceSection.LEARN && activeTopic != null) {
        BackHandler(onBack = onCloseTopic)
        TopicDetailPage(
            topic = activeTopic,
            subtopics = activeTopicSubtopics,
            topicMastery = uiState.topicMasteryById[activeTopic.id],
            subtopicMasteryById = uiState.subtopicMasteryById,
            onBack = onCloseTopic,
            onToggleWholeTopic = { onToggleWholeTopicCompleted(activeTopic) },
            onToggleTopicWeak = { onToggleTopicWeak(activeTopic.id, !activeTopic.isWeak) },
            onToggleTopicRevision = { onToggleTopicRevision(activeTopic.id, !activeTopic.needsRevision) },
            onToggleSubtopicCompleted = onToggleSubtopicCompleted,
            onToggleSubtopicBookmark = onToggleSubtopicBookmark,
            onOpenSubtopic = onSelectSubtopic,
            onPracticeSubject = { onPracticeSubject(activeTopic.subject) },
            onOpenAiTeacherAction = onOpenAiTeacherAction,
            modifier = modifier
        )
        return
    }

    // Level 2: Selected Subject -> Full Topic List with checkboxes
    if (activeSection == LearnWorkspaceSection.LEARN && selectedSubject != null) {
        BackHandler { onSelectSubject(null) }
        SubjectTopicsPage(
            subjectName = selectedSubject,
            uiState = uiState,
            onBack = { onSelectSubject(null) },
            onSelectTopic = onSelectTopic,
            onToggleWholeTopicCompleted = onToggleWholeTopicCompleted,
            onOpenAiTeacherAction = onOpenAiTeacherAction,
            modifier = modifier
        )
        return
    }

    // Level 1: Workspace Hub with 4 dedicated sections (Learn · Formula Book · Notes · Revision)
    Column(modifier = modifier.fillMaxSize()) {
        LearnWorkspaceSwitcherBar(
            activeSection = activeSection,
            bookmarkedAndNotesCount = uiState.allSubtopics.count { it.isBookmarked || it.personalNotes.isNotBlank() },
            revisionDueCount = uiState.overallMastery.revisionDueCount,
            onSelectSection = onSelectSection
        )
        HorizontalDivider(thickness = 1.dp, color = BhelTheme.extendedColors.cardBorder)

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            when (activeSection) {
                LearnWorkspaceSection.PATHWAY -> LearningPathwayScreen(
                    pathway = uiState.electricalPathway,
                    onOpenSubtopicLesson = { subId ->
                        val sub = uiState.allSubtopics.firstOrNull { it.id == subId }
                        if (sub != null) {
                            onSelectTopic(sub.topicId)
                            onSelectSubtopic(sub.id)
                        }
                    },
                    onToggleSubtopicCompleted = onToggleSubtopicCompleted,
                    onOpenAiTeacherAction = onOpenAiTeacherAction,
                    onOpenFormulaBook = { onSelectSection(LearnWorkspaceSection.FORMULA_BOOK) },
                    onPracticeElectrical = { onPracticeSubject(BhelSubjects.ELECTRICAL_ENGINEERING) }
                )

                LearnWorkspaceSection.LEARN -> LearnSubjectsOverviewContent(
                    uiState = uiState,
                    onSelectSubject = onSelectSubject,
                    onSelectTopic = onSelectTopic,
                    onSelectSubtopic = onSelectSubtopic,
                    onToggleSubtopicCompleted = onToggleSubtopicCompleted,
                    onToggleSubtopicBookmark = onToggleSubtopicBookmark,
                    onOpenAiTeacher = { onOpenAiTeacher(null) },
                    onOpenAiTeacherAction = onOpenAiTeacherAction,
                    onOpenPathway = { onSelectSection(LearnWorkspaceSection.PATHWAY) }
                )

                LearnWorkspaceSection.FORMULA_BOOK -> FormulaBookSection(
                    onOpenTopic = onSelectTopic
                )

                LearnWorkspaceSection.NOTES -> NotesAndBookmarksSection(
                    uiState = uiState,
                    onOpenSubtopic = onSelectSubtopic,
                    onToggleBookmark = onToggleSubtopicBookmark,
                    onSwitchToLearn = { onSelectSection(LearnWorkspaceSection.LEARN) }
                )

                LearnWorkspaceSection.REVISION -> RevisionHubSection(
                    uiState = uiState,
                    onOpenSubtopic = onSelectSubtopic,
                    onMarkSubtopicRevised = onMarkSubtopicRevised,
                    onPracticeSubject = onPracticeSubject
                )
            }
        }
    }
}

@Composable
private fun LearnWorkspaceSwitcherBar(
    activeSection: LearnWorkspaceSection,
    bookmarkedAndNotesCount: Int,
    revisionDueCount: Int,
    onSelectSection: (LearnWorkspaceSection) -> Unit
) {
    val ext = BhelTheme.extendedColors
    Surface(
        color = MaterialTheme.colorScheme.surface,
        modifier = Modifier.fillMaxWidth()
    ) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(LearnWorkspaceSection.entries) { section ->
                val selected = section == activeSection
                val icon = when (section) {
                    LearnWorkspaceSection.PATHWAY -> Icons.Filled.Timeline
                    LearnWorkspaceSection.LEARN -> Icons.Filled.MenuBook
                    LearnWorkspaceSection.FORMULA_BOOK -> Icons.Filled.Functions
                    LearnWorkspaceSection.NOTES -> Icons.Filled.EditNote
                    LearnWorkspaceSection.REVISION -> Icons.Filled.Flag
                }
                val badgeSuffix = when (section) {
                    LearnWorkspaceSection.PATHWAY -> " (11)"
                    LearnWorkspaceSection.NOTES -> if (bookmarkedAndNotesCount > 0) " ($bookmarkedAndNotesCount)" else ""
                    LearnWorkspaceSection.REVISION -> if (revisionDueCount > 0) " ($revisionDueCount)" else ""
                    else -> ""
                }
                Surface(
                    onClick = { onSelectSection(section) },
                    shape = RoundedCornerShape(12.dp),
                    color = if (selected) ext.tealSurface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (selected) ext.tealAccent else ext.cardBorder
                    ),
                    modifier = Modifier.testTag("learn_workspace_${section.name.lowercase()}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = if (selected) ext.tealAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "${section.label}$badgeSuffix",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) ext.onTealSurface else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LearnSubjectsOverviewContent(
    uiState: BhelUiState,
    onSelectSubject: (String?) -> Unit,
    onSelectTopic: (String) -> Unit,
    onSelectSubtopic: (String) -> Unit,
    onToggleSubtopicCompleted: (SyllabusSubtopicEntity) -> Unit,
    onToggleSubtopicBookmark: (SyllabusSubtopicEntity) -> Unit,
    onOpenAiTeacher: () -> Unit,
    onOpenAiTeacherAction: (String, Int) -> Unit,
    onOpenPathway: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var expandedTopicIds by remember { mutableStateOf(setOf("ee_01_basic_ee")) }
    val ext = BhelTheme.extendedColors

    val eeTopics = remember(uiState.syllabusTopics) {
        uiState.syllabusTopics
            .filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
            .sortedBy { it.topicNumber }
    }
    val nonTechSummaries = remember(uiState.subjectSummaries) {
        uiState.subjectSummaries.filter { !it.isTechnical }
    }
    val nextLessonPair = remember(eeTopics, uiState.subtopicsByTopicId) {
        eeTopics.firstNotNullOfOrNull { topic ->
            val sub = uiState.subtopicsByTopicId[topic.id].orEmpty()
                .sortedBy { it.sortOrder }
                .firstOrNull { !it.isCompleted }
            if (sub != null) topic to sub else null
        } ?: eeTopics.firstOrNull()?.let { topic ->
            uiState.subtopicsByTopicId[topic.id].orEmpty().firstOrNull()?.let { topic to it }
        }
    }

    val matchingSubtopics = remember(uiState.allSubtopics, searchQuery) {
        if (searchQuery.isBlank()) {
            emptyList()
        } else {
            uiState.allSubtopics.filter { sub ->
                sub.title.contains(searchQuery, ignoreCase = true) ||
                    sub.subject.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 680.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. Calm 1-Tap "Open Your Next Lesson" Card right at the top
        if (nextLessonPair != null) {
            item(key = "learn_next_lesson_hero") {
                val (topic, sub) = nextLessonPair
                BhelCard(
                    containerColor = ext.tealSurface.copy(alpha = 0.72f),
                    borderColor = ext.tealAccent
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        MetricPillBadge(
                            label = "UP NEXT · MODULE ${topic.topicNumber}",
                            containerColor = ext.tealAccent,
                            contentColor = androidx.compose.ui.graphics.Color.White
                        )
                        Text(
                            text = "${uiState.completedSubtopicsCount}/${uiState.totalSubtopicsCount} done",
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = ext.onTealSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = sub.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = topic.title,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = {
                            onSelectTopic(topic.id)
                            onSelectSubtopic(sub.id)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("learn_open_next_lesson_button")
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Open Lesson Now")
                    }
                }
            }
        }

        // 2. Simple Search Bar
        item(key = "learn_search_field") {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search any lesson (e.g., Ohm, Transformer, 8085)…") },
                leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("learn_search_input")
            )
        }

        if (searchQuery.isNotBlank()) {
            item(key = "filtered_subtopics_header") {
                SectionHeader(
                    title = "Matching Lessons",
                    subtitle = "${matchingSubtopics.size} lessons found · Tap any lesson to open"
                )
            }

            items(matchingSubtopics, key = { "search_${it.id}" }) { sub ->
                val parentTopic = uiState.syllabusTopics.firstOrNull { it.id == sub.topicId }
                val snap = uiState.subtopicMasteryById[sub.id]
                SubtopicChecklistRow(
                    subtopic = sub,
                    subtitle = "${sub.subject} · ${parentTopic?.title.orEmpty()}",
                    masterySnapshot = snap,
                    onRecommendedActionClick = snap?.let { s ->
                        { onOpenAiTeacherAction(s.nextAction.targetSubtopicId, s.nextAction.targetStepNumber) }
                    },
                    onToggleChecked = { onToggleSubtopicCompleted(sub) },
                    onToggleBookmark = { onToggleSubtopicBookmark(sub) },
                    onClickRow = {
                        onSelectTopic(sub.topicId)
                        onSelectSubtopic(sub.id)
                    }
                )
            }
        } else {
            // 3. All 11 Electrical Engineering Modules Directly Visible — Module 1 Expanded by Default!
            item(key = "ee_11_modules_header") {
                SectionHeader(
                    title = "Electrical Engineering — 11 Modules",
                    subtitle = "Tap any module to expand its lessons, then tap a lesson to start studying"
                )
            }

            items(eeTopics, key = { "module_${it.id}" }) { topic ->
                val subs = uiState.subtopicsByTopicId[topic.id].orEmpty().sortedBy { it.sortOrder }
                val doneCount = subs.count { it.isCompleted }
                val isExpanded = topic.id in expandedTopicIds
                val isGoldModule = topic.id == "ee_01_basic_ee"

                BhelCard(
                    borderColor = if (isExpanded) ext.tealAccent.copy(alpha = 0.55f) else ext.cardBorder,
                    modifier = Modifier.testTag("learn_module_card_${topic.id}")
                ) {
                    Surface(
                        onClick = {
                            expandedTopicIds = if (isExpanded) {
                                expandedTopicIds - topic.id
                            } else {
                                expandedTopicIds + topic.id
                            }
                        },
                        color = androidx.compose.ui.graphics.Color.Transparent,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            MetricPillBadge(
                                label = "M${topic.topicNumber}",
                                containerColor = if (isGoldModule) ext.tealAccent else MaterialTheme.colorScheme.primaryContainer,
                                contentColor = if (isGoldModule) androidx.compose.ui.graphics.Color.White else MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = topic.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f, fill = false)
                                    )
                                }
                                Text(
                                    text = buildString {
                                        append("$doneCount / ${subs.size} lessons done")
                                        if (isGoldModule) append(" · 15-Part Gold Standard")
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isGoldModule) ext.tealAccent else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                contentDescription = if (isExpanded) "Collapse lessons" else "Expand lessons",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    if (isExpanded && subs.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        HorizontalDivider(color = ext.cardBorder)
                        Spacer(modifier = Modifier.height(8.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            subs.forEachIndexed { idx, sub ->
                                Surface(
                                    onClick = {
                                        onSelectTopic(topic.id)
                                        onSelectSubtopic(sub.id)
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (sub.isCompleted) {
                                        ext.successSurface.copy(alpha = 0.5f)
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                                    },
                                    border = BorderStroke(1.dp, ext.cardBorder),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("learn_direct_lesson_${sub.id}")
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 10.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "${topic.topicNumber}.${idx + 1}",
                                            fontFamily = MonoFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp,
                                            color = if (sub.isCompleted) ext.success else ext.tealAccent
                                        )
                                        Text(
                                            text = sub.title,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.weight(1f)
                                        )
                                        if (sub.isCompleted) {
                                            Icon(
                                                imageVector = Icons.Filled.CheckCircle,
                                                contentDescription = "Completed",
                                                tint = ext.success,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        } else {
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                                contentDescription = "Open lesson",
                                                tint = ext.tealAccent,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 4. Non-Technical Subjects (Reasoning, English, General Knowledge)
            item(key = "non_tech_subjects_header") {
                SectionHeader(
                    title = "Non-Technical Subjects (50 Marks)",
                    subtitle = "Reasoning (20) · English (20) · General Knowledge (10)"
                )
            }

            items(nonTechSummaries, key = { it.subject }) { summary ->
                MainSubjectCard(
                    summary = summary,
                    onClick = { onSelectSubject(summary.subject) }
                )
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun SyllabusOverviewCard(uiState: BhelUiState) {
    val ext = BhelTheme.extendedColors
    val bookmarkedCount = uiState.allSubtopics.count { it.isBookmarked }
    val mastery = uiState.overallMastery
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
                    text = "${uiState.syllabusTopics.size} topics · ${mastery.masteredCount}/${uiState.totalSubtopicsCount} mastered" +
                        if (mastery.averageRetentionPercent > 0) " · ${mastery.averageRetentionPercent}% retention" else "",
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
        MasteryFiveStatePillRow(
            notStartedCount = mastery.notStartedCount,
            learningCount = mastery.learningCount,
            practisingCount = mastery.practisingCount,
            revisionDueCount = mastery.revisionDueCount,
            masteredCount = mastery.masteredCount
        )
        if (bookmarkedCount > 0) {
            Spacer(modifier = Modifier.height(8.dp))
            MetricPillBadge(
                label = "$bookmarkedCount Saved Lessons",
                containerColor = ext.tealSurface,
                contentColor = ext.onTealSurface,
                icon = Icons.Filled.Bookmark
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
    onOpenAiTeacherAction: (String, Int) -> Unit,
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
    val subjectSubSnaps = remember(allSubjectTopics, uiState.subtopicsByTopicId, uiState.subtopicMasteryById) {
        allSubjectTopics.flatMap { topic ->
            uiState.subtopicsByTopicId[topic.id].orEmpty().mapNotNull { uiState.subtopicMasteryById[it.id] }
        }
    }
    val filteredTopics = remember(allSubjectTopics, uiState.topicMasteryById, statusFilter) {
        allSubjectTopics.filter { topic ->
            val topicState = uiState.topicMasteryById[topic.id]?.state
            when (statusFilter) {
                "Not Started" -> topicState == MasteryState.NOT_STARTED
                "Learning" -> topicState == MasteryState.LEARNING
                "Practising" -> topicState == MasteryState.PRACTISING
                "Revision Due" -> topicState == MasteryState.REVISION_DUE
                "Mastered" -> topicState == MasteryState.MASTERED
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
                        MasteryFiveStatePillRow(
                            notStartedCount = subjectSubSnaps.count { it.state == MasteryState.NOT_STARTED },
                            learningCount = subjectSubSnaps.count { it.state == MasteryState.LEARNING },
                            practisingCount = subjectSubSnaps.count { it.state == MasteryState.PRACTISING },
                            revisionDueCount = subjectSubSnaps.count { it.state == MasteryState.REVISION_DUE },
                            masteredCount = subjectSubSnaps.count { it.state == MasteryState.MASTERED }
                        )
                    }
                }
            }

            item(key = "subject_topic_filters") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf("All", "Not Started", "Learning", "Practising", "Revision Due", "Mastered")) { chip ->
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
                val topicMastery = uiState.topicMasteryById[topic.id]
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
                                if (topicMastery != null) {
                                    MasteryStateBadge(state = topicMastery.state)
                                } else {
                                    StatusBadgePill(status = topic.status)
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = topic.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            val masteredSubs = topicMastery?.masteredCount ?: 0
                            val revDueSubs = topicMastery?.revisionDueCount ?: subs.count { it.needsRevision }
                            val retentionPart = if ((topicMastery?.averageRetentionPercent ?: 0) > 0) {
                                " · ${topicMastery?.averageRetentionPercent}% retention"
                            } else ""
                            Text(
                                text = "$masteredSubs/${subs.size} mastered · $doneSubs/${subs.size} lessons done" +
                                    (if (revDueSubs > 0) " · $revDueSubs rev. due" else "") +
                                    retentionPart,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                LinearMeterBar(
                                    progress = (topicMastery?.masteryPercent ?: topic.progressPercent) / 100f,
                                    height = 6.dp,
                                    activeColor = if (topicMastery?.state == MasteryState.MASTERED) ext.success else ext.tealAccent,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = "${topicMastery?.masteryPercent ?: topic.progressPercent}%",
                                    fontFamily = MonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    topicMastery?.nextAction?.let { nextAction ->
                        Spacer(modifier = Modifier.height(10.dp))
                        NextRecommendedActionStrip(
                            action = nextAction,
                            compact = true,
                            onActionClick = {
                                onOpenAiTeacherAction(
                                    nextAction.targetSubtopicId,
                                    nextAction.targetStepNumber
                                )
                            }
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
