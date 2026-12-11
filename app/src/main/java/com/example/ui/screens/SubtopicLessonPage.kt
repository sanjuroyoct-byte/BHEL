package com.example.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.NoteAlt
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.learning.DiagramType
import com.example.data.learning.LearningContentEngine
import com.example.data.learning.LessonMcq
import com.example.data.mastery.SubtopicMasterySnapshot
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import com.example.ui.components.BhelCard
import com.example.ui.components.ElectricalDiagramCard
import com.example.ui.components.FormulaBlock
import com.example.ui.components.MasteryStateBadge
import com.example.ui.components.MasteryThreeGateChecklistCard
import com.example.ui.components.MetricPillBadge
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

@Composable
fun SubtopicDetailPage(
    topic: SyllabusTopicEntity,
    subtopic: SyllabusSubtopicEntity,
    siblings: List<SyllabusSubtopicEntity>,
    masterySnapshot: SubtopicMasterySnapshot? = null,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit,
    onToggleBookmark: () -> Unit,
    onToggleRevisionDue: () -> Unit,
    onToggleWeak: () -> Unit,
    onSaveNotes: (String) -> Unit,
    onNavigateSibling: (String) -> Unit,
    onOpenAiTeacher: () -> Unit = {},
    onOpenMasteryAction: (Int) -> Unit = { onOpenAiTeacher() },
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val lesson = remember(subtopic.id, topic.id) {
        LearningContentEngine.getLessonForSubtopic(subtopic, topic)
    }

    val currentIdx = siblings.indexOfFirst { it.id == subtopic.id }
    val prevSibling = siblings.getOrNull(currentIdx - 1)
    val nextSibling = siblings.getOrNull(currentIdx + 1)

    var notesDraft by remember(subtopic.id) { mutableStateOf(subtopic.personalNotes) }
    var savedFeedback by remember(subtopic.id) { mutableStateOf(false) }
    val selectedMcqAnswers = remember(subtopic.id) { mutableStateMapOf<String, Int>() }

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
            // Top bar with Back, breadcrumb, Bookmark, and Status pill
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
                    Spacer(modifier = Modifier.width(2.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${topic.subject} › ${topic.title}",
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.tealAccent,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Lesson ${subtopic.sortOrder} of ${siblings.size}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier.testTag("subtopic_page_bookmark")
                    ) {
                        Icon(
                            imageVector = if (subtopic.isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = if (subtopic.isBookmarked) "Remove bookmark" else "Bookmark lesson",
                            tint = if (subtopic.isBookmarked) ext.tealAccent else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (masterySnapshot != null) {
                        MasteryStateBadge(state = masterySnapshot.state)
                    } else {
                        StatusBadgePill(status = subtopic.status)
                    }
                }
            }

            // Title & Progress / Bookmark Controls Card
            item(key = "subtopic_control_card") {
                BhelCard {
                    Text(
                        text = subtopic.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Beginner Refresher Lesson · Learn concepts step by step before attempting practice MCQs.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
                            .clickable { onToggleCompleted() }
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = subtopic.isCompleted,
                            onCheckedChange = { onToggleCompleted() },
                            colors = CheckboxDefaults.colors(checkedColor = ext.tealAccent),
                            modifier = Modifier.testTag("subtopic_page_checkbox")
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (subtopic.isCompleted) "Lesson Completed" else "Mark Lesson Completed",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = "Syncs Topic ${topic.topicNumber} & Dashboard progress",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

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
                            Text(
                                text = if (subtopic.needsRevision) "Rev. Due" else "Revision",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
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
                            Text(
                                text = if (subtopic.isWeak) "Weak" else "Flag Weak",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = onOpenAiTeacher,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ext.tealAccent,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("subtopic_open_ai_teacher_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Teach Me Step-by-Step with Personal AI Teacher",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            if (masterySnapshot != null) {
                item(key = "subtopic_mastery_tracker") {
                    MasteryThreeGateChecklistCard(
                        snapshot = masterySnapshot,
                        onActionClick = { onOpenMasteryAction(masterySnapshot.nextAction.targetStepNumber) }
                    )
                }
            }

            // 1. Beginner-Friendly Explanation
            item(key = "section_1_explanation") {
                BhelCard {
                    LessonSectionHeading(
                        stepNumber = "01",
                        title = "Beginner-Friendly Explanation",
                        icon = Icons.Filled.School,
                        accent = ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        lesson.beginnerExplanation.forEach { paragraph ->
                            Text(
                                text = paragraph,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // 2. Important Definitions
            item(key = "section_2_definitions") {
                BhelCard {
                    LessonSectionHeading(
                        stepNumber = "02",
                        title = "Important Definitions",
                        icon = Icons.Filled.MenuBook,
                        accent = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        lesson.definitions.forEachIndexed { idx, def ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = def.term,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = ext.tealAccent
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = def.meaning,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            // 3. Electrical Diagram (where useful)
            if (lesson.diagramType != DiagramType.NONE) {
                item(key = "section_3_diagram") {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(horizontal = 4.dp)
                        ) {
                            Text(
                                text = "03",
                                fontFamily = MonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = ext.tealAccent
                            )
                            Text(
                                text = "Visual Circuit / Concept Diagram",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                        ElectricalDiagramCard(
                            diagramType = lesson.diagramType,
                            caption = lesson.diagramCaption
                        )
                    }
                }
            }

            // 4. Formulae with Symbols and Units
            item(key = "section_4_formulas") {
                BhelCard {
                    LessonSectionHeading(
                        stepNumber = "04",
                        title = "Formulae with Symbols & Units",
                        icon = Icons.Filled.Functions,
                        accent = ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        lesson.formulas.forEach { item ->
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                FormulaBlock(formula = item.expression)
                                Text(
                                    text = "Symbols & Units: ${item.symbolsAndUnits}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // 5. Step-by-Step Solved Numerical Problems
            item(key = "section_5_numericals") {
                BhelCard {
                    LessonSectionHeading(
                        stepNumber = "05",
                        title = "Step-by-Step Solved Problems",
                        icon = Icons.Filled.Calculate,
                        accent = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        lesson.solvedNumericals.forEachIndexed { idx, num ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                                border = BorderStroke(1.dp, ext.cardBorder),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "Example ${idx + 1}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = ext.tealAccent
                                    )
                                    Text(
                                        text = num.problem,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "Given: ${num.given}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    FormulaBlock(formula = "Formula: ${num.formulaUsed}")
                                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        num.steps.forEachIndexed { sIdx, stepText ->
                                            Row(
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                verticalAlignment = Alignment.Top
                                            ) {
                                                Text(
                                                    text = "Step ${sIdx + 1}:",
                                                    fontFamily = MonoFontFamily,
                                                    fontWeight = FontWeight.SemiBold,
                                                    fontSize = 12.sp,
                                                    color = ext.tealAccent
                                                )
                                                Text(
                                                    text = stepText,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                        }
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = ext.successSurface,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "Final Answer: ${num.finalAnswer}",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = ext.success,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 6. Important Exam Points
            item(key = "section_6_exam_points") {
                BhelCard(
                    containerColor = ext.tealSurface.copy(alpha = 0.45f),
                    borderColor = ext.tealAccent.copy(alpha = 0.3f)
                ) {
                    LessonSectionHeading(
                        stepNumber = "06",
                        title = "Important Exam Points",
                        icon = Icons.Filled.Star,
                        accent = ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        lesson.examPoints.forEachIndexed { idx, point ->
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
                                    text = point,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            // 7. Common Mistakes
            item(key = "section_7_common_mistakes") {
                BhelCard(
                    containerColor = ext.warningSurface.copy(alpha = 0.55f),
                    borderColor = ext.warning.copy(alpha = 0.35f)
                ) {
                    LessonSectionHeading(
                        stepNumber = "07",
                        title = "Common Mistakes to Avoid",
                        icon = Icons.Filled.ErrorOutline,
                        accent = ext.warning
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        lesson.commonMistakes.forEach { mistake ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.WarningAmber,
                                    contentDescription = null,
                                    tint = ext.warning,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(16.dp)
                                )
                                Text(
                                    text = mistake,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            // 8. Exam-Style Practice MCQs (clearly labeled, never falsely claiming official BHEL PYQ)
            item(key = "section_8_practice_mcqs") {
                BhelCard {
                    LessonSectionHeading(
                        stepNumber = "08",
                        title = "Exam-Style Practice MCQs",
                        icon = Icons.Filled.Quiz,
                        accent = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = null,
                                tint = ext.tealAccent,
                                modifier = Modifier
                                    .padding(top = 1.dp)
                                    .size(16.dp)
                            )
                            Text(
                                text = "Practice Questions (Exam-Style) — Created as study exercises to test your understanding. Not official BHEL previous-year papers or official BHEL study material.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        lesson.practiceMcqs.forEachIndexed { idx, mcq ->
                            InlineLessonMcqCard(
                                index = idx + 1,
                                mcq = mcq,
                                selectedIndex = selectedMcqAnswers[mcq.id],
                                onSelectOption = { optIdx -> selectedMcqAnswers[mcq.id] = optIdx }
                            )
                            if (idx < lesson.practiceMcqs.lastIndex) {
                                HorizontalDivider(color = ext.cardBorder)
                            }
                        }
                    }
                }
            }

            // 9. Short Revision Notes + Personal Scratchpad
            item(key = "section_9_revision_notes") {
                BhelCard {
                    LessonSectionHeading(
                        stepNumber = "09",
                        title = "Short Revision Notes",
                        icon = Icons.Filled.Lightbulb,
                        accent = ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        lesson.shortRevisionNotes.forEach { bullet ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(
                                    text = "•",
                                    fontFamily = MonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = ext.tealAccent
                                )
                                Text(
                                    text = bullet,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = ext.cardBorder)
                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.NoteAlt,
                            contentDescription = null,
                            tint = ext.tealAccent,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "My Personal Notes",
                            style = MaterialTheme.typography.titleSmall
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Saved locally and indexed inside the Notes tab for quick revision.",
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
                        placeholder = { Text("Add memory tricks, textbook references, or doubts to revise…") },
                        minLines = 3,
                        maxLines = 7,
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

            // Previous / Next Subtopic Navigation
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
                        Text("Next Lesson")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun LessonSectionHeading(
    stepNumber: String,
    title: String,
    icon: ImageVector,
    accent: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = accent.copy(alpha = 0.14f)
        ) {
            Text(
                text = stepNumber,
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = accent,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accent,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun InlineLessonMcqCard(
    index: Int,
    mcq: LessonMcq,
    selectedIndex: Int?,
    onSelectOption: (Int) -> Unit
) {
    val ext = BhelTheme.extendedColors
    val answered = selectedIndex != null
    val letters = listOf("A", "B", "C", "D")

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Q$index",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = ext.tealAccent
            )
            MetricPillBadge(
                label = mcq.label,
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        Text(
            text = mcq.question,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            mcq.options.forEachIndexed { optIdx, optionText ->
                val isSelected = selectedIndex == optIdx
                val isCorrect = optIdx == mcq.correctIndex

                val bgColor = when {
                    !answered -> MaterialTheme.colorScheme.surface
                    isCorrect -> ext.successSurface
                    isSelected && !isCorrect -> ext.dangerSurface
                    else -> MaterialTheme.colorScheme.surface
                }
                val borderColor = when {
                    !answered -> ext.cardBorder
                    isCorrect -> ext.success
                    isSelected && !isCorrect -> ext.danger
                    else -> ext.cardBorder
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = bgColor,
                    border = BorderStroke(1.dp, borderColor),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectOption(optIdx) }
                        .testTag("lesson_mcq_${mcq.id}_opt_$optIdx")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 11.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = letters.getOrElse(optIdx) { "${optIdx + 1}" },
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = when {
                                answered && isCorrect -> ext.success
                                answered && isSelected && !isCorrect -> ext.danger
                                else -> ext.tealAccent
                            }
                        )
                        Text(
                            text = optionText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        if (answered && isCorrect) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "Correct option",
                                tint = ext.success,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }

        if (answered) {
            val correct = selectedIndex == mcq.correctIndex
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (correct) ext.successSurface else ext.warningSurface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = if (correct) "Correct!" else "Review Concept — Correct Answer: Option ${letters.getOrElse(mcq.correctIndex) { "" }}",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (correct) ext.success else ext.warning
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = mcq.explanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
