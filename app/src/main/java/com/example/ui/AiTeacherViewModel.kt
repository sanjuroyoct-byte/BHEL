package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BhelRepository
import com.example.data.ai.AiRemedialLesson
import com.example.data.ai.AiTeacherQuestion
import com.example.data.ai.PersonalAiTeacherService
import com.example.data.ai.friendlyAiTeacherError
import com.example.data.mastery.TopicMasteryEngine
import com.example.data.mastery.UniqueTestEvaluation
import com.example.data.model.AiLessonStep
import com.example.data.model.AiTeacherAction
import com.example.data.model.AiTeacherMasteryRules
import com.example.data.model.AiTeacherProgressEntity
import com.example.data.model.AiWeakConceptEntity
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class AiTeacherSessionState(
    val selectedSubtopicId: String? = null,
    val currentStep: AiLessonStep = AiLessonStep.WHAT_IS_IT,
    val stepContentByKey: Map<String, String> = emptyMap(),
    val streamingStepText: String = "",
    val isGeneratingStep: Boolean = false,
    val stepError: String? = null,
    // Interactive Teacher Action helper panel
    val activeHelperAction: AiTeacherAction? = null,
    val activeHelperText: String = "",
    val isGeneratingHelper: Boolean = false,
    val helperError: String? = null,
    // Step 9 & Step 10 Quiz (1 question at a time)
    val easyQuestionsBySubtopic: Map<String, List<AiTeacherQuestion>> = emptyMap(),
    val examQuestionsBySubtopic: Map<String, List<AiTeacherQuestion>> = emptyMap(),
    val quizQuestionIndex: Int = 0,
    val quizAnswers: Map<String, Int> = emptyMap(),
    val isGeneratingQuiz: Boolean = false,
    val quizError: String? = null,
    // Wrong-answer Adaptive Remedial Teaching
    val isGeneratingRemedial: Boolean = false,
    val remedialError: String? = null,
    val activeRemedial: AiRemedialLesson? = null,
    val remedialSelectedOption: Int? = null,
    val remedialSolvedForCurrentQuestion: Boolean = false,
    val pendingMissedQuestion: AiTeacherQuestion? = null,
    val pendingMissedOptionIndex: Int? = null,
    // Understanding Check feedback
    val understandingFeedback: String? = null,
    val understandingSuccess: Boolean = false,
    // Topic Mastery Test Evaluation & Failure Recovery (Weak Concept -> Re-Teach -> New Test)
    val lastTestEvaluation: UniqueTestEvaluation? = null,
    val lastTestWasMastery: Boolean = false,
    val reteachTargetConcepts: List<String> = emptyList(),
    val reteachText: String = "",
    val isGeneratingReteach: Boolean = false,
    val reteachError: String? = null
)

data class AiTeacherUiState(
    val session: AiTeacherSessionState = AiTeacherSessionState(),
    val progressBySubtopicId: Map<String, AiTeacherProgressEntity> = emptyMap(),
    val weakConcepts: List<AiWeakConceptEntity> = emptyList()
) {
    val activeProgress: AiTeacherProgressEntity?
        get() = session.selectedSubtopicId?.let { progressBySubtopicId[it] }

    val unresolvedWeakConcepts: List<AiWeakConceptEntity>
        get() = weakConcepts.filter { !it.isResolved }

    fun unresolvedWeakForSubtopic(subtopicId: String): List<AiWeakConceptEntity> =
        weakConcepts.filter { it.subtopicId == subtopicId && !it.isResolved }

    val masteredSubtopicsCount: Int
        get() = progressBySubtopicId.values.count { it.isMastered }
}

class AiTeacherViewModel(
    private val repository: BhelRepository,
    private val aiService: PersonalAiTeacherService = PersonalAiTeacherService(),
    private val onLocalDataMutated: () -> Unit = {}
) : ViewModel() {

    private val _session = MutableStateFlow(AiTeacherSessionState())
    private var stepJob: Job? = null
    private var helperJob: Job? = null
    private var quizJob: Job? = null
    private var remedialJob: Job? = null
    private var reteachJob: Job? = null

    val uiState: StateFlow<AiTeacherUiState> = combine(
        _session,
        repository.aiTeacherProgressFlow,
        repository.aiWeakConceptsFlow
    ) { session, progressList, weakList ->
        AiTeacherUiState(
            session = session,
            progressBySubtopicId = progressList.associateBy { it.subtopicId },
            weakConcepts = weakList
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AiTeacherUiState()
    )

    fun cancelActiveJobs() {
        stepJob?.cancel()
        helperJob?.cancel()
        quizJob?.cancel()
        remedialJob?.cancel()
        reteachJob?.cancel()
    }

    /**
     * Opens a specific syllabus subtopic in My Personal AI Teacher, restoring its saved step (1..10)
     * or starting cleanly at Step 1 ("What is this topic?").
     */
    fun openSubtopic(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity,
        forceStep: AiLessonStep? = null
    ) {
        val savedProgress = uiState.value.progressBySubtopicId[subtopic.id]
        val targetStep = forceStep ?: AiLessonStep.fromNumber(savedProgress?.currentStep ?: 1)

        cancelActiveJobs()
        _session.update {
            it.copy(
                selectedSubtopicId = subtopic.id,
                currentStep = targetStep,
                streamingStepText = "",
                isGeneratingStep = false,
                stepError = null,
                activeHelperAction = null,
                activeHelperText = "",
                isGeneratingHelper = false,
                helperError = null,
                quizQuestionIndex = 0,
                quizError = null,
                isGeneratingQuiz = false,
                isGeneratingRemedial = false,
                remedialError = null,
                activeRemedial = null,
                remedialSelectedOption = null,
                remedialSolvedForCurrentQuestion = false,
                pendingMissedQuestion = null,
                pendingMissedOptionIndex = null,
                understandingFeedback = null,
                understandingSuccess = false,
                lastTestEvaluation = null,
                reteachTargetConcepts = emptyList(),
                reteachText = "",
                isGeneratingReteach = false,
                reteachError = null
            )
        }

        if (targetStep.isQuizStep) {
            loadQuizForStep(subtopic, topic, isExamLevel = targetStep == AiLessonStep.EXAM_QUESTIONS, forceRefresh = false)
        } else {
            loadLessonStep(subtopic, topic, targetStep, forceRefresh = false)
        }
    }

    fun selectStep(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity,
        step: AiLessonStep
    ) {
        stepJob?.cancel()
        quizJob?.cancel()
        remedialJob?.cancel()
        reteachJob?.cancel()

        _session.update {
            it.copy(
                currentStep = step,
                streamingStepText = "",
                isGeneratingStep = false,
                stepError = null,
                quizQuestionIndex = 0,
                quizError = null,
                isGeneratingQuiz = false,
                isGeneratingRemedial = false,
                remedialError = null,
                activeRemedial = null,
                remedialSelectedOption = null,
                remedialSolvedForCurrentQuestion = false,
                pendingMissedQuestion = null,
                pendingMissedOptionIndex = null,
                understandingFeedback = null,
                lastTestEvaluation = null,
                reteachTargetConcepts = emptyList(),
                reteachText = "",
                isGeneratingReteach = false,
                reteachError = null
            )
        }

        viewModelScope.launch {
            repository.saveAiTeacherStepProgress(
                subtopic = subtopic,
                stepNumber = step.stepNumber,
                markStepCompleted = false,
                dayKey = todayDayKey(),
                epochDay = todayEpochDay()
            )
            onLocalDataMutated()
        }

        if (step.isQuizStep) {
            loadQuizForStep(subtopic, topic, isExamLevel = step == AiLessonStep.EXAM_QUESTIONS, forceRefresh = false)
        } else {
            loadLessonStep(subtopic, topic, step, forceRefresh = false)
        }
    }

    fun completeStepAndAdvance(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity
    ) {
        val current = _session.value.currentStep
        viewModelScope.launch {
            repository.saveAiTeacherStepProgress(
                subtopic = subtopic,
                stepNumber = current.stepNumber,
                markStepCompleted = true,
                dayKey = todayDayKey(),
                epochDay = todayEpochDay(),
                studyMinutesToLog = 5
            )
            onLocalDataMutated()
        }
        val nextStepNum = (current.stepNumber + 1).coerceAtMost(AiTeacherMasteryRules.TOTAL_STEPS)
        if (nextStepNum != current.stepNumber) {
            selectStep(subtopic, topic, AiLessonStep.fromNumber(nextStepNum))
        }
    }

    fun retryCurrentStep(subtopic: SyllabusSubtopicEntity, topic: SyllabusTopicEntity) {
        val step = _session.value.currentStep
        if (step.isQuizStep) {
            loadQuizForStep(subtopic, topic, isExamLevel = step == AiLessonStep.EXAM_QUESTIONS, forceRefresh = true)
        } else {
            loadLessonStep(subtopic, topic, step, forceRefresh = true)
        }
    }

    private fun loadLessonStep(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity,
        step: AiLessonStep,
        forceRefresh: Boolean
    ) {
        val cacheKey = stepCacheKey(subtopic.id, step.stepNumber)
        if (!forceRefresh && _session.value.stepContentByKey.containsKey(cacheKey)) {
            return
        }

        stepJob?.cancel()
        val weakTitles = uiState.value.unresolvedWeakForSubtopic(subtopic.id).map { it.conceptTitle }

        _session.update {
            it.copy(
                isGeneratingStep = true,
                streamingStepText = "",
                stepError = null
            )
        }

        stepJob = viewModelScope.launch {
            try {
                val fullText = aiService.streamLessonStep(
                    subject = subtopic.subject,
                    topicTitle = topic.title,
                    subtopicTitle = subtopic.title,
                    step = step,
                    weakConcepts = weakTitles,
                    onStreamingText = { partial ->
                        _session.update { it.copy(streamingStepText = partial) }
                    }
                )
                _session.update { state ->
                    state.copy(
                        isGeneratingStep = false,
                        streamingStepText = fullText,
                        stepError = null,
                        stepContentByKey = state.stepContentByKey + (cacheKey to fullText)
                    )
                }
                repository.saveAiTeacherStepProgress(
                    subtopic = subtopic,
                    stepNumber = step.stepNumber,
                    markStepCompleted = false,
                    dayKey = todayDayKey(),
                    epochDay = todayEpochDay()
                )
                onLocalDataMutated()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _session.update {
                    it.copy(
                        isGeneratingStep = false,
                        stepError = friendlyAiTeacherError(e)
                    )
                }
            }
        }
    }

    /**
     * Executes any of the 7 interactive AI Teacher action buttons.
     */
    fun triggerTeacherAction(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity,
        action: AiTeacherAction
    ) {
        if (action == AiTeacherAction.START_TEST) {
            val saved = uiState.value.progressBySubtopicId[subtopic.id]
            val targetQuizStep = if ((saved?.easyAttemptedCount ?: 0) >= 5 && (saved?.examAttemptedCount ?: 0) < 5) {
                AiLessonStep.EXAM_QUESTIONS
            } else {
                AiLessonStep.EASY_QUESTIONS
            }
            selectStep(subtopic, topic, targetQuizStep)
            return
        }

        helperJob?.cancel()
        val currentStep = _session.value.currentStep
        val weakTitles = uiState.value.unresolvedWeakForSubtopic(subtopic.id).map { it.conceptTitle }

        _session.update {
            it.copy(
                activeHelperAction = action,
                activeHelperText = "",
                isGeneratingHelper = true,
                helperError = null
            )
        }

        helperJob = viewModelScope.launch {
            try {
                val fullText = aiService.streamTeacherAction(
                    subject = subtopic.subject,
                    topicTitle = topic.title,
                    subtopicTitle = subtopic.title,
                    currentStep = currentStep,
                    action = action,
                    weakConcepts = weakTitles,
                    onStreamingText = { partial ->
                        _session.update { it.copy(activeHelperText = partial) }
                    }
                )
                _session.update {
                    it.copy(
                        isGeneratingHelper = false,
                        activeHelperText = fullText,
                        helperError = null
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _session.update {
                    it.copy(
                        isGeneratingHelper = false,
                        helperError = friendlyAiTeacherError(e)
                    )
                }
            }
        }
    }

    fun dismissHelperPanel() {
        helperJob?.cancel()
        _session.update {
            it.copy(
                activeHelperAction = null,
                activeHelperText = "",
                isGeneratingHelper = false,
                helperError = null
            )
        }
    }

    private fun loadQuizForStep(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity,
        isExamLevel: Boolean,
        forceRefresh: Boolean
    ) {
        val existingQuestions = if (isExamLevel) {
            _session.value.examQuestionsBySubtopic[subtopic.id]
        } else {
            _session.value.easyQuestionsBySubtopic[subtopic.id]
        }
        if (!forceRefresh && !existingQuestions.isNullOrEmpty()) {
            return
        }

        quizJob?.cancel()
        reteachJob?.cancel()
        val savedProgress = uiState.value.progressBySubtopicId[subtopic.id]
        val weakTitles = uiState.value.unresolvedWeakForSubtopic(subtopic.id).map { it.conceptTitle }
        val previousStems = TopicMasteryEngine.parseRecentStems(savedProgress?.recentQuestionStemsSerialized.orEmpty())
        val attemptNumber = if (isExamLevel) {
            (savedProgress?.masteryTestAttempts ?: 0) + 1
        } else {
            (savedProgress?.conceptTestAttempts ?: 0) + 1
        }

        _session.update {
            it.copy(
                isGeneratingQuiz = true,
                quizError = null,
                quizQuestionIndex = 0,
                activeRemedial = null,
                remedialSelectedOption = null,
                remedialSolvedForCurrentQuestion = false,
                lastTestEvaluation = null,
                reteachTargetConcepts = emptyList(),
                reteachText = "",
                isGeneratingReteach = false,
                reteachError = null
            )
        }

        quizJob = viewModelScope.launch {
            if (forceRefresh) {
                repository.resetAiQuizProgressForRetake(subtopic, isExamLevel)
            }
            try {
                val generated = aiService.generatePracticeQuestions(
                    subject = subtopic.subject,
                    topicTitle = topic.title,
                    subtopicTitle = subtopic.title,
                    subtopicId = subtopic.id,
                    isExamLevel = isExamLevel,
                    weakConcepts = weakTitles,
                    previousQuestionStems = previousStems,
                    attemptNumber = attemptNumber
                )
                _session.update { state ->
                    val cleanedAnswers = state.quizAnswers.filterKeys { qKey ->
                        generated.none { it.id == qKey }
                    }
                    if (isExamLevel) {
                        state.copy(
                            isGeneratingQuiz = false,
                            quizError = null,
                            quizAnswers = cleanedAnswers,
                            examQuestionsBySubtopic = state.examQuestionsBySubtopic + (subtopic.id to generated)
                        )
                    } else {
                        state.copy(
                            isGeneratingQuiz = false,
                            quizError = null,
                            quizAnswers = cleanedAnswers,
                            easyQuestionsBySubtopic = state.easyQuestionsBySubtopic + (subtopic.id to generated)
                        )
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _session.update {
                    it.copy(
                        isGeneratingQuiz = false,
                        quizError = friendlyAiTeacherError(e)
                    )
                }
            }
        }
    }

    fun submitQuizAnswer(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity,
        question: AiTeacherQuestion,
        selectedOptionIndex: Int,
        questionIndex: Int,
        isExamLevel: Boolean,
        currentStudyDay: Int
    ) {
        if (_session.value.quizAnswers.containsKey(question.id)) return
        val isCorrect = selectedOptionIndex == question.correctIndex
        val updatedAnswers = _session.value.quizAnswers + (question.id to selectedOptionIndex)

        _session.update { state ->
            state.copy(
                quizAnswers = updatedAnswers,
                activeRemedial = null,
                remedialSelectedOption = null,
                remedialSolvedForCurrentQuestion = isCorrect,
                remedialError = null,
                pendingMissedQuestion = if (!isCorrect) question else null,
                pendingMissedOptionIndex = if (!isCorrect) selectedOptionIndex else null
            )
        }

        val currentQuestions = if (isExamLevel) {
            _session.value.examQuestionsBySubtopic[subtopic.id].orEmpty()
        } else {
            _session.value.easyQuestionsBySubtopic[subtopic.id].orEmpty()
        }
        val allAnsweredNow = currentQuestions.isNotEmpty() &&
            currentQuestions.all { updatedAnswers.containsKey(it.id) }

        viewModelScope.launch {
            repository.recordAiQuizQuestionOutcome(
                subtopic = subtopic,
                isExamLevel = isExamLevel,
                isCorrect = isCorrect,
                questionIndex = questionIndex,
                conceptTitle = question.conceptTag,
                mistakeSummary = "Missed: ${question.question.take(140)}",
                remedialTip = question.explanation,
                currentStudyDay = currentStudyDay
            )

            if (allAnsweredNow) {
                val outcomes = currentQuestions.map { q ->
                    Triple(q.question, q.conceptTag, updatedAnswers[q.id] == q.correctIndex)
                }
                val (evaluation, _) = repository.finalizeAiMasteryTestAttempt(
                    subtopic = subtopic,
                    isMasteryTest = isExamLevel,
                    questionOutcomes = outcomes,
                    currentStudyDay = currentStudyDay
                )
                _session.update { state ->
                    state.copy(
                        lastTestEvaluation = evaluation,
                        lastTestWasMastery = isExamLevel,
                        reteachTargetConcepts = evaluation.missedConceptTags
                    )
                }
                if (!evaluation.passed) {
                    startTargetedConceptReteach(
                        subtopic = subtopic,
                        topic = topic,
                        isMasteryTest = isExamLevel,
                        scorePercent = evaluation.scorePercent,
                        weakConcepts = evaluation.missedConceptTags
                    )
                }
            }
            onLocalDataMutated()
        }

        if (!isCorrect) {
            requestRemedialLesson(subtopic, topic, question, selectedOptionIndex)
        }
    }

    fun startTargetedConceptReteach(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity,
        isMasteryTest: Boolean,
        scorePercent: Int,
        weakConcepts: List<String>
    ) {
        reteachJob?.cancel()
        val targets = weakConcepts.ifEmpty {
            uiState.value.unresolvedWeakForSubtopic(subtopic.id).map { it.conceptTitle }
        }.ifEmpty { listOf(subtopic.title) }

        _session.update {
            it.copy(
                reteachTargetConcepts = targets,
                reteachText = "",
                isGeneratingReteach = true,
                reteachError = null
            )
        }
        reteachJob = viewModelScope.launch {
            try {
                val text = aiService.streamTargetedConceptReteach(
                    subject = subtopic.subject,
                    topicTitle = topic.title,
                    subtopicTitle = subtopic.title,
                    isMasteryTest = isMasteryTest,
                    scorePercent = scorePercent,
                    weakConcepts = targets,
                    onStreamingText = { partial ->
                        _session.update { it.copy(reteachText = partial) }
                    }
                )
                _session.update {
                    it.copy(
                        isGeneratingReteach = false,
                        reteachText = text,
                        reteachError = null
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _session.update {
                    it.copy(
                        isGeneratingReteach = false,
                        reteachError = friendlyAiTeacherError(e)
                    )
                }
            }
        }
    }

    /**
     * Marks weak-concept re-teaching complete and immediately generates a BRAND-NEW
     * non-repeated Concept Test or Mastery Test.
     */
    fun launchBrandNewRetest(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity,
        isMasteryTest: Boolean
    ) {
        viewModelScope.launch {
            repository.markAiReteachCompleted(subtopic)
            onLocalDataMutated()
        }
        val targetStep = if (isMasteryTest) AiLessonStep.EXAM_QUESTIONS else AiLessonStep.EASY_QUESTIONS
        _session.update { it.copy(currentStep = targetStep) }
        loadQuizForStep(subtopic, topic, isExamLevel = isMasteryTest, forceRefresh = true)
    }

    fun retryRemedialGeneration(subtopic: SyllabusSubtopicEntity, topic: SyllabusTopicEntity) {
        val missedQ = _session.value.pendingMissedQuestion ?: return
        val picked = _session.value.pendingMissedOptionIndex ?: 0
        requestRemedialLesson(subtopic, topic, missedQ, picked)
    }

    private fun requestRemedialLesson(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity,
        missedQuestion: AiTeacherQuestion,
        pickedIndex: Int
    ) {
        remedialJob?.cancel()
        _session.update {
            it.copy(
                isGeneratingRemedial = true,
                remedialError = null,
                activeRemedial = null,
                remedialSelectedOption = null,
                remedialSolvedForCurrentQuestion = false
            )
        }

        remedialJob = viewModelScope.launch {
            try {
                val remedial = aiService.generateRemedialLesson(
                    subject = subtopic.subject,
                    topicTitle = topic.title,
                    subtopicTitle = subtopic.title,
                    subtopicId = subtopic.id,
                    missedQuestion = missedQuestion,
                    studentPickedIndex = pickedIndex
                )
                _session.update {
                    it.copy(
                        isGeneratingRemedial = false,
                        remedialError = null,
                        activeRemedial = remedial,
                        remedialSelectedOption = null
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _session.update {
                    it.copy(
                        isGeneratingRemedial = false,
                        remedialError = friendlyAiTeacherError(e)
                    )
                }
            }
        }
    }

    fun submitRemedialAnswer(
        subtopic: SyllabusSubtopicEntity,
        selectedOptionIndex: Int
    ) {
        val remedial = _session.value.activeRemedial ?: return
        val isCorrect = selectedOptionIndex == remedial.similarQuestion.correctIndex

        _session.update {
            it.copy(
                remedialSelectedOption = selectedOptionIndex,
                remedialSolvedForCurrentQuestion = isCorrect
            )
        }

        if (isCorrect) {
            viewModelScope.launch {
                val missedTag = _session.value.pendingMissedQuestion?.conceptTag ?: remedial.weakConceptTitle
                repository.recordAiRemedialResolved(
                    subtopic = subtopic,
                    weakConceptTitle = missedTag,
                    remedialTip = remedial.remedialTip
                )
                if (missedTag != remedial.weakConceptTitle) {
                    repository.recordAiRemedialResolved(
                        subtopic = subtopic,
                        weakConceptTitle = remedial.weakConceptTitle,
                        remedialTip = remedial.remedialTip
                    )
                }
                onLocalDataMutated()
            }
        }
    }

    fun advanceQuizQuestion(totalQuestions: Int) {
        _session.update { state ->
            val nextIdx = (state.quizQuestionIndex + 1).coerceAtMost((totalQuestions - 1).coerceAtLeast(0))
            state.copy(
                quizQuestionIndex = nextIdx,
                activeRemedial = null,
                remedialSelectedOption = null,
                remedialSolvedForCurrentQuestion = false,
                remedialError = null,
                pendingMissedQuestion = null,
                pendingMissedOptionIndex = null
            )
        }
    }

    fun submitUnderstandingResponse(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity,
        understood: Boolean,
        currentStudyDay: Int
    ) {
        viewModelScope.launch {
            val (mastered, feedback) = repository.submitAiLessonUnderstandingCheck(
                subtopic = subtopic,
                understood = understood,
                currentStudyDay = currentStudyDay
            )
            onLocalDataMutated()
            _session.update {
                it.copy(
                    understandingFeedback = feedback,
                    understandingSuccess = mastered
                )
            }
            if (!understood) {
                // Immediately re-explain differently via AI Teacher!
                triggerTeacherAction(subtopic, topic, AiTeacherAction.EXPLAIN_AGAIN)
            }
        }
    }

    companion object {
        fun stepCacheKey(subtopicId: String, stepNumber: Int): String = "${subtopicId}__step_$stepNumber"

        private fun todayEpochDay(): Long = System.currentTimeMillis() / 86_400_000L

        private fun todayDayKey(): String {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            return sdf.format(Date())
        }
    }
}
