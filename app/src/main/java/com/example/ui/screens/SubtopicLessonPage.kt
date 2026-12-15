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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.NoteAlt
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Rule
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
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
import com.example.data.learning.ComparisonTable
import com.example.data.learning.DiagramType
import com.example.data.learning.EasyExamNotesRepository
import com.example.data.learning.LearningContentEngine
import com.example.data.learning.LessonMcq
import com.example.data.learning.NumericalTier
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
    val easyNoteSheet = remember(subtopic.id, topic.id) {
        EasyExamNotesRepository.getEasyNoteForSubtopic(subtopic, topic)
    }
    var useEasyNotesMode by remember(subtopic.id) { mutableStateOf(easyNoteSheet != null) }

    val currentIdx = siblings.indexOfFirst { it.id == subtopic.id }
    val prevSibling = siblings.getOrNull(currentIdx - 1)
    val nextSibling = siblings.getOrNull(currentIdx + 1)

    var notesDraft by remember(subtopic.id) { mutableStateOf(subtopic.personalNotes) }
    var savedFeedback by remember(subtopic.id) { mutableStateOf(false) }
    val selectedConceptAnswers = remember(subtopic.id) { mutableStateMapOf<String, Int>() }
    val selectedBhelAnswers = remember(subtopic.id) { mutableStateMapOf<String, Int>() }

    // Prerequisite gate: if lesson has conceptTestMcqs, require >= 67% correct to unlock BHEL-level MCQs
    val conceptQuestions = lesson.conceptTestMcqs
    val conceptAnsweredAll = conceptQuestions.isNotEmpty() && conceptQuestions.all { selectedConceptAnswers.containsKey(it.id) }
    val conceptCorrectCount = conceptQuestions.count { selectedConceptAnswers[it.id] == it.correctIndex }
    val conceptPassThreshold = if (conceptQuestions.isEmpty()) 0 else ((conceptQuestions.size * 2) + 2) / 3
    val isBhelTestUnlocked = conceptQuestions.isEmpty() || (conceptAnsweredAll && conceptCorrectCount >= conceptPassThreshold)
    val bhelQuestions = lesson.bhelLevelMcqs.ifEmpty { lesson.practiceMcqs }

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
                    if (easyNoteSheet != null && useEasyNotesMode) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MetricPillBadge(
                                label = "EASY EXAM NOTES",
                                containerColor = ext.tealSurface,
                                contentColor = ext.onTealSurface,
                                icon = Icons.Filled.Verified
                            )
                            MetricPillBadge(
                                label = "DIPLOMA MCQ STYLE",
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    } else if (lesson.isGoldStandard) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MetricPillBadge(
                                label = "15-PART DEEP STUDY",
                                containerColor = ext.tealSurface,
                                contentColor = ext.onTealSurface,
                                icon = Icons.Filled.Verified
                            )
                            MetricPillBadge(
                                label = "BHEL 2025 CALIBRATED",
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    Text(
                        text = subtopic.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (easyNoteSheet != null && useEasyNotesMode) {
                            "Simple English • Formula + Unit + Exam Traps + Quick Check. Made for scoring marks fast."
                        } else if (lesson.isGoldStandard) {
                            "Complete 15-Part BHEL ST Engineering Lesson · Prerequisites → Derivations → 3-Tier Numericals → Gated Tests."
                        } else {
                            "Structured Diploma-to-BHEL Lesson · Learn concepts step by step before attempting practice MCQs."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (lesson.pyq2025References.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = "OBSERVED IN 11 APR 2025 SHIFT 1 BENCHMARK PAPER",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ext.tealAccent
                                )
                                lesson.pyq2025References.forEach { ref ->
                                    Text(
                                        text = "• $ref",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }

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

            if (easyNoteSheet != null) {
                item(key = "lesson_study_mode_toggle") {
                    LessonStudyModeToggle(
                        useEasyNotesMode = useEasyNotesMode,
                        onSelectMode = { useEasyNotesMode = it }
                    )
                }
            }

            if (easyNoteSheet != null && useEasyNotesMode) {
                // DEFAULT EASY EXAM NOTES MODE (Simple English, Diploma level, MCQ-focused)
                easyExamNotesItems(sheet = easyNoteSheet)

                val quickPracticeMcqs = easyNoteSheet.practiceMcqs.ifEmpty {
                    (lesson.conceptTestMcqs + bhelQuestions).distinctBy { it.id }.take(5)
                }
                if (quickPracticeMcqs.isNotEmpty()) {
                    item(key = "easy_mode_practice_mcqs") {
                        BhelCard {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Quiz,
                                    contentDescription = null,
                                    tint = ext.tealAccent,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = "Practice MCQs (Instant Check)",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                                quickPracticeMcqs.forEachIndexed { idx, mcq ->
                                    InlineLessonMcqCard(
                                        index = idx + 1,
                                        mcq = mcq,
                                        selectedIndex = selectedBhelAnswers[mcq.id],
                                        onSelectOption = { optIdx -> selectedBhelAnswers[mcq.id] = optIdx },
                                        onScheduleRevision = {
                                            if (!subtopic.needsRevision) onToggleRevisionDue()
                                        }
                                    )
                                    if (idx < quickPracticeMcqs.lastIndex) {
                                        HorizontalDivider(color = ext.cardBorder)
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
            if (masterySnapshot != null) {
                item(key = "subtopic_mastery_tracker") {
                    MasteryThreeGateChecklistCard(
                        snapshot = masterySnapshot,
                        onActionClick = { onOpenMasteryAction(masterySnapshot.nextAction.targetStepNumber) }
                    )
                }
            }

            // PART 1: Prerequisite Knowledge
            if (lesson.prerequisites.isNotEmpty()) {
                item(key = "part_01_prerequisites") {
                    BhelCard(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.40f)
                    ) {
                        LessonSectionHeading(
                            stepNumber = "01",
                            title = "Prerequisite Knowledge",
                            icon = Icons.Filled.FactCheck,
                            accent = ext.tealAccent
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            lesson.prerequisites.forEach { pre ->
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("✓", color = ext.tealAccent, fontWeight = FontWeight.Bold)
                                    Text(
                                        text = pre,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // PART 2: Exact Engineering Definition & Key Terms
            item(key = "part_02_definition") {
                BhelCard {
                    LessonSectionHeading(
                        stepNumber = "02",
                        title = "Exact Engineering Definition",
                        icon = Icons.Filled.MenuBook,
                        accent = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    if (lesson.exactDefinition.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = ext.tealSurface.copy(alpha = 0.50f),
                            border = BorderStroke(1.dp, ext.tealAccent.copy(alpha = 0.35f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = lesson.exactDefinition,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        lesson.definitions.forEach { def ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                                    .padding(10.dp)
                            ) {
                                Text(
                                    text = def.term,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = ext.tealAccent
                                )
                                Spacer(modifier = Modifier.height(2.dp))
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

            // PART 3: Physical Meaning & Working Principle
            if (lesson.physicalMeaningAndPrinciple.isNotBlank()) {
                item(key = "part_03_physical_meaning") {
                    BhelCard {
                        LessonSectionHeading(
                            stepNumber = "03",
                            title = "Physical Meaning & Working Principle",
                            icon = Icons.Filled.Science,
                            accent = ext.tealAccent
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = lesson.physicalMeaningAndPrinciple,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // PART 4: Detailed Concept Explanation
            item(key = "part_04_detailed_explanation") {
                val paragraphs = lesson.detailedExplanation.ifEmpty { lesson.beginnerExplanation }
                BhelCard {
                    LessonSectionHeading(
                        stepNumber = "04",
                        title = "Detailed Concept Explanation",
                        icon = Icons.Filled.School,
                        accent = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        paragraphs.forEach { paragraph ->
                            Text(
                                text = paragraph,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // PART 5: Circuit Diagram / Labelled Illustration
            if (lesson.diagramType != DiagramType.NONE) {
                item(key = "part_05_diagram") {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(horizontal = 4.dp)
                        ) {
                            Text(
                                text = "05",
                                fontFamily = MonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = ext.tealAccent
                            )
                            Text(
                                text = "Circuit Diagram & Labelled Illustration",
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

            // PART 6: Important Equations & Derivations
            if (lesson.equationsAndDerivations.isNotEmpty()) {
                item(key = "part_06_derivations") {
                    BhelCard {
                        LessonSectionHeading(
                            stepNumber = "06",
                            title = "Important Equations & Derivations",
                            icon = Icons.Filled.Functions,
                            accent = ext.tealAccent
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            lesson.equationsAndDerivations.forEach { eq ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                                    border = BorderStroke(1.dp, ext.cardBorder),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = eq.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        FormulaBlock(formula = eq.equation)
                                        eq.derivationSteps.forEach { step ->
                                            Text(
                                                text = step,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                        Text(
                                            text = "SI Units: ${eq.symbolsAndUnits}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = ext.tealAccent
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // PART 7: Meaning & SI Units of Every Symbol (Formula Reference)
            item(key = "part_07_symbols_units") {
                BhelCard {
                    LessonSectionHeading(
                        stepNumber = "07",
                        title = "Symbols, Formulae & SI Units",
                        icon = Icons.Filled.Functions,
                        accent = MaterialTheme.colorScheme.primary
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
                                    text = "Symbols & SI Units: ${item.symbolsAndUnits}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // PART 8: Assumptions & Limitations
            if (lesson.assumptionsAndLimitations.isNotEmpty()) {
                item(key = "part_08_assumptions") {
                    BhelCard(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                    ) {
                        LessonSectionHeading(
                            stepNumber = "08",
                            title = "Assumptions & Limitations",
                            icon = Icons.Filled.Rule,
                            accent = ext.warning
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            lesson.assumptionsAndLimitations.forEach { item ->
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("•", color = ext.warning, fontWeight = FontWeight.Bold)
                                    Text(
                                        text = item,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // PART 9: Step-by-Step Solved Numerical Problems (Easy / Moderate / Difficult)
            item(key = "part_09_numericals") {
                BhelCard {
                    LessonSectionHeading(
                        stepNumber = "09",
                        title = "Solved Numericals (Easy → BHEL ST)",
                        icon = Icons.Filled.Calculate,
                        accent = ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        lesson.solvedNumericals.forEachIndexed { idx, num ->
                            val tierColor = when (num.difficultyTier) {
                                NumericalTier.EASY -> ext.success
                                NumericalTier.MODERATE -> ext.warning
                                NumericalTier.DIFFICULT -> ext.danger
                            }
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
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Problem ${idx + 1}",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = ext.tealAccent
                                        )
                                        MetricPillBadge(
                                            label = num.difficultyTier.label,
                                            containerColor = tierColor.copy(alpha = 0.14f),
                                            contentColor = tierColor
                                        )
                                    }
                                    if (num.methodHint.isNotBlank()) {
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = ext.tealSurface.copy(alpha = 0.55f),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(
                                                text = "Method First: ${num.methodHint}",
                                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                                color = ext.onTealSurface,
                                                modifier = Modifier.padding(8.dp)
                                            )
                                        }
                                    }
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
                                        num.steps.forEach { stepText ->
                                            Text(
                                                text = stepText,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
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

            // PART 10: Practical Engineering Applications
            if (lesson.practicalApplications.isNotEmpty()) {
                item(key = "part_10_applications") {
                    BhelCard {
                        LessonSectionHeading(
                            stepNumber = "10",
                            title = "Practical Engineering Applications",
                            icon = Icons.Filled.Build,
                            accent = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            lesson.practicalApplications.forEach { app ->
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("▸", color = ext.tealAccent, fontWeight = FontWeight.Bold)
                                    Text(
                                        text = app,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // PART 11: Important Comparisons & Differences
            if (lesson.comparisons.isNotEmpty()) {
                item(key = "part_11_comparisons") {
                    BhelCard {
                        LessonSectionHeading(
                            stepNumber = "11",
                            title = "Important Comparisons & Differences",
                            icon = Icons.Filled.CompareArrows,
                            accent = ext.tealAccent
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            lesson.comparisons.forEach { table ->
                                ComparisonTableView(table = table)
                            }
                        }
                    }
                }
            }

            // PART 12: BHEL Examination Facts & Common Traps
            item(key = "part_12_bhel_traps") {
                val traps = lesson.bhelFactsAndTraps.ifEmpty { lesson.examPoints + lesson.commonMistakes }
                BhelCard(
                    containerColor = ext.warningSurface.copy(alpha = 0.50f),
                    borderColor = ext.warning.copy(alpha = 0.35f)
                ) {
                    LessonSectionHeading(
                        stepNumber = "12",
                        title = "BHEL Exam Facts & Common Traps",
                        icon = Icons.Filled.ErrorOutline,
                        accent = ext.warning
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        traps.forEach { trap ->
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
                                    text = trap,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            // PART 13: Formula Revision Sheet + Personal Scratchpad
            item(key = "part_13_formula_sheet") {
                val sheetLines = lesson.formulaRevisionSheet.ifEmpty { lesson.shortRevisionNotes }
                BhelCard(
                    containerColor = ext.tealSurface.copy(alpha = 0.42f),
                    borderColor = ext.tealAccent.copy(alpha = 0.30f)
                ) {
                    LessonSectionHeading(
                        stepNumber = "13",
                        title = "Formula Revision Sheet",
                        icon = Icons.Filled.Lightbulb,
                        accent = ext.tealAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        sheetLines.forEach { line ->
                            FormulaBlock(formula = line)
                        }
                    }
                }
            }

            // PART 14: Prerequisite-Gated Short Concept Test
            if (conceptQuestions.isNotEmpty()) {
                item(key = "part_14_concept_test") {
                    BhelCard(
                        borderColor = if (isBhelTestUnlocked) ext.success.copy(alpha = 0.5f) else ext.tealAccent.copy(alpha = 0.45f)
                    ) {
                        LessonSectionHeading(
                            stepNumber = "14",
                            title = "Short Concept Test (Prerequisite Gate)",
                            icon = Icons.Filled.Star,
                            accent = ext.tealAccent
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Pass at least $conceptPassThreshold/${conceptQuestions.size} foundation checks to confirm understanding and unlock the BHEL-level MCQ Test below.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            conceptQuestions.forEachIndexed { idx, mcq ->
                                InlineLessonMcqCard(
                                    index = idx + 1,
                                    mcq = mcq,
                                    selectedIndex = selectedConceptAnswers[mcq.id],
                                    onSelectOption = { optIdx -> selectedConceptAnswers[mcq.id] = optIdx },
                                    onScheduleRevision = {
                                        if (!subtopic.needsRevision) onToggleRevisionDue()
                                    }
                                )
                                if (idx < conceptQuestions.lastIndex) {
                                    HorizontalDivider(color = ext.cardBorder)
                                }
                            }
                        }

                        if (conceptAnsweredAll) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (isBhelTestUnlocked) ext.successSurface else ext.dangerSurface,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (isBhelTestUnlocked) {
                                            "Gate Passed ($conceptCorrectCount/${conceptQuestions.size}) — BHEL-Level MCQ Test Unlocked!"
                                        } else {
                                            "Score $conceptCorrectCount/${conceptQuestions.size} — Revise Parts 02–09 & retry before advanced MCQs."
                                        },
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (isBhelTestUnlocked) ext.success else ext.danger,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (!isBhelTestUnlocked) {
                                        OutlinedButton(
                                            onClick = { selectedConceptAnswers.clear() },
                                            modifier = Modifier.testTag("retry_concept_gate_button")
                                        ) {
                                            Text("Retry")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // PART 15: BHEL-Level Multi-Format MCQ Test (Unlocked after Concept Gate)
            item(key = "part_15_bhel_mcqs") {
                BhelCard {
                    LessonSectionHeading(
                        stepNumber = "15",
                        title = "BHEL-Level MCQ Test & Remediation",
                        icon = Icons.Filled.Quiz,
                        accent = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    if (!isBhelTestUnlocked) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, ext.cardBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Lock,
                                    contentDescription = "Locked until concept gate passed",
                                    tint = ext.warning,
                                    modifier = Modifier.size(22.dp)
                                )
                                Column {
                                    Text(
                                        text = "Complete Part 14 (Short Concept Test) First",
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    Text(
                                        text = "BHEL exam mastery requires solid fundamentals first. Score $conceptPassThreshold/${conceptQuestions.size} above to unlock these multi-format L2–L4 questions.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    } else {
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
                                    text = "Exam-Style Practice MCQs — Calibrated to the 2025 paper formats (Numerical, Multi-Statement, Match, Application). Official 2025 questions live exclusively in the Previous Paper tab.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            bhelQuestions.forEachIndexed { idx, mcq ->
                                InlineLessonMcqCard(
                                    index = idx + 1,
                                    mcq = mcq,
                                    selectedIndex = selectedBhelAnswers[mcq.id],
                                    onSelectOption = { optIdx -> selectedBhelAnswers[mcq.id] = optIdx },
                                    onScheduleRevision = {
                                        if (!subtopic.needsRevision) onToggleRevisionDue()
                                    }
                                )
                                if (idx < bhelQuestions.lastIndex) {
                                    HorizontalDivider(color = ext.cardBorder)
                                }
                            }
                        }
                    }
                }
            }
            }

            // Personal Notes Scratchpad
            item(key = "section_personal_notes") {
                BhelCard {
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
private fun ComparisonTableView(table: ComparisonTable) {
    val ext = BhelTheme.extendedColors
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.25f),
        border = BorderStroke(1.dp, ext.cardBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Text(
                text = table.title,
                style = MaterialTheme.typography.labelLarge,
                color = ext.tealAccent,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ext.tealSurface.copy(alpha = 0.55f))
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Parameter", style = MaterialTheme.typography.labelSmall, modifier = Modifier.weight(0.9f))
                Text(table.headerA, style = MaterialTheme.typography.labelSmall, color = ext.tealAccent, modifier = Modifier.weight(1f))
                Text(table.headerB, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(1f))
            }
            table.rows.forEachIndexed { idx, row ->
                if (idx > 0) HorizontalDivider(color = ext.cardBorder)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 7.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = row.parameter,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                        modifier = Modifier.weight(0.9f)
                    )
                    Text(
                        text = row.itemA,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = row.itemB,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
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
    onSelectOption: (Int) -> Unit,
    onScheduleRevision: () -> Unit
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
                text = "Q$index · ${mcq.difficultyLevel.shortLabel}",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = ext.tealAccent
            )
            MetricPillBadge(
                label = mcq.format.label,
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
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = if (correct) "Correct!" else "Incorrect — Correct Answer: Option ${letters.getOrElse(mcq.correctIndex) { "" }}",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (correct) ext.success else ext.danger
                    )
                    Text(
                        text = mcq.explanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (!correct) {
                        if (mcq.misunderstandingNote.isNotBlank()) {
                            Text(
                                text = "Exact Misunderstanding: ${mcq.misunderstandingNote}",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        if (mcq.alternativeExplanation.isNotBlank()) {
                            Text(
                                text = "Think of it this way: ${mcq.alternativeExplanation}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        OutlinedButton(
                            onClick = onScheduleRevision,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("mcq_schedule_revision_${mcq.id}")
                        ) {
                            Icon(Icons.Filled.Flag, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Flag for Revision & Weak-Area Planner")
                        }
                    }
                }
            }
        }
    }
}
