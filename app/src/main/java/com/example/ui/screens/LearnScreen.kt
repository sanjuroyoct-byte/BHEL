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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.SyllabusTopicEntity
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.FormulaBlock
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily
import kotlin.math.roundToInt

@Composable
fun LearnScreen(
    uiState: BhelUiState,
    selectedTopicId: String?,
    onSelectTopic: (String) -> Unit,
    onCloseTopic: () -> Unit,
    onUpdateProgress: (String, Int) -> Unit,
    onToggleWeak: (String, Boolean) -> Unit,
    onToggleRevision: (String, Boolean) -> Unit,
    onPracticeSubject: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeTopic = uiState.syllabusTopics.firstOrNull { it.id == selectedTopicId }

    if (activeTopic != null) {
        BackHandler(onBack = onCloseTopic)
        TopicStudyDetailView(
            topic = activeTopic,
            onBack = onCloseTopic,
            onUpdateProgress = { pct -> onUpdateProgress(activeTopic.id, pct) },
            onToggleWeak = { onToggleWeak(activeTopic.id, !activeTopic.isWeak) },
            onToggleRevision = { onToggleRevision(activeTopic.id, !activeTopic.needsRevision) },
            onPracticeSubject = { onPracticeSubject(activeTopic.subject) },
            modifier = modifier
        )
        return
    }

    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }

    val subjects = remember(uiState.syllabusTopics) {
        listOf("All", "Technical", "Weak / Due") + uiState.syllabusTopics.map { it.subject }.distinct()
    }

    val filteredTopics = remember(uiState.syllabusTopics, searchQuery, selectedFilter) {
        uiState.syllabusTopics.filter { topic ->
            val matchesFilter = when (selectedFilter) {
                "All" -> true
                "Technical" -> topic.isTechnical
                "Weak / Due" -> topic.isWeak || topic.needsRevision
                else -> topic.subject == selectedFilter
            }
            val matchesSearch = searchQuery.isBlank() ||
                topic.title.contains(searchQuery, ignoreCase = true) ||
                topic.subject.contains(searchQuery, ignoreCase = true) ||
                topic.summary.contains(searchQuery, ignoreCase = true)
            matchesFilter && matchesSearch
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
            item(key = "syllabus_banner") {
                SyllabusProgressBanner(uiState = uiState)
            }

            item(key = "search_bar") {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search BHEL ST topics, laws, formulas…") },
                    leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("learn_search_input")
                )
            }

            item(key = "filter_chips") {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(subjects) { chip ->
                        FilterChip(
                            selected = selectedFilter == chip,
                            onClick = { selectedFilter = chip },
                            label = { Text(chip) },
                            modifier = Modifier.testTag("learn_filter_${chip.lowercase().replace(" ", "_")}")
                        )
                    }
                }
            }

            item(key = "topics_section_header") {
                SectionHeader(
                    title = "BHEL ST Electrical Syllabus",
                    subtitle = "${filteredTopics.size} modules · Tap any unit for notes & formulas"
                )
            }

            items(filteredTopics, key = { it.id }) { topic ->
                SyllabusTopicCard(
                    topic = topic,
                    onClick = { onSelectTopic(topic.id) }
                )
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun SyllabusProgressBanner(uiState: BhelUiState) {
    val ext = BhelTheme.extendedColors
    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Technical Syllabus Mastery",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Weighted across core Electrical Engineering units",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = "${uiState.technicalSyllabusPercent}%",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = ext.tealAccent
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        LinearMeterBar(
            progress = uiState.technicalSyllabusPercent / 100f,
            height = 10.dp,
            activeColor = ext.tealAccent
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Overall (incl. Aptitude): ${uiState.overallSyllabusPercent}%",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "${uiState.weakAndRevisionTopics.size} flagged",
                style = MaterialTheme.typography.labelSmall,
                color = ext.warning
            )
        }
    }
}

@Composable
private fun SyllabusTopicCard(
    topic: SyllabusTopicEntity,
    onClick: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    BhelCard(
        onClick = onClick,
        modifier = Modifier.testTag("syllabus_topic_card_${topic.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MetricPillBadge(
                label = topic.subject,
                containerColor = if (topic.isTechnical) MaterialTheme.colorScheme.primaryContainer else ext.tealSurface,
                contentColor = if (topic.isTechnical) MaterialTheme.colorScheme.onPrimaryContainer else ext.onTealSurface
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (topic.isWeak) {
                    MetricPillBadge(
                        label = "Weak",
                        containerColor = ext.dangerSurface,
                        contentColor = ext.danger
                    )
                } else if (topic.needsRevision) {
                    MetricPillBadge(
                        label = "Revise",
                        containerColor = ext.warningSurface,
                        contentColor = ext.warning
                    )
                }
                Text(
                    text = "~${topic.weightagePercent}% wt",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = topic.title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = topic.summary,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 2
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            LinearMeterBar(
                progress = topic.progressPercent / 100f,
                height = 7.dp,
                activeColor = if (topic.progressPercent >= 100) ext.success else ext.tealAccent,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "${topic.progressPercent}%",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = if (topic.progressPercent >= 100) ext.success else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun TopicStudyDetailView(
    topic: SyllabusTopicEntity,
    onBack: () -> Unit,
    onUpdateProgress: (Int) -> Unit,
    onToggleWeak: () -> Unit,
    onToggleRevision: () -> Unit,
    onPracticeSubject: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    var sliderValue by remember(topic.id, topic.progressPercent) {
        mutableFloatStateOf(topic.progressPercent.toFloat())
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "detail_top") {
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
                            contentDescription = "Back to syllabus"
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = topic.subject,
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

            item(key = "progress_control_card") {
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Module Mastery Progress",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "${sliderValue.roundToInt()}%",
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = ext.tealAccent
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Slider(
                        value = sliderValue,
                        onValueChange = { sliderValue = it },
                        onValueChangeFinished = { onUpdateProgress(sliderValue.roundToInt()) },
                        valueRange = 0f..100f,
                        steps = 3,
                        colors = SliderDefaults.colors(
                            thumbColor = ext.tealAccent,
                            activeTrackColor = ext.tealAccent
                        ),
                        modifier = Modifier.testTag("topic_progress_slider")
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onToggleWeak,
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
                            Text(if (topic.isWeak) "Marked Weak" else "Flag Weak")
                        }
                        OutlinedButton(
                            onClick = onToggleRevision,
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
                            Text(if (topic.needsRevision) "Rev. Due" else "Add Revision")
                        }
                    }
                }
            }

            item(key = "overview_card") {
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
                            text = "Exam Scope & High-Yield Concepts",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = topic.summary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        topic.keyConcepts.forEachIndexed { idx, concept ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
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
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            item(key = "formulas_card") {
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
                            text = "Key Formulas & Relations",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        topic.formulas.forEach { formula ->
                            FormulaBlock(formula = formula)
                        }
                    }
                }
            }

            item(key = "detail_actions") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            sliderValue = 100f
                            onUpdateProgress(100)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("mark_topic_mastered_button")
                    ) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Mark 100%")
                    }
                    OutlinedButton(
                        onClick = onPracticeSubject,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("topic_practice_now_button")
                    ) {
                        Icon(Icons.Outlined.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Practice MCQs")
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
