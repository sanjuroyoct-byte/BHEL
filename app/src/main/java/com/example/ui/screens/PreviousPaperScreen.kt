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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WarningAmber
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.data.learning.DiagramType
import com.example.data.learning.QuestionDifficultyLevel
import com.example.data.learning.QuestionFormat
import com.example.data.previouspaper.OfficialPaper2025Repository
import com.example.data.previouspaper.OfficialPaperQuestion
import com.example.data.previouspaper.OfficialPaperSection
import com.example.ui.components.BhelCard
import com.example.ui.components.ElectricalDiagramCard
import com.example.ui.components.FormulaBlock
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MetricPillBadge
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

@Composable
fun PreviousPaperScreen(
    onLaunchOfficial2025Mock: () -> Unit,
    onStudyTopic: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val summary = OfficialPaper2025Repository.analysisSummary

    var searchQuery by remember { mutableStateOf("") }
    var selectedSection by remember { mutableStateOf<OfficialPaperSection?>(null) }
    var selectedTopicId by remember { mutableStateOf<String?>(null) }
    var numericalFilter by remember { mutableStateOf<Boolean?>(null) } // null = All, true = Numerical, false = Theoretical
    var selectedFormat by remember { mutableStateOf<QuestionFormat?>(null) }
    var selectedDifficulty by remember { mutableStateOf<QuestionDifficultyLevel?>(null) }
    var showWeightageBreakdown by remember { mutableStateOf(true) }

    val pickedAnswers = remember { mutableStateMapOf<String, Int>() }
    val revealedSolutions = remember { mutableStateMapOf<String, Boolean>() }

    val filteredQuestions = remember(
        searchQuery,
        selectedSection,
        selectedTopicId,
        numericalFilter,
        selectedFormat,
        selectedDifficulty
    ) {
        OfficialPaper2025Repository.searchAndFilter(
            query = searchQuery,
            section = selectedSection,
            topicId = selectedTopicId,
            numericalOnly = numericalFilter,
            format = selectedFormat,
            difficulty = selectedDifficulty
        )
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
            // 1. Official Paper Benchmark Header + Launch CBT Mock CTA
            item(key = "pyq_header_card") {
                BhelCard(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f),
                    borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        MetricPillBadge(
                            label = "OFFICIAL BENCHMARK PAPER",
                            containerColor = ext.tealSurface,
                            contentColor = ext.onTealSurface,
                            icon = Icons.Filled.Verified
                        )
                        Text(
                            text = "${summary.totalQuestions} Qs · ${summary.durationMinutes}m",
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = ext.tealAccent
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = summary.paperTitle,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "${summary.examDate} · ${summary.examShiftAndTime}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        MetricPillBadge(
                            label = "Tech: ${summary.technicalCount}",
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        )
                        MetricPillBadge(
                            label = "Reas: ${summary.reasoningCount}",
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        )
                        MetricPillBadge(
                            label = "GK: ${summary.gkCount}",
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        )
                        MetricPillBadge(
                            label = "Eng: ${summary.englishCount}",
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Original questions, options, and official answer keys preserved verbatim. Detailed faculty solutions, formulas, traps & syllabus tags added. (${summary.flaggedForVerificationCount} PDF-clipped items transparently flagged.)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = onLaunchOfficial2025Mock,
                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("pyq_launch_cbt_mock_button")
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Attempt Full 150Q Paper as Timed CBT Mock")
                    }
                }
            }

            // 2. Observed 2025 Topic Weightage & Format Analysis
            item(key = "pyq_weightage_card") {
                BhelCard {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showWeightageBreakdown = !showWeightageBreakdown }
                            .testTag("pyq_weightage_toggle"),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Analytics,
                                contentDescription = null,
                                tint = ext.tealAccent,
                                modifier = Modifier.size(20.dp)
                            )
                            Column {
                                Text(
                                    text = "2025 Technical Weightage Analysis (100 Qs)",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = "${summary.technicalTheoreticalCount} Conceptual · ${summary.technicalNumericalCount} Numerical · Tap any topic to filter",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Icon(
                            imageVector = if (showWeightageBreakdown) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                            contentDescription = "Toggle weightage breakdown"
                        )
                    }

                    AnimatedVisibility(visible = showWeightageBreakdown) {
                        Column(
                            modifier = Modifier.padding(top = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            summary.technicalTopicDistribution.forEach { stat ->
                                val isPicked = selectedTopicId == stat.topicId
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(
                                            if (isPicked) ext.tealSurface.copy(alpha = 0.7f)
                                            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                                        )
                                        .clickable {
                                            if (isPicked) {
                                                selectedTopicId = null
                                            } else {
                                                selectedSection = OfficialPaperSection.TECHNICAL
                                                selectedTopicId = stat.topicId
                                            }
                                        }
                                        .padding(horizontal = 10.dp, vertical = 8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = stat.topicTitle,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = "${stat.questionCount} Qs" + if (stat.numericalCount > 0) " (${stat.numericalCount} num)" else "",
                                            fontFamily = MonoFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp,
                                            color = ext.tealAccent
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(5.dp))
                                    LinearMeterBar(
                                        progress = (stat.questionCount / 20f).coerceIn(0f, 1f),
                                        height = 5.dp,
                                        activeColor = if (stat.questionCount >= 10) ext.tealAccent else MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 3. Search & Multi-Facet Filter Bar
            item(key = "pyq_search_and_filters") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search Q ID, concept, formula, Kelvin, 8085, BJT…") },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Filled.Close, contentDescription = "Clear search")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("pyq_search_input")
                    )

                    // Section chips
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = selectedSection == null,
                                onClick = {
                                    selectedSection = null
                                    selectedTopicId = null
                                },
                                label = { Text("All (150)") },
                                modifier = Modifier.testTag("pyq_section_all")
                            )
                        }
                        items(OfficialPaperSection.entries) { sec ->
                            FilterChip(
                                selected = selectedSection == sec,
                                onClick = {
                                    selectedSection = sec
                                    if (sec != OfficialPaperSection.TECHNICAL) selectedTopicId = null
                                },
                                label = { Text(sec.shortLabel) },
                                modifier = Modifier.testTag("pyq_section_${sec.name.lowercase()}")
                            )
                        }
                    }

                    // Numerical vs Theoretical + Format + Difficulty chips
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = numericalFilter == true,
                                onClick = { numericalFilter = if (numericalFilter == true) null else true },
                                label = { Text("Numerical Only") }
                            )
                        }
                        item {
                            FilterChip(
                                selected = numericalFilter == false,
                                onClick = { numericalFilter = if (numericalFilter == false) null else false },
                                label = { Text("Theoretical Only") }
                            )
                        }
                        items(
                            listOf(
                                QuestionFormat.MULTIPLE_STATEMENT,
                                QuestionFormat.CORRECT_INCORRECT,
                                QuestionFormat.MATCH_FOLLOWING,
                                QuestionFormat.GRAPH_DIAGRAM
                            )
                        ) { fmt ->
                            FilterChip(
                                selected = selectedFormat == fmt,
                                onClick = { selectedFormat = if (selectedFormat == fmt) null else fmt },
                                label = { Text(fmt.label) }
                            )
                        }
                        items(QuestionDifficultyLevel.entries) { diff ->
                            FilterChip(
                                selected = selectedDifficulty == diff,
                                onClick = { selectedDifficulty = if (selectedDifficulty == diff) null else diff },
                                label = { Text(diff.shortLabel) }
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Showing ${filteredQuestions.size} of ${summary.totalQuestions} official questions",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (selectedSection != null || selectedTopicId != null || numericalFilter != null || selectedFormat != null || selectedDifficulty != null || searchQuery.isNotBlank()) {
                            Text(
                                text = "Reset Filters",
                                style = MaterialTheme.typography.labelLarge,
                                color = ext.tealAccent,
                                modifier = Modifier
                                    .clickable {
                                        searchQuery = ""
                                        selectedSection = null
                                        selectedTopicId = null
                                        numericalFilter = null
                                        selectedFormat = null
                                        selectedDifficulty = null
                                    }
                                    .padding(4.dp)
                            )
                        }
                    }
                }
            }

            // 4. Filtered Official Question Cards
            items(filteredQuestions, key = { it.id }) { q ->
                OfficialPaperQuestionCard(
                    question = q,
                    pickedOption = pickedAnswers[q.id],
                    isSolutionRevealed = revealedSolutions[q.id] == true || pickedAnswers.containsKey(q.id),
                    onPickOption = { opt ->
                        pickedAnswers[q.id] = opt
                        revealedSolutions[q.id] = true
                    },
                    onToggleReveal = {
                        revealedSolutions[q.id] = !(revealedSolutions[q.id] == true)
                    },
                    onStudyTopic = { onStudyTopic(q.topicId) }
                )
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun OfficialPaperQuestionCard(
    question: OfficialPaperQuestion,
    pickedOption: Int?,
    isSolutionRevealed: Boolean,
    onPickOption: (Int) -> Unit,
    onToggleReveal: () -> Unit,
    onStudyTopic: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val letters = listOf("A", "B", "C", "D")

    BhelCard(
        borderColor = if (question.needsVerification) ext.warning.copy(alpha = 0.55f) else ext.cardBorder
    ) {
        // Header metadata badges
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${question.section.shortLabel} · Q.${question.sectionQuestionNumber}",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = ext.tealAccent
            )
            Text(
                text = "ID ${question.officialQuestionId}",
                fontFamily = MonoFontFamily,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            item {
                MetricPillBadge(
                    label = question.subtopicLabel,
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            item {
                MetricPillBadge(
                    label = question.difficultyLevel.shortLabel,
                    containerColor = ext.tealSurface,
                    contentColor = ext.onTealSurface
                )
            }
            item {
                MetricPillBadge(
                    label = if (question.isNumerical) "Numerical" else question.questionFormat.label,
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (question.needsVerification) {
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = ext.warningSurface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Filled.WarningAmber,
                        contentDescription = "Verification notice",
                        tint = ext.warning,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Verification Flag: ${question.verificationNote}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = question.questionText,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        if (question.diagramType != DiagramType.NONE) {
            Spacer(modifier = Modifier.height(10.dp))
            ElectricalDiagramCard(
                diagramType = question.diagramType,
                caption = question.diagramType.caption
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Interactive options
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            question.options.forEachIndexed { idx, optText ->
                val isSelected = pickedOption == idx
                val isOfficialKey = idx == question.officialCorrectIndex

                val bg = when {
                    !isSolutionRevealed -> MaterialTheme.colorScheme.surface
                    isOfficialKey -> ext.successSurface
                    isSelected && !isOfficialKey -> ext.dangerSurface
                    else -> MaterialTheme.colorScheme.surface
                }
                val border = when {
                    !isSolutionRevealed -> ext.cardBorder
                    isOfficialKey -> ext.success
                    isSelected && !isOfficialKey -> ext.danger
                    else -> ext.cardBorder
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = bg,
                    border = BorderStroke(1.dp, border),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onPickOption(idx) }
                        .testTag("pyq_${question.id}_opt_$idx")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = letters.getOrElse(idx) { "${idx + 1}" },
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = when {
                                isSolutionRevealed && isOfficialKey -> ext.success
                                isSolutionRevealed && isSelected && !isOfficialKey -> ext.danger
                                else -> ext.tealAccent
                            }
                        )
                        Text(
                            text = optText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        if (isSolutionRevealed && isOfficialKey) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "Official Answer Key",
                                tint = ext.success,
                                modifier = Modifier.size(18.dp)
                            )
                        }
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
                onClick = onToggleReveal,
                modifier = Modifier.weight(1f)
            ) {
                Text(if (isSolutionRevealed) "Hide Analysis" else "Show Answer & Analysis")
            }
            OutlinedButton(
                onClick = onStudyTopic,
                modifier = Modifier.weight(1f)
            ) {
                Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Study Topic")
            }
        }

        AnimatedVisibility(visible = isSolutionRevealed) {
            Column(
                modifier = Modifier.padding(top = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                HorizontalDivider(color = ext.cardBorder)
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = ext.successSurface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Official Answer Key: Option ${letters.getOrElse(question.officialCorrectIndex) { "" }} — ${question.options.getOrElse(question.officialCorrectIndex) { "" }}",
                        style = MaterialTheme.typography.labelLarge,
                        color = ext.success,
                        modifier = Modifier.padding(10.dp)
                    )
                }

                if (question.formulaRequired.isNotBlank() && question.formulaRequired != "Conceptual / Direct") {
                    FormulaBlock(formula = "Formula Required: ${question.formulaRequired}")
                }

                Text(
                    text = "Detailed Solution",
                    style = MaterialTheme.typography.labelLarge,
                    color = ext.tealAccent
                )
                Text(
                    text = question.detailedSolution,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = "Concept Tested (${question.conceptTested})",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = question.conceptExplanation,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = ext.warningSurface.copy(alpha = 0.65f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Common Exam Trap: ${question.commonTrap}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Prerequisite to Master: ${question.prerequisiteConcept}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
