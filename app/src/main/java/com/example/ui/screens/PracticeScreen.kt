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
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.mutableStateOf
import com.example.data.model.BhelSubjects
import com.example.data.model.PracticeQuestion
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MetricPillBadge
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

@Composable
fun PracticeScreen(
    uiState: BhelUiState,
    selectedSubject: String,
    weakOnly: Boolean,
    onSelectFilter: (String, Boolean) -> Unit,
    onAnswerQuestion: (PracticeQuestion, Int, Int) -> Unit,
    onOpenTopicNotes: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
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

    LaunchedEffect(selectedSubject, weakOnly) {
        if (selectedSubject != BhelSubjects.ELECTRICAL_ENGINEERING || weakOnly) {
            selectedTopicId = null
        }
    }

    val filteredQuestions = remember(uiState.allQuestions, selectedSubject, weakOnly, weakTopicIds, selectedTopicId) {
        when {
            weakOnly || selectedSubject == "Weak Topics" -> {
                uiState.allQuestions.filter { it.topicId in weakTopicIds }
            }
            selectedSubject == "All" -> uiState.allQuestions
            selectedSubject == BhelSubjects.ELECTRICAL_ENGINEERING && selectedTopicId != null -> {
                uiState.allQuestions.filter { it.topicId == selectedTopicId }
            }
            else -> uiState.allQuestions.filter { it.subject == selectedSubject }
        }
    }

    var currentIndex by remember { mutableIntStateOf(0) }
    val sessionAnswers = remember { mutableStateMapOf<String, Int>() }
    var sessionStreak by remember { mutableIntStateOf(0) }

    LaunchedEffect(selectedSubject, weakOnly, selectedTopicId, filteredQuestions.size) {
        currentIndex = 0
    }

    val currentQuestion = filteredQuestions.getOrNull(currentIndex)
    val selectedOption = currentQuestion?.let { sessionAnswers[it.id] }
    var questionShownAtMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }

    LaunchedEffect(currentQuestion?.id) {
        questionShownAtMillis = System.currentTimeMillis()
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
                                text = "Original exam-style practice questions (not official BHEL papers)",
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
