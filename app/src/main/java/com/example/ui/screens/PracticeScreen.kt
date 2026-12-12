package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BhelSubjects
import com.example.data.model.CurrentAffairsEntity
import com.example.data.model.PracticeQuestion
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MetricPillBadge
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

enum class PracticeWorkspaceMode(val label: String) {
    PRACTICE_BANK("Practice Bank"),
    OFFICIAL_PAPER_2025("2025 Paper (150)"),
    CURRENT_AFFAIRS("Current Affairs")
}

@Composable
fun PracticeScreen(
    uiState: BhelUiState,
    selectedSubject: String,
    weakOnly: Boolean,
    activeMode: PracticeWorkspaceMode = PracticeWorkspaceMode.PRACTICE_BANK,
    onSelectMode: (PracticeWorkspaceMode) -> Unit = {},
    onSelectFilter: (String, Boolean) -> Unit,
    onAnswerQuestion: (PracticeQuestion, Int, Int) -> Unit,
    onOpenTopicNotes: (String) -> Unit,
    onLaunchOfficial2025Mock: () -> Unit = {},
    onSaveCurrentAffair: (String, String, String, String, String) -> Unit = { _, _, _, _, _ -> },
    onDeleteCurrentAffair: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors

    Column(modifier = modifier.fillMaxSize()) {
        // Mode switcher: Practice Bank | 2025 Official Paper (150) | Current Affairs
        Surface(
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                PracticeWorkspaceMode.entries.forEach { mode ->
                    val selected = mode == activeMode
                    val icon = when (mode) {
                        PracticeWorkspaceMode.PRACTICE_BANK -> Icons.Filled.Quiz
                        PracticeWorkspaceMode.OFFICIAL_PAPER_2025 -> Icons.Filled.Verified
                        PracticeWorkspaceMode.CURRENT_AFFAIRS -> Icons.Filled.Newspaper
                    }
                    Surface(
                        onClick = { onSelectMode(mode) },
                        shape = RoundedCornerShape(10.dp),
                        color = if (selected) ext.tealSurface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, if (selected) ext.tealAccent else ext.cardBorder),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("practice_mode_${mode.name.lowercase()}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 9.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = if (selected) ext.tealAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = mode.label,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                color = if (selected) ext.onTealSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
        HorizontalDivider(thickness = 1.dp, color = ext.cardBorder)

        when (activeMode) {
            PracticeWorkspaceMode.OFFICIAL_PAPER_2025 -> {
                PreviousPaperScreen(
                    onLaunchOfficial2025Mock = onLaunchOfficial2025Mock,
                    onStudyTopic = onOpenTopicNotes,
                    modifier = Modifier.weight(1f)
                )
                return@Column
            }
            PracticeWorkspaceMode.CURRENT_AFFAIRS -> {
                CurrentAffairsPanel(
                    entries = uiState.currentAffairs,
                    onSaveNote = onSaveCurrentAffair,
                    onDeleteNote = onDeleteCurrentAffair,
                    modifier = Modifier.weight(1f)
                )
                return@Column
            }
            PracticeWorkspaceMode.PRACTICE_BANK -> Unit
        }

        val weakTopicIds = remember(uiState.weakAndRevisionTopics) {
            uiState.weakAndRevisionTopics.map { it.id }.toSet()
        }

        val subjects = remember(uiState.allQuestions) {
            listOf("All", "Weak Topics") + uiState.allQuestions.map { it.subject }.distinct()
        }

        val eeTopics = remember(uiState.syllabusTopics) {
            uiState.syllabusTopics.filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
        }
        var selectedTopicId by remember { mutableStateOf<String?>(null) }
        var selectedDifficulty by remember { mutableStateOf("All") }

        LaunchedEffect(selectedSubject, weakOnly) {
            if (selectedSubject != BhelSubjects.ELECTRICAL_ENGINEERING || weakOnly) {
                selectedTopicId = null
            }
        }

        val filteredQuestions = remember(
            uiState.allQuestions,
            selectedSubject,
            weakOnly,
            weakTopicIds,
            selectedTopicId,
            selectedDifficulty
        ) {
            val base = when {
                weakOnly || selectedSubject == "Weak Topics" -> {
                    uiState.allQuestions.filter { it.topicId in weakTopicIds }
                }
                selectedSubject == "All" -> uiState.allQuestions
                selectedSubject == BhelSubjects.ELECTRICAL_ENGINEERING && selectedTopicId != null -> {
                    uiState.allQuestions.filter { it.topicId == selectedTopicId }
                }
                else -> uiState.allQuestions.filter { it.subject == selectedSubject }
            }
            if (selectedDifficulty == "All") {
                base
            } else {
                base.filter { it.difficulty.equals(selectedDifficulty, ignoreCase = true) }
            }
        }

        var currentIndex by remember { mutableIntStateOf(0) }
        val sessionAnswers = remember { mutableStateMapOf<String, Int>() }
        var sessionStreak by remember { mutableIntStateOf(0) }

        LaunchedEffect(selectedSubject, weakOnly, selectedTopicId, selectedDifficulty, filteredQuestions.size) {
            currentIndex = 0
        }

        val currentQuestion = filteredQuestions.getOrNull(currentIndex)
        val selectedOption = currentQuestion?.let { sessionAnswers[it.id] }
        var questionShownAtMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }

        LaunchedEffect(currentQuestion?.id) {
            questionShownAtMillis = System.currentTimeMillis()
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
            item(key = "practice_stats") {
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Exam-Style Practice Drill",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "${uiState.totalPracticeSolved}/${uiState.allQuestions.size} practice questions solved · ${uiState.practiceAccuracyPercent}% accuracy",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Today: ${uiState.todayQuestionsSolvedCount}/${uiState.preferences.dailyQuestionTarget} daily Q target · Original practice bank (switch tab for 11 Apr 2025 Official Paper)",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        MetricPillBadge(
                            label = "Streak $sessionStreak",
                            containerColor = ext.tealSurface,
                            contentColor = ext.onTealSurface,
                            icon = Icons.Outlined.Bolt
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    val bankProgress = if (uiState.allQuestions.isNotEmpty()) {
                        uiState.totalPracticeSolved.toFloat() / uiState.allQuestions.size.toFloat()
                    } else 0f
                    LinearMeterBar(progress = bankProgress, activeColor = ext.tealAccent)
                }
            }

            item(key = "practice_filters") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(subjects) { item ->
                            val isSelected = (weakOnly && item == "Weak Topics") ||
                                (!weakOnly && selectedSubject == item)
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    if (item == "Weak Topics") {
                                        onSelectFilter("All", true)
                                    } else {
                                        onSelectFilter(item, false)
                                    }
                                },
                                label = { Text(shortSubjectLabel(item)) },
                                modifier = Modifier.testTag("practice_chip_${item.lowercase().replace(" ", "_")}")
                            )
                        }
                    }

                    if (!weakOnly && selectedSubject == BhelSubjects.ELECTRICAL_ENGINEERING && eeTopics.isNotEmpty()) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            item {
                                FilterChip(
                                    selected = selectedTopicId == null,
                                    onClick = { selectedTopicId = null },
                                    label = { Text("All 11 EE Topics") }
                                )
                            }
                            items(eeTopics, key = { it.id }) { topic ->
                                FilterChip(
                                    selected = selectedTopicId == topic.id,
                                    onClick = { selectedTopicId = topic.id },
                                    label = { Text(topic.title) },
                                    modifier = Modifier.testTag("practice_topic_${topic.id}")
                                )
                            }
                        }
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(listOf("All", "Easy", "Moderate", "Hard")) { diff ->
                            FilterChip(
                                selected = selectedDifficulty == diff,
                                onClick = { selectedDifficulty = diff },
                                label = { Text(if (diff == "All") "All Levels" else diff) },
                                modifier = Modifier.testTag("practice_diff_${diff.lowercase()}")
                            )
                        }
                    }
                }
            }

            if (filteredQuestions.isEmpty()) {
                item(key = "practice_empty_state") {
                    BhelCard {
                        Text(
                            text = if (weakOnly || selectedSubject == "Weak Topics") {
                                "No Weak or Revision-Due Topics Yet"
                            } else {
                                "No Questions Match This Filter"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (weakOnly || selectedSubject == "Weak Topics") {
                                "Topics where you answer incorrectly or flag for revision will automatically appear here for targeted practice."
                            } else {
                                "Switch back to All Questions to continue your exam-style practice drill."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { onSelectFilter("All", false) },
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("practice_empty_show_all_button")
                        ) {
                            Text("Practice All Questions")
                        }
                    }
                }
            } else if (currentQuestion != null) {
                item(key = "question_${currentQuestion.id}") {
                    BhelCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "PRACTICE Q${currentIndex + 1} / ${filteredQuestions.size}",
                                style = MaterialTheme.typography.labelSmall,
                                color = ext.tealAccent,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                MetricPillBadge(
                                    label = shortSubjectLabel(currentQuestion.subject),
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                MetricPillBadge(
                                    label = currentQuestion.difficulty,
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = currentQuestion.question,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontSize = 16.sp,
                                lineHeight = 24.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            currentQuestion.options.forEachIndexed { idx, optionText ->
                                val isAnswered = selectedOption != null
                                val isChosen = selectedOption == idx
                                val isCorrectOption = idx == currentQuestion.correctIndex

                                val borderColor = when {
                                    isAnswered && isCorrectOption -> ext.success
                                    isAnswered && isChosen && !isCorrectOption -> ext.danger
                                    else -> ext.cardBorder
                                }
                                val bgColor = when {
                                    isAnswered && isCorrectOption -> ext.successSurface
                                    isAnswered && isChosen && !isCorrectOption -> ext.dangerSurface
                                    else -> MaterialTheme.colorScheme.surface
                                }
                                val letterBg = when {
                                    isAnswered && isCorrectOption -> ext.success
                                    isAnswered && isChosen && !isCorrectOption -> ext.danger
                                    else -> MaterialTheme.colorScheme.surfaceVariant
                                }
                                val letterColor = when {
                                    isAnswered && (isCorrectOption || isChosen) -> MaterialTheme.colorScheme.onPrimary
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                }

                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable(enabled = !isAnswered) {
                                            val elapsedSec = ((System.currentTimeMillis() - questionShownAtMillis) / 1000L)
                                                .toInt()
                                                .coerceIn(1, 600)
                                            sessionAnswers[currentQuestion.id] = idx
                                            if (idx == currentQuestion.correctIndex) {
                                                sessionStreak++
                                            } else {
                                                sessionStreak = 0
                                            }
                                            onAnswerQuestion(currentQuestion, idx, elapsedSec)
                                        }
                                        .testTag("practice_option_$idx"),
                                    shape = RoundedCornerShape(14.dp),
                                    color = bgColor,
                                    border = BorderStroke(1.2.dp, borderColor)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 14.dp, vertical = 14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(28.dp)
                                                .clip(CircleShape)
                                                .background(letterBg),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = ('A' + idx).toString(),
                                                fontFamily = MonoFontFamily,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp,
                                                color = letterColor
                                            )
                                        }
                                        Text(
                                            text = optionText,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.weight(1f)
                                        )
                                        if (isAnswered && isCorrectOption) {
                                            Icon(
                                                imageVector = Icons.Filled.CheckCircle,
                                                contentDescription = "Correct option",
                                                tint = ext.success,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        } else if (isAnswered && isChosen) {
                                            Icon(
                                                imageVector = Icons.Filled.Cancel,
                                                contentDescription = "Incorrect option",
                                                tint = ext.danger,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        AnimatedVisibility(visible = selectedOption != null) {
                            Column {
                                Spacer(modifier = Modifier.height(16.dp))
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = ext.formulaSurface,
                                    border = BorderStroke(1.dp, ext.cardBorder),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.Lightbulb,
                                                contentDescription = null,
                                                tint = ext.tealAccent,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Text(
                                                text = if (selectedOption == currentQuestion.correctIndex) {
                                                    "Correct! Concept Explanation"
                                                } else {
                                                    "Incorrect · Flagged for Revision"
                                                },
                                                style = MaterialTheme.typography.titleSmall,
                                                color = if (selectedOption == currentQuestion.correctIndex) ext.success else ext.warning
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = currentQuestion.explanation,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                        OutlinedButton(
                                            onClick = { onOpenTopicNotes(currentQuestion.topicId) },
                                            modifier = Modifier.testTag("practice_open_notes_button")
                                        ) {
                                            Icon(
                                                imageVector = Icons.Outlined.AutoStories,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text("Review Linked Formula Sheet")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item(key = "practice_nav_row") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { if (currentIndex > 0) currentIndex-- },
                            enabled = currentIndex > 0,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("practice_prev_button")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Previous")
                        }
                        Button(
                            onClick = {
                                if (currentIndex < filteredQuestions.lastIndex) {
                                    currentIndex++
                                } else {
                                    sessionAnswers.clear()
                                    sessionStreak = 0
                                    currentIndex = 0
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("practice_next_button")
                        ) {
                            Text(if (currentIndex < filteredQuestions.lastIndex) "Next Question" else "Restart Set")
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
        }
    }
}

@Composable
private fun CurrentAffairsPanel(
    entries: List<CurrentAffairsEntity>,
    onSaveNote: (String, String, String, String, String) -> Unit,
    onDeleteNote: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    var selectedCategory by remember { mutableStateOf("All") }
    var showAddDialog by remember { mutableStateOf(false) }

    val categories = remember(entries) {
        listOf("All") + entries.map { it.category }.distinct()
    }
    val filtered = remember(entries, selectedCategory) {
        if (selectedCategory == "All") entries else entries.filter { it.category == selectedCategory }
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
            item(key = "ca_header") {
                BhelCard(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Dated Current Affairs & BHEL GK Vault",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "GK contributes 10 questions (Energy/PSU/BHEL updates, National Events, Polity, Awards). Every note is explicitly dated — add fresh 2026–2027 updates anytime.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = { showAddDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("add_current_affair_button")
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Add Dated Current Affairs Note")
                    }
                }
            }

            item(key = "ca_categories") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(categories) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat) }
                        )
                    }
                }
            }

            items(filtered, key = { "ca_${it.id}" }) { note ->
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            MetricPillBadge(
                                label = note.category,
                                containerColor = ext.tealSurface,
                                contentColor = ext.onTealSurface
                            )
                            MetricPillBadge(
                                label = note.dateLabel,
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (note.isUserAdded) {
                            IconButton(
                                onClick = { onDeleteNote(note.id) },
                                modifier = Modifier.size(36.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.DeleteOutline,
                                    contentDescription = "Delete note",
                                    tint = ext.danger,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = note.headline,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = note.summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }

    if (showAddDialog) {
        var title by remember { mutableStateOf("") }
        var summary by remember { mutableStateOf("") }
        var category by remember { mutableStateOf("Energy & PSU") }
        var dateLabel by remember { mutableStateOf("2026") }
        var sourceTag by remember { mutableStateOf("PIB / Official Press Release") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Add Dated Current Affairs Note") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Headline") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = summary,
                        onValueChange = { summary = it },
                        label = { Text("Exam Fact / Key Detail") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = dateLabel,
                        onValueChange = { dateLabel = it },
                        label = { Text("Date / Period (e.g. Oct 2026)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = sourceTag,
                        onValueChange = { sourceTag = it },
                        label = { Text("Source (e.g. PIB / BHEL / RBI)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(listOf("Energy & PSU", "National", "Polity & Schemes", "Science & Tech", "Sports & Awards")) { cat ->
                            FilterChip(
                                selected = category == cat,
                                onClick = { category = cat },
                                label = { Text(cat) }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onSaveNote(title, summary, category, dateLabel, sourceTag)
                        showAddDialog = false
                    },
                    enabled = title.isNotBlank() && summary.isNotBlank()
                ) {
                    Text("Save Note")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) { Text("Cancel") }
            }
        )
    }
}
