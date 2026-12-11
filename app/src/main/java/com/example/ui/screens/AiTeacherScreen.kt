package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.ThumbDown
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.learning.DiagramType
import com.example.data.learning.LearningContentEngine
import com.example.data.mastery.MasteryState
import com.example.data.model.AiLessonStep
import com.example.data.model.AiTeacherAction
import com.example.data.model.AiTeacherMasteryRules
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import com.example.ui.AiTeacherUiState
import com.example.ui.AiTeacherViewModel
import com.example.ui.BhelUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.ElectricalDiagramCard
import com.example.ui.components.LinearMeterBar
import com.example.ui.components.MasteryStateBadge
import com.example.ui.components.MasteryThreeGateChecklistCard
import com.example.ui.components.MetricPillBadge
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiTeacherScreen(
    bhelUiState: BhelUiState,
    aiUiState: AiTeacherUiState,
    aiViewModel: AiTeacherViewModel,
    onBack: () -> Unit,
    onOpenOfflineLesson: ((String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val ext = BhelTheme.extendedColors
    val subtopicsById = remember(bhelUiState.allSubtopics) {
        bhelUiState.allSubtopics.associateBy { it.id }
    }
    val topicsById = remember(bhelUiState.syllabusTopics) {
        bhelUiState.syllabusTopics.associateBy { it.id }
    }

    // Pick currently selected subtopic, or auto-default to a sensible beginner/weak starting subtopic
    val activeSubtopic: SyllabusSubtopicEntity? = remember(
        aiUiState.session.selectedSubtopicId,
        bhelUiState.allSubtopics,
        bhelUiState.continueTopic
    ) {
        val explicit = aiUiState.session.selectedSubtopicId?.let { subtopicsById[it] }
        if (explicit != null) {
            explicit
        } else {
            val fromContinue = bhelUiState.continueTopic?.let { t ->
                bhelUiState.subtopicsByTopicId[t.id]?.firstOrNull { !it.isCompleted }
                    ?: bhelUiState.subtopicsByTopicId[t.id]?.firstOrNull()
            }
            fromContinue ?: bhelUiState.allSubtopics.firstOrNull()
        }
    }
    val activeTopic: SyllabusTopicEntity? = activeSubtopic?.let { topicsById[it.topicId] }

    LaunchedEffect(activeSubtopic?.id, activeTopic?.id) {
        if (activeSubtopic != null && activeTopic != null && aiUiState.session.selectedSubtopicId != activeSubtopic.id) {
            aiViewModel.openSubtopic(activeSubtopic, activeTopic)
        }
    }

    var showPickerSheet by remember { mutableStateOf(false) }
    var showWeakSheet by remember { mutableStateOf(false) }

    if (activeSubtopic == null || activeTopic == null) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = ext.tealAccent)
        }
        return
    }

    val session = aiUiState.session
    val currentStep = session.currentStep
    val progress = aiUiState.progressBySubtopicId[activeSubtopic.id]
    val completedSteps = progress?.completedSteps ?: emptySet()
    val unresolvedForSubtopic = aiUiState.unresolvedWeakForSubtopic(activeSubtopic.id)
    val totalUnresolvedWeak = aiUiState.unresolvedWeakConcepts.size
    val cachedStepText = session.stepContentByKey[
        AiTeacherViewModel.stepCacheKey(activeSubtopic.id, currentStep.stepNumber)
    ]
    val displayedLessonText = if (session.isGeneratingStep) {
        session.streamingStepText
    } else {
        cachedStepText ?: session.streamingStepText
    }

    val nativeLesson = remember(activeSubtopic.id, activeTopic.id) {
        LearningContentEngine.getLessonForSubtopic(activeSubtopic, activeTopic)
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 700.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 1. Header with Back, Title & Weak Concepts Chip
            item(key = "ai_teacher_header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("ai_teacher_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back from Personal AI Teacher"
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "MY PERSONAL AI TEACHER",
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.tealAccent
                        )
                        Text(
                            text = "BHEL ST 2027 · Zero-to-Mastery Tutor",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Surface(
                        onClick = { showWeakSheet = true },
                        shape = RoundedCornerShape(10.dp),
                        color = if (totalUnresolvedWeak > 0) ext.warningSurface else ext.tealSurface,
                        border = BorderStroke(
                            1.dp,
                            if (totalUnresolvedWeak > 0) ext.warning else ext.tealAccent
                        ),
                        modifier = Modifier.testTag("ai_weak_concepts_chip")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.WarningAmber,
                                contentDescription = null,
                                tint = if (totalUnresolvedWeak > 0) ext.warning else ext.tealAccent,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "Weak ($totalUnresolvedWeak)",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (totalUnresolvedWeak > 0) ext.warning else ext.onTealSurface
                            )
                        }
                    }
                }
            }

            // 2. Active Subtopic Selector & Mastery Progress Card
            item(key = "ai_subtopic_banner") {
                BhelCard(
                    onClick = { showPickerSheet = true },
                    modifier = Modifier.testTag("ai_subtopic_selector_card")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${activeSubtopic.subject} › ${activeTopic.title}",
                                style = MaterialTheme.typography.labelSmall,
                                color = ext.tealAccent,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = activeSubtopic.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Switch", style = MaterialTheme.typography.labelMedium)
                                Icon(
                                    imageVector = Icons.Filled.KeyboardArrowDown,
                                    contentDescription = "Switch subtopic",
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    val activeMastery = bhelUiState.subtopicMasteryById[activeSubtopic.id]
                    val currentMasteryState = activeMastery?.state ?: MasteryState.NOT_STARTED
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "One small lesson at a time · ${completedSteps.size}/10 steps · Retention ${activeMastery?.retentionPercent ?: 0}%",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        MasteryStateBadge(state = currentMasteryState)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearMeterBar(
                        progress = completedSteps.size / 10f,
                        height = 6.dp,
                        activeColor = if (currentMasteryState == MasteryState.MASTERED) ext.success else ext.tealAccent
                    )
                }
            }

            // 2b. 3-Gate Topic Mastery Checklist & Next Recommended Action
            bhelUiState.subtopicMasteryById[activeSubtopic.id]?.let { masterySnapshot ->
                item(key = "ai_mastery_three_gate_card") {
                    MasteryThreeGateChecklistCard(
                        snapshot = masterySnapshot,
                        onActionClick = {
                            val targetStep = AiLessonStep.fromNumber(masterySnapshot.nextAction.targetStepNumber)
                            aiViewModel.selectStep(activeSubtopic, activeTopic, targetStep)
                        }
                    )
                }
            }

            // 3. 10-Step Lesson Stepper (strictly one small step at a time!)
            item(key = "ai_ten_step_bar") {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(AiLessonStep.entries, key = { it.stepNumber }) { step ->
                        val isSelected = step == currentStep
                        val isDone = step.stepNumber in completedSteps
                        Surface(
                            onClick = { aiViewModel.selectStep(activeSubtopic, activeTopic, step) },
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                isSelected -> ext.tealAccent
                                isDone -> ext.successSurface
                                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            },
                            border = BorderStroke(
                                1.dp,
                                when {
                                    isSelected -> ext.tealAccent
                                    isDone -> ext.success.copy(alpha = 0.5f)
                                    else -> ext.cardBorder
                                }
                            ),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("ai_step_pill_${step.stepNumber}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (isDone && !isSelected) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = "Step completed",
                                        tint = ext.success,
                                        modifier = Modifier.size(15.dp)
                                    )
                                } else {
                                    Text(
                                        text = "${step.stepNumber}",
                                        fontFamily = MonoFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary else ext.tealAccent
                                    )
                                }
                                Text(
                                    text = step.shortTitle,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = when {
                                        isSelected -> MaterialTheme.colorScheme.onPrimary
                                        isDone -> ext.success
                                        else -> MaterialTheme.colorScheme.onSurface
                                    }
                                )
                            }
                        }
                    }
                }
            }

            // 4. Active Step Content (ONLY ONE small step displayed!)
            if (currentStep.isQuizStep) {
                item(key = "ai_step_quiz_${currentStep.stepNumber}") {
                    val isExam = currentStep == AiLessonStep.EXAM_QUESTIONS
                    val questions = if (isExam) {
                        session.examQuestionsBySubtopic[activeSubtopic.id].orEmpty()
                    } else {
                        session.easyQuestionsBySubtopic[activeSubtopic.id].orEmpty()
                    }
                    AiTeacherQuizSection(
                        isExamLevel = isExam,
                        questions = questions,
                        session = session,
                        onSelectOption = { q, optIdx, qIdx ->
                            aiViewModel.submitQuizAnswer(
                                subtopic = activeSubtopic,
                                topic = activeTopic,
                                question = q,
                                selectedOptionIndex = optIdx,
                                questionIndex = qIdx,
                                isExamLevel = isExam,
                                currentStudyDay = bhelUiState.currentStudyDay
                            )
                        },
                        onSelectRemedialOption = { optIdx ->
                            aiViewModel.submitRemedialAnswer(activeSubtopic, optIdx)
                        },
                        onRetryRemedial = {
                            aiViewModel.retryRemedialGeneration(activeSubtopic, activeTopic)
                        },
                        onAdvanceQuestion = {
                            aiViewModel.advanceQuizQuestion(questions.size)
                        },
                        onMoveToExamStep = {
                            aiViewModel.selectStep(activeSubtopic, activeTopic, AiLessonStep.EXAM_QUESTIONS)
                        },
                        onRegenerateQuiz = {
                            aiViewModel.retryCurrentStep(activeSubtopic, activeTopic)
                        },
                        onLaunchBrandNewRetest = {
                            aiViewModel.launchBrandNewRetest(activeSubtopic, activeTopic, isMasteryTest = isExam)
                        },
                        onRetryTargetedReteach = {
                            val eval = session.lastTestEvaluation
                            aiViewModel.startTargetedConceptReteach(
                                subtopic = activeSubtopic,
                                topic = activeTopic,
                                isMasteryTest = isExam,
                                scorePercent = eval?.scorePercent ?: 0,
                                weakConcepts = session.reteachTargetConcepts
                            )
                        }
                    )
                }
            } else {
                // Steps 1-8 Focused Single-Step Lesson Card
                item(key = "ai_step_lesson_${currentStep.stepNumber}") {
                    BhelCard(modifier = Modifier.testTag("ai_lesson_content_card")) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = currentStep.fullTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = currentStep.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (session.isGeneratingStep) {
                                CircularProgressIndicator(
                                    color = ext.tealAccent,
                                    strokeWidth = 2.5.dp,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        // Native Compose schematic diagram on Step 4 whenever available
                        if (currentStep == AiLessonStep.DIAGRAM && nativeLesson.diagramType != DiagramType.NONE) {
                            Spacer(modifier = Modifier.height(12.dp))
                            ElectricalDiagramCard(
                                diagramType = nativeLesson.diagramType,
                                caption = nativeLesson.diagramCaption
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = ext.cardBorder)
                        Spacer(modifier = Modifier.height(12.dp))

                        when {
                            session.stepError != null -> {
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.ErrorOutline,
                                            contentDescription = null,
                                            tint = ext.danger
                                        )
                                        Text(
                                            text = session.stepError,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = ext.danger
                                        )
                                    }
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Button(
                                            onClick = { aiViewModel.retryCurrentStep(activeSubtopic, activeTopic) },
                                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                                            modifier = Modifier
                                                .heightIn(min = 48.dp)
                                                .testTag("ai_step_retry_button")
                                        ) {
                                            Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text("Retry Step ${currentStep.stepNumber}")
                                        }
                                        if (onOpenOfflineLesson != null) {
                                            OutlinedButton(
                                                onClick = { onOpenOfflineLesson(activeSubtopic.id) },
                                                modifier = Modifier
                                                    .heightIn(min = 48.dp)
                                                    .testTag("ai_step_open_offline_lesson_button")
                                            ) {
                                                Icon(Icons.Filled.School, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text("Open Offline Lesson")
                                            }
                                        }
                                    }
                                }
                            }

                            displayedLessonText.isBlank() && session.isGeneratingStep -> {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    CircularProgressIndicator(
                                        color = ext.tealAccent,
                                        strokeWidth = 2.5.dp,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Text(
                                        text = "Your Personal AI Teacher is preparing ${currentStep.fullTitle} in simple English...",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            else -> {
                                FormattedAiTeacherText(
                                    text = displayedLessonText,
                                    isDiagramStep = currentStep == AiLessonStep.DIAGRAM
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Previous / Next Step Controls
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    val prev = AiLessonStep.fromNumber((currentStep.stepNumber - 1).coerceAtLeast(1))
                                    aiViewModel.selectStep(activeSubtopic, activeTopic, prev)
                                },
                                enabled = currentStep.stepNumber > 1,
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("ai_prev_step_button")
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Previous")
                            }
                            Button(
                                onClick = { aiViewModel.completeStepAndAdvance(activeSubtopic, activeTopic) },
                                enabled = !session.isGeneratingStep && displayedLessonText.isNotBlank(),
                                colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                                modifier = Modifier
                                    .weight(1.35f)
                                    .heightIn(min = 48.dp)
                                    .testTag("ai_next_step_button")
                            ) {
                                Text(
                                    text = "Step ${currentStep.stepNumber + 1}: ${AiLessonStep.fromNumber(currentStep.stepNumber + 1).shortTitle}",
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }

            // 5. Required 7 Interactive AI Teacher Action Buttons
            item(key = "ai_teacher_action_toolbar") {
                AiTeacherActionButtonsCard(
                    activeAction = session.activeHelperAction,
                    isBusy = session.isGeneratingHelper,
                    onClickAction = { action ->
                        aiViewModel.triggerTeacherAction(activeSubtopic, activeTopic, action)
                    }
                )
            }

            // 6. Live Streaming AI Helper Response Card (for Explain Again, Simple Example, Show Diagram, etc.)
            if (session.activeHelperAction != null) {
                item(key = "ai_teacher_helper_output") {
                    BhelCard(
                        containerColor = ext.tealSurface.copy(alpha = 0.28f),
                        borderColor = ext.tealAccent.copy(alpha = 0.5f),
                        modifier = Modifier.testTag("ai_helper_response_card")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    tint = ext.tealAccent,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "AI Teacher · ${session.activeHelperAction.label}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = ext.tealAccent
                                )
                            }
                            IconButton(
                                onClick = aiViewModel::dismissHelperPanel,
                                modifier = Modifier.size(36.dp)
                            ) {
                                Icon(Icons.Filled.Close, contentDescription = "Close helper reply", modifier = Modifier.size(18.dp))
                            }
                        }

                        if (session.activeHelperAction == AiTeacherAction.SHOW_DIAGRAM && nativeLesson.diagramType != DiagramType.NONE) {
                            Spacer(modifier = Modifier.height(8.dp))
                            ElectricalDiagramCard(
                                diagramType = nativeLesson.diagramType,
                                caption = nativeLesson.diagramCaption
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        when {
                            session.helperError != null -> {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(
                                        text = session.helperError,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = ext.danger
                                    )
                                    Button(
                                        onClick = {
                                            aiViewModel.triggerTeacherAction(
                                                activeSubtopic,
                                                activeTopic,
                                                session.activeHelperAction
                                            )
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent)
                                    ) {
                                        Text("Retry")
                                    }
                                }
                            }

                            session.activeHelperText.isBlank() && session.isGeneratingHelper -> {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    modifier = Modifier.padding(vertical = 8.dp)
                                ) {
                                    CircularProgressIndicator(
                                        color = ext.tealAccent,
                                        strokeWidth = 2.dp,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = "Thinking of the clearest beginner explanation...",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            else -> {
                                FormattedAiTeacherText(
                                    text = session.activeHelperText,
                                    isDiagramStep = session.activeHelperAction == AiTeacherAction.SHOW_DIAGRAM
                                )
                            }
                        }
                    }
                }
            }

            // 7. End-of-Lesson Understanding Check & Mastery Gate
            item(key = "ai_understanding_check_card") {
                val canMasterNow = AiTeacherMasteryRules.hasDemonstratedUnderstanding(
                    progress = progress,
                    unresolvedWeakConceptsCount = unresolvedForSubtopic.size
                )
                val gateReason = AiTeacherMasteryRules.masteryGateMessage(
                    progress = progress,
                    unresolvedWeakConceptsCount = unresolvedForSubtopic.size
                )

                BhelCard(
                    containerColor = if (progress?.isMastered == true) {
                        ext.successSurface.copy(alpha = 0.5f)
                    } else {
                        MaterialTheme.colorScheme.surface
                    },
                    borderColor = if (progress?.isMastered == true) ext.success else ext.cardBorder,
                    modifier = Modifier.testTag("ai_understanding_check_card")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.School,
                            contentDescription = null,
                            tint = if (progress?.isMastered == true) ext.success else ext.tealAccent
                        )
                        Text(
                            text = "Did you understand this lesson clearly?",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (progress?.isMastered == true) {
                            "Mastery demonstrated and confirmed! Easy Qs: ${progress.easyCorrectCount}/5 · Exam Qs: ${progress.examCorrectCount}/5."
                        } else {
                            gateReason
                                ?: "You demonstrated understanding in Steps 9 & 10! Confirm below to mark this subtopic mastered."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (session.understandingFeedback != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (session.understandingSuccess) ext.successSurface else ext.warningSurface,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = session.understandingFeedback,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (session.understandingSuccess) ext.success else ext.warning,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                aiViewModel.submitUnderstandingResponse(
                                    subtopic = activeSubtopic,
                                    topic = activeTopic,
                                    understood = false,
                                    currentStudyDay = bhelUiState.currentStudyDay
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("ai_understood_no_button")
                        ) {
                            Icon(Icons.Filled.ThumbDown, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Not Yet", maxLines = 1)
                        }
                        Button(
                            onClick = {
                                aiViewModel.submitUnderstandingResponse(
                                    subtopic = activeSubtopic,
                                    topic = activeTopic,
                                    understood = true,
                                    currentStudyDay = bhelUiState.currentStudyDay
                                )
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (canMasterNow) ext.success else ext.tealAccent
                            ),
                            modifier = Modifier
                                .weight(1.4f)
                                .heightIn(min = 48.dp)
                                .testTag("ai_understood_yes_button")
                        ) {
                            Icon(Icons.Filled.ThumbUp, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (canMasterNow) "Yes, Mark Mastered" else "Yes, I Understood",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }

    if (showPickerSheet) {
        AiSubtopicPickerSheet(
            topics = bhelUiState.syllabusTopics,
            subtopics = bhelUiState.allSubtopics,
            progressBySubtopicId = aiUiState.progressBySubtopicId,
            currentSubtopicId = activeSubtopic.id,
            onSelectSubtopic = { chosen ->
                val chosenTopic = topicsById[chosen.topicId]
                if (chosenTopic != null) {
                    aiViewModel.openSubtopic(chosen, chosenTopic)
                }
                showPickerSheet = false
            },
            onDismiss = { showPickerSheet = false }
        )
    }

    if (showWeakSheet) {
        AiWeakConceptsSheet(
            weakConcepts = aiUiState.weakConcepts,
            subtopicsById = subtopicsById,
            onRelearnSubtopic = { chosen ->
                val chosenTopic = topicsById[chosen.topicId]
                if (chosenTopic != null) {
                    aiViewModel.openSubtopic(chosen, chosenTopic, forceStep = AiLessonStep.BASIC_CONCEPTS)
                }
                showWeakSheet = false
            },
            onDismiss = { showWeakSheet = false }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AiTeacherActionButtonsCard(
    activeAction: AiTeacherAction?,
    isBusy: Boolean,
    onClickAction: (AiTeacherAction) -> Unit
) {
    val ext = BhelTheme.extendedColors
    BhelCard {
        Text(
            text = "Ask Your AI Teacher Anytime",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = "Tap any button for instant simple help without leaving this step.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(10.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            AiTeacherAction.entries.forEach { action ->
                val selected = action == activeAction
                val icon: ImageVector = when (action) {
                    AiTeacherAction.EXPLAIN_AGAIN -> Icons.Filled.Replay
                    AiTeacherAction.SIMPLE_EXAMPLE -> Icons.Filled.Lightbulb
                    AiTeacherAction.SHOW_DIAGRAM -> Icons.Filled.AccountTree
                    AiTeacherAction.EXPLAIN_FORMULA -> Icons.Filled.Functions
                    AiTeacherAction.MORE_PROBLEMS -> Icons.Filled.Calculate
                    AiTeacherAction.START_TEST -> Icons.Filled.Quiz
                    AiTeacherAction.REVISE_TOPIC -> Icons.Filled.HistoryEdu
                }
                val isPrimaryCta = action == AiTeacherAction.START_TEST
                Surface(
                    onClick = { onClickAction(action) },
                    enabled = !isBusy || action == AiTeacherAction.START_TEST,
                    shape = RoundedCornerShape(12.dp),
                    color = when {
                        isPrimaryCta -> ext.tealAccent
                        selected -> ext.tealSurface
                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                    },
                    border = BorderStroke(
                        1.dp,
                        when {
                            isPrimaryCta || selected -> ext.tealAccent
                            else -> ext.cardBorder
                        }
                    ),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("ai_action_${action.name.lowercase()}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = when {
                                isPrimaryCta -> MaterialTheme.colorScheme.onPrimary
                                selected -> ext.tealAccent
                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = action.label,
                            style = MaterialTheme.typography.labelMedium,
                            color = when {
                                isPrimaryCta -> MaterialTheme.colorScheme.onPrimary
                                selected -> ext.onTealSurface
                                else -> MaterialTheme.colorScheme.onSurface
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FormattedAiTeacherText(
    text: String,
    isDiagramStep: Boolean
) {
    val ext = BhelTheme.extendedColors
    val cleaned = remember(text) {
        text.replace("**", "").replace("### ", "").replace("## ", "").replace("# ", "").trim()
    }
    val lines = remember(cleaned) { cleaned.lines() }
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        var inCodeBlock = false
        val codeBuffer = StringBuilder()

        lines.forEach { rawLine ->
            val trimmed = rawLine.trim()
            if (trimmed.startsWith("```")) {
                if (inCodeBlock && codeBuffer.isNotEmpty()) {
                    DiagramMonospaceBox(codeBuffer.toString().trimEnd())
                    codeBuffer.clear()
                }
                inCodeBlock = !inCodeBlock
                return@forEach
            }
            if (inCodeBlock) {
                codeBuffer.appendLine(rawLine)
                return@forEach
            }
            if (trimmed.isEmpty()) {
                Spacer(modifier = Modifier.height(2.dp))
                return@forEach
            }
            val looksLikeDiagramLine = isDiagramStep &&
                (rawLine.contains("-->") || rawLine.contains("+---") || rawLine.contains("|") || rawLine.contains("===="))
            if (looksLikeDiagramLine) {
                Text(
                    text = rawLine,
                    fontFamily = MonoFontFamily,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    color = ext.tealAccent,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(6.dp))
                        .background(ext.formulaSurface)
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
            } else {
                Text(
                    text = trimmed,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
        if (codeBuffer.isNotEmpty()) {
            DiagramMonospaceBox(codeBuffer.toString().trimEnd())
        }
    }
}

@Composable
private fun DiagramMonospaceBox(content: String) {
    val ext = BhelTheme.extendedColors
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = ext.formulaSurface,
        border = BorderStroke(1.dp, ext.cardBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = content,
            fontFamily = MonoFontFamily,
            fontSize = 12.sp,
            lineHeight = 17.sp,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(12.dp)
        )
    }
}
