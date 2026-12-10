package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BhelRepository
import com.example.data.local.BhelDatabase
import com.example.data.local.UserPreferencesRepository
import com.example.data.model.MockTestBlueprint
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.PracticeQuestion
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudyBlockType
import com.example.data.model.SyllabusTopicEntity
import com.example.data.model.ThemeMode
import com.example.data.model.UserPreferences
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.max
import kotlin.math.roundToInt

data class ActiveFocusTimer(
    val blockId: Int,
    val blockTitle: String,
    val remainingSeconds: Int,
    val totalSeconds: Int,
    val isRunning: Boolean
)

data class ActiveMockSession(
    val blueprint: MockTestBlueprint,
    val questions: List<PracticeQuestion>,
    val currentIndex: Int = 0,
    val answers: Map<String, Int> = emptyMap(),
    val markedForReview: Set<String> = emptySet(),
    val remainingSeconds: Int,
    val totalSeconds: Int,
    val isSubmitted: Boolean = false,
    val lastResult: MockTestResultEntity? = null
)

data class BhelUiState(
    val isLoading: Boolean = true,
    val preferences: UserPreferences = UserPreferences(),
    val daysRemaining: Int = 94,
    val examDateFormatted: String = "14 Mar 2027",
    val studyBlocks: List<StudyBlockEntity> = emptyList(),
    val completedStudyMinutes: Int = 0,
    val plannedStudyMinutes: Int = 480,
    val dailyCompletionPercent: Int = 0,
    val syllabusTopics: List<SyllabusTopicEntity> = emptyList(),
    val technicalSyllabusPercent: Int = 0,
    val overallSyllabusPercent: Int = 0,
    val weakAndRevisionTopics: List<SyllabusTopicEntity> = emptyList(),
    val continueTopic: SyllabusTopicEntity? = null,
    val todayLatestTest: MockTestResultEntity? = null,
    val mockResults: List<MockTestResultEntity> = emptyList(),
    val practiceAttempts: List<PracticeAttemptEntity> = emptyList(),
    val totalPracticeSolved: Int = 0,
    val practiceAccuracyPercent: Int = 0,
    val allQuestions: List<PracticeQuestion> = emptyList(),
    val mockBlueprints: List<MockTestBlueprint> = emptyList()
)

class BhelPrepViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = BhelRepository(
        database = BhelDatabase.getInstance(application),
        prefsRepo = UserPreferencesRepository(application)
    )

    private val _selectedTopicForLearn = MutableStateFlow<String?>(null)
    val selectedTopicForLearn: StateFlow<String?> = _selectedTopicForLearn.asStateFlow()

    private val _practiceFilterSubject = MutableStateFlow("All")
    val practiceFilterSubject: StateFlow<String> = _practiceFilterSubject.asStateFlow()

    private val _practiceWeakOnly = MutableStateFlow(false)
    val practiceWeakOnly: StateFlow<Boolean> = _practiceWeakOnly.asStateFlow()

    private val _focusTimer = MutableStateFlow<ActiveFocusTimer?>(null)
    val focusTimer: StateFlow<ActiveFocusTimer?> = _focusTimer.asStateFlow()
    private var focusTimerJob: Job? = null

    private val _activeMock = MutableStateFlow<ActiveMockSession?>(null)
    val activeMock: StateFlow<ActiveMockSession?> = _activeMock.asStateFlow()
    private var mockTimerJob: Job? = null

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    val uiState: StateFlow<BhelUiState> = combine(
        repository.preferencesFlow,
        repository.studyBlocksFlow,
        repository.syllabusTopicsFlow,
        repository.practiceAttemptsFlow,
        repository.mockTestResultsFlow
    ) { prefs, blocks, topics, attempts, mockResults ->
        val todayEpochDay = currentEpochDay()
        val daysLeft = max(0, (prefs.targetExamEpochDay - todayEpochDay).toInt())
        val todayKey = currentDayKey()

        val plannedMins = blocks.sumOf { it.durationMinutes }.takeIf { it > 0 } ?: prefs.dailyTargetMinutes
        val completedMins = blocks.filter { it.isCompleted }.sumOf { it.durationMinutes }
        val dailyPct = if (plannedMins > 0) {
            ((completedMins.toFloat() / plannedMins.toFloat()) * 100f).roundToInt().coerceIn(0, 100)
        } else 0

        val technicalTopics = topics.filter { it.isTechnical }
        val totalTechWeight = technicalTopics.sumOf { it.weightagePercent }.coerceAtLeast(1)
        val techProgress = if (technicalTopics.isNotEmpty()) {
            (technicalTopics.sumOf { it.progressPercent * it.weightagePercent }.toFloat() / totalTechWeight).roundToInt()
        } else 0

        val overallProgress = if (topics.isNotEmpty()) {
            (topics.sumOf { it.progressPercent }.toFloat() / topics.size).roundToInt()
        } else 0

        val weakAndRev = topics.filter { it.isWeak || it.needsRevision }
            .sortedWith(compareByDescending<SyllabusTopicEntity> { it.isWeak }.thenBy { it.progressPercent })

        val continueTopic = topics.firstOrNull { it.id == prefs.lastTopicId }
            ?: topics.firstOrNull { it.progressPercent < 100 }
            ?: topics.firstOrNull()

        val todayLatest = mockResults.firstOrNull { it.dayKey == todayKey }

        val distinctAttempted = attempts.distinctBy { it.questionId }
        val correctCount = attempts.count { it.isCorrect }
        val accuracyPct = if (attempts.isNotEmpty()) {
            ((correctCount.toFloat() / attempts.size) * 100f).roundToInt()
        } else 0

        BhelUiState(
            isLoading = false,
            preferences = prefs,
            daysRemaining = daysLeft,
            examDateFormatted = formatEpochDay(prefs.targetExamEpochDay),
            studyBlocks = blocks,
            completedStudyMinutes = completedMins,
            plannedStudyMinutes = plannedMins,
            dailyCompletionPercent = dailyPct,
            syllabusTopics = topics,
            technicalSyllabusPercent = techProgress,
            overallSyllabusPercent = overallProgress,
            weakAndRevisionTopics = weakAndRev,
            continueTopic = continueTopic,
            todayLatestTest = todayLatest,
            mockResults = mockResults,
            practiceAttempts = attempts,
            totalPracticeSolved = distinctAttempted.size,
            practiceAccuracyPercent = accuracyPct,
            allQuestions = repository.allQuestions,
            mockBlueprints = repository.mockBlueprints
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = BhelUiState(
            allQuestions = repository.allQuestions,
            mockBlueprints = repository.mockBlueprints
        )
    )

    // Study plan actions
    fun toggleStudyBlock(block: StudyBlockEntity) {
        viewModelScope.launch {
            repository.toggleStudyBlock(block.id, !block.isCompleted)
        }
    }

    fun addCustomStudyBlock(
        timeSlot: String,
        title: String,
        subject: String,
        durationMinutes: Int,
        blockType: StudyBlockType
    ) {
        if (title.isBlank()) return
        viewModelScope.launch {
            repository.addCustomStudyBlock(timeSlot, title, subject, durationMinutes, blockType)
        }
    }

    fun deleteStudyBlock(blockId: Int) {
        viewModelScope.launch {
            if (_focusTimer.value?.blockId == blockId) {
                stopFocusTimer()
            }
            repository.deleteStudyBlock(blockId)
        }
    }

    fun resetTodayStudyPlan() {
        viewModelScope.launch {
            repository.resetTodayStudyPlan()
        }
    }

    // Focus timer actions
    fun startFocusTimer(block: StudyBlockEntity) {
        focusTimerJob?.cancel()
        val durationSec = (block.durationMinutes.coerceAtMost(90)) * 60
        _focusTimer.value = ActiveFocusTimer(
            blockId = block.id,
            blockTitle = block.title,
            remainingSeconds = durationSec,
            totalSeconds = durationSec,
            isRunning = true
        )
        runFocusTicker()
    }

    fun toggleFocusTimerPause() {
        val current = _focusTimer.value ?: return
        if (current.isRunning) {
            focusTimerJob?.cancel()
            _focusTimer.value = current.copy(isRunning = false)
        } else {
            _focusTimer.value = current.copy(isRunning = true)
            runFocusTicker()
        }
    }

    fun stopFocusTimer() {
        focusTimerJob?.cancel()
        _focusTimer.value = null
    }

    fun completeActiveTimerBlock() {
        val current = _focusTimer.value ?: return
        focusTimerJob?.cancel()
        _focusTimer.value = null
        viewModelScope.launch {
            repository.toggleStudyBlock(current.blockId, true)
        }
    }

    private fun runFocusTicker() {
        focusTimerJob?.cancel()
        focusTimerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val current = _focusTimer.value ?: break
                if (!current.isRunning) break
                if (current.remainingSeconds <= 1) {
                    repository.toggleStudyBlock(current.blockId, true)
                    _focusTimer.value = null
                    break
                } else {
                    _focusTimer.value = current.copy(remainingSeconds = current.remainingSeconds - 1)
                }
            }
        }
    }

    // Learn & Syllabus actions
    fun openTopicInLearn(topicId: String) {
        _selectedTopicForLearn.value = topicId
        viewModelScope.launch {
            repository.setLastTopicId(topicId)
        }
    }

    fun closeTopicDetail() {
        _selectedTopicForLearn.value = null
    }

    fun updateTopicProgress(topicId: String, progressPercent: Int) {
        viewModelScope.launch {
            repository.updateTopicProgress(topicId, progressPercent)
        }
    }

    fun toggleTopicWeak(topicId: String, isWeak: Boolean) {
        viewModelScope.launch {
            repository.setTopicWeakFlag(topicId, isWeak)
        }
    }

    fun toggleTopicRevision(topicId: String, needsRevision: Boolean) {
        viewModelScope.launch {
            repository.setTopicRevisionFlag(topicId, needsRevision)
        }
    }

    // Practice actions
    fun setPracticeFilter(subject: String, weakOnly: Boolean = false) {
        _practiceFilterSubject.value = subject
        _practiceWeakOnly.value = weakOnly
    }

    fun submitPracticeAnswer(question: PracticeQuestion, selectedIndex: Int) {
        viewModelScope.launch {
            repository.recordPracticeAttempt(question, selectedIndex)
        }
    }

    // Mock Test Simulator actions
    fun startMockTest(blueprint: MockTestBlueprint) {
        mockTimerJob?.cancel()
        val pool = if (blueprint.subjectsFilter == null) {
            repository.allQuestions
        } else {
            repository.allQuestions.filter { it.subject in blueprint.subjectsFilter }
        }
        val selectedQuestions = pool.take(blueprint.questionCount)
        val totalSec = blueprint.durationMinutes * 60
        _activeMock.value = ActiveMockSession(
            blueprint = blueprint,
            questions = selectedQuestions,
            currentIndex = 0,
            answers = emptyMap(),
            markedForReview = emptySet(),
            remainingSeconds = totalSec,
            totalSeconds = totalSec,
            isSubmitted = false,
            lastResult = null
        )
        runMockTicker()
    }

    private fun runMockTicker() {
        mockTimerJob?.cancel()
        mockTimerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val session = _activeMock.value ?: break
                if (session.isSubmitted) break
                if (session.remainingSeconds <= 1) {
                    submitMockTest()
                    break
                } else {
                    _activeMock.update { it?.copy(remainingSeconds = it.remainingSeconds - 1) }
                }
            }
        }
    }

    fun selectMockAnswer(questionId: String, optionIndex: Int) {
        _activeMock.update { session ->
            if (session == null || session.isSubmitted) return@update session
            session.copy(answers = session.answers + (questionId to optionIndex))
        }
    }

    fun clearMockAnswer(questionId: String) {
        _activeMock.update { session ->
            if (session == null || session.isSubmitted) return@update session
            session.copy(answers = session.answers - questionId)
        }
    }

    fun toggleMockReviewFlag(questionId: String) {
        _activeMock.update { session ->
            if (session == null || session.isSubmitted) return@update session
            val next = if (questionId in session.markedForReview) {
                session.markedForReview - questionId
            } else {
                session.markedForReview + questionId
            }
            session.copy(markedForReview = next)
        }
    }

    fun jumpToMockQuestion(index: Int) {
        _activeMock.update { session ->
            if (session == null) return@update null
            session.copy(currentIndex = index.coerceIn(0, (session.questions.size - 1).coerceAtLeast(0)))
        }
    }

    fun submitMockTest() {
        val session = _activeMock.value ?: return
        if (session.isSubmitted) return
        mockTimerJob?.cancel()

        var correct = 0
        var wrong = 0
        var unattempted = 0
        val wrongTopics = mutableSetOf<String>()

        session.questions.forEach { q ->
            val picked = session.answers[q.id]
            when {
                picked == null -> unattempted++
                picked == q.correctIndex -> correct++
                else -> {
                    wrong++
                    wrongTopics.add(q.topicId)
                }
            }
        }

        val netScore = (correct * session.blueprint.positiveMark) - (wrong * session.blueprint.negativeMark)
        val maxScore = session.questions.size * session.blueprint.positiveMark
        val attempted = correct + wrong
        val accuracy = if (attempted > 0) ((correct.toFloat() / attempted) * 100f).roundToInt() else 0
        val elapsedSec = (session.totalSeconds - session.remainingSeconds).coerceAtLeast(1)

        val result = MockTestResultEntity(
            testId = session.blueprint.id,
            testTitle = session.blueprint.title,
            totalQuestions = session.questions.size,
            correctCount = correct,
            wrongCount = wrong,
            unattemptedCount = unattempted,
            netScore = netScore,
            maxScore = maxScore,
            accuracyPercent = accuracy,
            durationSeconds = elapsedSec,
            dayKey = currentDayKey()
        )

        _activeMock.value = session.copy(isSubmitted = true, lastResult = result)

        viewModelScope.launch {
            repository.saveMockTestResult(result, wrongTopics)
        }
    }

    fun exitMockSession() {
        mockTimerJob?.cancel()
        _activeMock.value = null
    }

    // Preferences & Profile actions
    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { repository.setThemeMode(mode) }
    }

    fun toggleQuickTheme(currentlyDark: Boolean) {
        setThemeMode(if (currentlyDark) ThemeMode.LIGHT else ThemeMode.DARK)
    }

    fun updateCandidateName(name: String) {
        viewModelScope.launch { repository.setCandidateName(name) }
    }

    fun shiftExamDateDays(deltaDays: Int) {
        val currentTarget = uiState.value.preferences.targetExamEpochDay
        val minTarget = currentEpochDay() + 1L
        val next = (currentTarget + deltaDays).coerceAtLeast(minTarget)
        viewModelScope.launch { repository.setTargetExamEpochDay(next) }
    }

    fun setExamPresetDaysFromToday(daysAhead: Int) {
        val next = currentEpochDay() + daysAhead.coerceAtLeast(7)
        viewModelScope.launch { repository.setTargetExamEpochDay(next) }
    }

    fun updateDailyTargetHours(hours: Int) {
        viewModelScope.launch { repository.setDailyTargetMinutes(hours * 60) }
    }

    fun resetAllProgress() {
        viewModelScope.launch { repository.resetAllUserProgress() }
    }

    companion object {
        private const val MILLIS_PER_DAY = 86_400_000L

        fun currentEpochDay(): Long {
            val now = System.currentTimeMillis()
            val offset = TimeZone.getDefault().getOffset(now)
            return (now + offset) / MILLIS_PER_DAY
        }

        fun currentDayKey(): String {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            return sdf.format(Date())
        }

        fun formatEpochDay(epochDay: Long): String {
            val sdf = SimpleDateFormat("dd MMM yyyy", Locale.US)
            sdf.timeZone = TimeZone.getTimeZone("UTC")
            return sdf.format(Date(epochDay * MILLIS_PER_DAY))
        }

        fun formatDurationClock(totalSeconds: Int): String {
            val clamped = totalSeconds.coerceAtLeast(0)
            val mins = clamped / 60
            val secs = clamped % 60
            return String.format(Locale.US, "%02d:%02d", mins, secs)
        }
    }
}
