package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.learning.EasyExamNoteSheet
import com.example.data.learning.EasyNoteSection
import com.example.data.learning.EasyNoteTable
import com.example.data.learning.EasyQuickCheck
import com.example.data.learning.MasterFormulaRow
import com.example.ui.components.BhelCard
import com.example.ui.components.MetricPillBadge
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

/**
 * Clean 2-tab pill switcher letting students stay in Simple English Easy Exam Notes by default
 * or switch to the Deep 15-Part textbook view whenever they want extra derivations.
 */
@Composable
fun LessonStudyModeToggle(
    useEasyNotesMode: Boolean,
    onSelectMode: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, ext.cardBorder),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (useEasyNotesMode) ext.tealAccent else MaterialTheme.colorScheme.surface.copy(alpha = 0f),
                modifier = Modifier
                    .weight(1f)
                    .clickable { onSelectMode(true) }
                    .testTag("lesson_mode_easy_notes")
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Bolt,
                        contentDescription = null,
                        tint = if (useEasyNotesMode) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Easy Exam Notes",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = if (useEasyNotesMode) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (!useEasyNotesMode) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface.copy(alpha = 0f),
                modifier = Modifier
                    .weight(1f)
                    .clickable { onSelectMode(false) }
                    .testTag("lesson_mode_deep_study")
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.MenuBook,
                        contentDescription = null,
                        tint = if (!useEasyNotesMode) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Deep Study (15-Part)",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = if (!useEasyNotesMode) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

/**
 * Renders the crisp, Simple-English Easy Exam Notes items inside a LazyColumn.
 */
fun LazyListScope.easyExamNotesItems(sheet: EasyExamNoteSheet) {
    // 1. Easy Meaning + Memory Trick Card
    item(key = "easy_notes_intro") {
        EasyNotesIntroCard(sheet = sheet)
    }

    // 2. Bullet Sections (Easy meaning / Formulas to remember / Key ideas)
    sheet.sections.forEachIndexed { idx, section ->
        item(key = "easy_section_$idx") {
            EasyNoteSectionCard(section = section)
        }
    }

    // 3. Multi-column Comparison Tables (Star vs Delta, Rectifiers, Meter Types)
    sheet.tables.forEachIndexed { idx, table ->
        item(key = "easy_table_$idx") {
            EasyNoteTableCard(table = table)
        }
    }

    // 4. Exam Traps
    if (sheet.examTraps.isNotEmpty()) {
        item(key = "easy_exam_traps") {
            EasyExamTrapsCard(traps = sheet.examTraps)
        }
    }

    // 5. Quick Checks (Try First, Tap to See Answer)
    if (sheet.quickChecks.isNotEmpty()) {
        item(key = "easy_quick_checks") {
            EasyQuickChecksCard(quickChecks = sheet.quickChecks)
        }
    }
}

@Composable
private fun EasyNotesIntroCard(sheet: EasyExamNoteSheet) {
    val ext = BhelTheme.extendedColors
    BhelCard(
        containerColor = ext.tealSurface.copy(alpha = 0.45f),
        borderColor = ext.tealAccent.copy(alpha = 0.35f)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MetricPillBadge(
                label = sheet.chapterLabel.uppercase(),
                containerColor = ext.tealAccent.copy(alpha = 0.16f),
                contentColor = ext.tealAccent
            )
            MetricPillBadge(
                label = "SIMPLE ENGLISH",
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = sheet.title,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
        if (sheet.easyMeaning.isNotBlank()) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = sheet.easyMeaning,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        if (sheet.memoryTrick.isNotBlank()) {
            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, ext.tealAccent.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Filled.Lightbulb,
                        contentDescription = null,
                        tint = ext.tealAccent,
                        modifier = Modifier
                            .padding(top = 1.dp)
                            .size(18.dp)
                    )
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = ext.tealAccent)) {
                                append("Memory Trick: ")
                            }
                            append(sheet.memoryTrick)
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
private fun EasyNoteSectionCard(section: EasyNoteSection) {
    val ext = BhelTheme.extendedColors
    BhelCard {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = if (section.isFormulaSection) Icons.Filled.Functions else Icons.Filled.Bolt,
                contentDescription = null,
                tint = ext.tealAccent,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = section.heading,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            section.bullets.forEach { item ->
                if (section.isFormulaSection) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            if (item.lead.isNotBlank()) {
                                Text(
                                    text = item.lead,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = ext.tealAccent
                                )
                            }
                            Text(
                                text = item.text,
                                fontFamily = MonoFontFamily,
                                fontSize = 13.5.sp,
                                lineHeight = 19.sp,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                } else {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "•",
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                            color = ext.tealAccent
                        )
                        Text(
                            text = buildAnnotatedString {
                                if (item.lead.isNotBlank()) {
                                    withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                                        append("${item.lead}: ")
                                    }
                                }
                                append(item.text)
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EasyNoteTableCard(table: EasyNoteTable, modifier: Modifier = Modifier) {
    val ext = BhelTheme.extendedColors
    BhelCard(modifier = modifier) {
        Text(
            text = table.title,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(10.dp))
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, ext.cardBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(ext.tealSurface.copy(alpha = 0.65f))
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    table.headers.forEachIndexed { colIdx, header ->
                        Text(
                            text = header,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (colIdx == 0) MaterialTheme.colorScheme.onSurface else ext.tealAccent,
                            modifier = Modifier.weight(if (colIdx == 0) 1.15f else 1f)
                        )
                    }
                }
                table.rows.forEachIndexed { rowIdx, cells ->
                    if (rowIdx > 0) HorizontalDivider(color = ext.cardBorder)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        cells.forEachIndexed { colIdx, cell ->
                            Text(
                                text = cell,
                                style = if (colIdx == 0) {
                                    MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold)
                                } else {
                                    MaterialTheme.typography.bodySmall
                                },
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(if (colIdx == 0) 1.15f else 1f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EasyExamTrapsCard(traps: List<String>) {
    val ext = BhelTheme.extendedColors
    BhelCard(
        containerColor = ext.warningSurface.copy(alpha = 0.55f),
        borderColor = ext.warning.copy(alpha = 0.40f)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.WarningAmber,
                contentDescription = null,
                tint = ext.warning,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "Exam Traps (Revise Before Exam)",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            traps.forEach { trap ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = "!",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = ext.warning
                    )
                    Text(
                        text = trap,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun EasyQuickChecksCard(quickChecks: List<EasyQuickCheck>) {
    val ext = BhelTheme.extendedColors
    val revealed = remember(quickChecks) { mutableStateMapOf<Int, Boolean>() }
    val allShown = quickChecks.indices.all { revealed[it] == true }

    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Filled.Quiz,
                    contentDescription = null,
                    tint = ext.tealAccent,
                    modifier = Modifier.size(20.dp)
                )
                Column {
                    Text(
                        text = "Quick Check (Try First)",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "Tap any question to reveal the 1-line answer",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            TextButton(
                onClick = {
                    val target = !allShown
                    quickChecks.indices.forEach { revealed[it] = target }
                }
            ) {
                Text(if (allShown) "Hide All" else "Show All", color = ext.tealAccent)
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            quickChecks.forEachIndexed { idx, qc ->
                val isOpen = revealed[idx] == true
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.42f),
                    border = BorderStroke(1.dp, if (isOpen) ext.success.copy(alpha = 0.45f) else ext.cardBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { revealed[idx] = !isOpen }
                        .testTag("easy_quick_check_$idx")
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                text = qc.question,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = if (isOpen) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                contentDescription = if (isOpen) "Hide answer" else "Show answer",
                                tint = ext.tealAccent,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        if (isOpen) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = ext.successSurface,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        tint = ext.success,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = qc.answer,
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = ext.success
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Reusable Master Formula Sheet (revise daily) card for the Formula Book tab.
 */
@Composable
fun MasterFormulaSheetCard(
    rows: List<MasterFormulaRow>,
    modifier: Modifier = Modifier
) {
    val table = remember(rows) {
        EasyNoteTable(
            title = "Master Formula Sheet (Revise Daily)",
            headers = listOf("Topic", "Formula"),
            rows = rows.map { listOf(it.topic, it.formula) }
        )
    }
    EasyNoteTableCard(table = table, modifier = modifier)
}
