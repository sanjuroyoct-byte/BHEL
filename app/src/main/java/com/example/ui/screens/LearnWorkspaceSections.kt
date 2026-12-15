package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.WarningAmber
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.learning.EasyExamNotesRepository
import com.example.data.learning.LearningContentEngine
import com.example.data.model.BhelSubjects
import com.example.data.model.SyllabusSubtopicEntity
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.FormulaBlock
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

@Composable
fun FormulaBookSection(
    onOpenTopic: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val allEntries = remember { LearningContentEngine.getAllFormulaBookEntries() }
    var search by remember { mutableStateOf("") }
    var selectedSubject by remember { mutableStateOf("All") }

    val subjectChips = remember {
        listOf("All") + BhelSubjects.orderedMainSubjects
    }

    val filtered = remember(allEntries, search, selectedSubject) {
        allEntries.filter { entry ->
            val matchSubj = selectedSubject == "All" || entry.subject == selectedSubject
            val matchQuery = search.isBlank() ||
                entry.topicTitle.contains(search, ignoreCase = true) ||
                entry.formula.title.contains(search, ignoreCase = true) ||
                entry.formula.expression.contains(search, ignoreCase = true) ||
                entry.formula.symbolsAndUnits.contains(search, ignoreCase = true)
            matchSubj && matchQuery
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 680.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "formula_header_card") {
            BhelCard {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Functions,
                        contentDescription = null,
                        tint = ext.tealAccent,
                        modifier = Modifier.size(24.dp)
                    )
                    Column {
                        Text(
                            text = "BHEL ST Formula Book",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "${allEntries.size} essential formulae with symbols & SI units across all 4 subjects",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        if (search.isBlank() && (selectedSubject == "All" || selectedSubject == BhelSubjects.ELECTRICAL_ENGINEERING)) {
            item(key = "master_formula_sheet_daily") {
                MasterFormulaSheetCard(rows = EasyExamNotesRepository.masterFormulaSheet)
            }
            item(key = "exam_day_strategy_and_plan") {
                BhelCard(
                    containerColor = ext.tealSurface.copy(alpha = 0.42f),
                    borderColor = ext.tealAccent.copy(alpha = 0.32f)
                ) {
                    Text(
                        text = "How to Study (30-Day Plan) & Exam Day Strategy",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    EasyExamNotesRepository.thirtyDayPlan.forEach { step ->
                        Text(
                            text = "• $step",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Priority Order (Highest Marks per Hour)",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    EasyExamNotesRepository.topicPriorityGuide.forEach { tip ->
                        Text(
                            text = "• ${tip.lead}: ${tip.text}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Exam Day Tips",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    EasyExamNotesRepository.examDayStrategy.forEach { tip ->
                        Text(
                            text = "• $tip",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                    }
                }
            }
        }

        item(key = "formula_search") {
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                placeholder = { Text("Search formula, symbol, or unit (e.g., Slip, Sag, 8085, Ohm)…") },
                leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("formula_book_search")
            )
        }

        item(key = "formula_subject_chips") {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(subjectChips) { chip ->
                    val shortLabel = when (chip) {
                        BhelSubjects.ELECTRICAL_ENGINEERING -> "Electrical Engg"
                        BhelSubjects.REASONING -> "Reasoning"
                        BhelSubjects.ENGLISH -> "English"
                        BhelSubjects.GENERAL_KNOWLEDGE -> "General Knowledge"
                        else -> "All"
                    }
                    FilterChip(
                        selected = selectedSubject == chip,
                        onClick = { selectedSubject = chip },
                        label = { Text(shortLabel) }
                    )
                }
            }
        }

        items(filtered, key = { it.id }) { entry ->
            BhelCard(
                onClick = { onOpenTopic(entry.topicId) },
                modifier = Modifier.testTag("formula_card_${entry.id}")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MetricPillBadge(
                        label = entry.topicTitle,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Open topic",
                        tint = ext.tealAccent,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = entry.formula.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                FormulaBlock(formula = entry.formula.expression)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Symbols & Units: ${entry.formula.symbolsAndUnits}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
fun NotesAndBookmarksSection(
    uiState: BhelUiState,
    onOpenSubtopic: (String) -> Unit,
    onToggleBookmark: (SyllabusSubtopicEntity) -> Unit,
    onSwitchToLearn: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    var filter by remember { mutableStateOf("All") }

    val bookmarked = remember(uiState.allSubtopics) {
        uiState.allSubtopics.filter { it.isBookmarked }
    }
    val withNotes = remember(uiState.allSubtopics) {
        uiState.allSubtopics.filter { it.personalNotes.isNotBlank() }
    }

    val displayed = remember(uiState.allSubtopics, filter) {
        when (filter) {
            "Bookmarked" -> uiState.allSubtopics.filter { it.isBookmarked }
            "My Notes" -> uiState.allSubtopics.filter { it.personalNotes.isNotBlank() }
            else -> uiState.allSubtopics.filter { it.isBookmarked || it.personalNotes.isNotBlank() }
        }.sortedByDescending { it.lastUpdatedMillis }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 680.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "notes_summary") {
            BhelCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Bookmarked Lessons & Personal Notes",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${bookmarked.size} bookmarked · ${withNotes.size} lessons with saved notes",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = Icons.Filled.EditNote,
                        contentDescription = null,
                        tint = ext.tealAccent,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        }

        item(key = "notes_filter_row") {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("All", "Bookmarked", "My Notes").forEach { chip ->
                    FilterChip(
                        selected = filter == chip,
                        onClick = { filter = chip },
                        label = { Text(chip) },
                        modifier = Modifier.testTag("notes_filter_${chip.lowercase().replace(" ", "_")}")
                    )
                }
            }
        }

        if (displayed.isEmpty()) {
            item(key = "notes_empty") {
                BhelCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Filled.BookmarkBorder,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(36.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "No bookmarks or saved notes yet",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Open any syllabus subtopic lesson to tap Bookmark or jot down your own quick revision shortcuts.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = onSwitchToLearn,
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent)
                        ) {
                            Text("Browse Lessons")
                        }
                    }
                }
            }
        } else {
            items(displayed, key = { "note_${it.id}" }) { sub ->
                val parentTitle = uiState.syllabusTopics.firstOrNull { it.id == sub.topicId }?.title.orEmpty()
                BhelCard(
                    onClick = { onOpenSubtopic(sub.id) },
                    modifier = Modifier.testTag("saved_note_card_${sub.id}")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${sub.subject} · $parentTitle",
                                style = MaterialTheme.typography.labelSmall,
                                color = ext.tealAccent
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = sub.title,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        IconButton(onClick = { onToggleBookmark(sub) }) {
                            Icon(
                                imageVector = if (sub.isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                contentDescription = if (sub.isBookmarked) "Remove bookmark" else "Bookmark lesson",
                                tint = if (sub.isBookmarked) ext.tealAccent else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    if (sub.personalNotes.isNotBlank()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = sub.personalNotes,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    StatusBadgePill(status = sub.status)
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
fun RevisionHubSection(
    uiState: BhelUiState,
    onOpenSubtopic: (String) -> Unit,
    onMarkSubtopicRevised: (SyllabusSubtopicEntity) -> Unit,
    onPracticeSubject: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val dueSubtopics = remember(uiState.allSubtopics) {
        uiState.allSubtopics.filter { it.needsRevision || it.isWeak }
            .sortedWith(compareByDescending<SyllabusSubtopicEntity> { it.isWeak }.thenBy { it.subject })
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 680.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "revision_banner") {
            BhelCard(
                containerColor = ext.warningSurface,
                borderColor = ext.warning.copy(alpha = 0.35f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Rapid Revision Queue",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${dueSubtopics.size} subtopics flagged for revision or marked weak",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = Icons.Filled.Flag,
                        contentDescription = null,
                        tint = ext.warning,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        }

        item(key = "revision_due_header") {
            SectionHeader(
                title = "Revision Due & Weak Subtopics",
                subtitle = "Review 60-second recall notes or jump straight into the full lesson"
            )
        }

        if (dueSubtopics.isEmpty()) {
            item(key = "revision_clear") {
                BhelCard(
                    containerColor = ext.successSurface,
                    borderColor = ext.success.copy(alpha = 0.35f)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = ext.success,
                            modifier = Modifier.size(26.dp)
                        )
                        Column {
                            Text(
                                text = "Revision queue is all clear!",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = "Flag any subtopic as 'Revision Due' inside Learn, or take a Mock Test to surface weak areas.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        } else {
            items(dueSubtopics, key = { "rev_sub_${it.id}" }) { sub ->
                val parentTopic = uiState.syllabusTopics.firstOrNull { it.id == sub.topicId }
                val quickBullets = remember(sub.topicId) {
                    LearningContentEngine.getRevisionNotesForTopic(sub.topicId)
                }

                BhelCard(
                    onClick = { onOpenSubtopic(sub.id) },
                    modifier = Modifier.testTag("revision_card_${sub.id}")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StatusBadgePill(status = sub.status)
                        if (sub.isWeak) {
                            MetricPillBadge(
                                label = "Weak",
                                containerColor = ext.dangerSurface,
                                contentColor = ext.danger,
                                icon = Icons.Filled.WarningAmber
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = sub.title,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "${sub.subject} · ${parentTopic?.title.orEmpty()}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (quickBullets.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            quickBullets.take(2).forEachIndexed { idx, note ->
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        text = "•",
                                        fontFamily = MonoFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = ext.tealAccent
                                    )
                                    Text(
                                        text = note,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onMarkSubtopicRevised(sub) },
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("mark_revised_${sub.id}")
                        ) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Mark Revised")
                        }
                        OutlinedButton(
                            onClick = { onPracticeSubject(sub.subject) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Outlined.Quiz, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Practice")
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}
