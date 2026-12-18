package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BhelRepository
import com.example.data.analytics.PerformanceAnalyticsEngine
import com.example.data.analytics.PerformanceAnalyticsSnapshot
import com.example.data.backup.BackupRestoreManager
import com.example.data.backup.MockSubmissionGuard
import com.example.data.cloud.CloudSyncRepository
import com.example.data.cloud.CloudSyncStatus
import com.example.data.cloud.NetworkMonitor
import com.example.data.cloud.friendlyCloudErrorMessage
import com.example.data.exam.ExamScoreReport
import com.example.data.exam.ExamScoringEngine
import com.example.data.exam.TopicTestPaper
import com.example.data.exam.TopicTestPapersRepository
import com.example.data.mastery.OverallMasterySummary
import com.example.data.mastery.SubtopicMasterySnapshot
import com.example.data.mastery.TopicMasteryEngine
import com.example.data.mastery.TopicMasterySnapshot
import com.example.data.pathway.BeginnerToBhelPathwayEngine
import com.example.data.pathway.ElectricalPathwaySnapshot
import com.example.data.model.AiTeacherProgressEntity
import com.example.data.model.AiWeakConceptEntity
import com.example.data.model.BhelSubjects
import com.example.data.model.CurrentAffairsEntity
import com.example.data.model.MistakeNoteEntity
import com.example.data.model.MockTestBlueprint
import com.example.data.model.MockTestCategory
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PlannerRevisionStatus
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.PlannerTaskType
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.PracticeQuestion
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudyBlockType
import com.example.data.model.StudySessionLogEntity
import com.example.data.model.SubjectProgressSummary
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import com.example.data.model.ThemeMode
import com.example.data.model.UserPreferences
import com.example.data.planner.DailyAllocationBreakdown
import com.example.data.planner.StudyPlannerEngine
import com.example.data.previouspaper.OfficialPaper2025Repository
import com.example.data.previouspaper.OfficialPaperAnalysisSummary
import kotlinx.coroutines.CancellationException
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
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.UUID
import kotlin.math.max
import kotlin.math.roundToInt

enum class HomeWorkspaceTab(val label: String) {
    DASHBOARD("Dashboard"),
    PLANNER("Planner"),
    ANALYTICS("Analytics")
}

enum class LearnWorkspaceSection(val label: String) {
    LEARN("Lessons"),
    PATHWAY("Pathway"),
    FORMULA_BOOK("Formulas"),
    NOTES("Notes"),
    REVISION("Revision")
}

data class ActiveFocusTimer(
    val blockId: Int,
    val taskId: String? = null,
    val blockTitle: String,
    val remainingSeconds: Int,
    val totalSeconds: Int,
    val isRunning: Boolean
)

data class ActiveMockSession(
    val attemptKey: String = "attempt_${UUID.randomUUID().toString().replace("-", "").take(20)}",
    val blueprint: MockTestBlueprint,
    val questions: List<PracticeQuestion>,
    val currentIndex: Int = 0,
    val answers: Map<String, Int> = emptyMap(),
    val markedForReview: Set<String> = emptySet(),
    val questionTimesSeconds: Map<String, Int> = emptyMap(),
    val remainingSeconds: Int,
    val totalSeconds: Int,
    val isSubmitting: Boolean = false,
    val isSubmitted: Boolean = false,
    val lastResult: MockTestResultEntity? = null,
    val scoreReport: ExamScoreReport? = null
)

data class SyncUiState(
    val userId: String = "",
    val accountDisplayName: String = "",
    val accountEmail: String = "",
    val isOnline: Boolean = true,
    val syncStatus: CloudSyncStatus = CloudSyncStatus.IDLE,
    val lastSyncedMillis: Long = 0L,
    val pendingLocalChanges: Boolean = false,
    val isBackupBusy: Boolean = false,
    val errorMessage: String? = null,
    val snackbarMessage: String? = null
)

data class ActiveMistakeRetestSession(
    val title: String,
    val questions: List<PracticeQuestion>,
    val currentIndex: Int = 0,
    val answers: Map<String, Int> = emptyMap(),
    val responseTimes: Map<String, Int> = emptyMap(),
    val isFinished: Boolean = false
)

data class BhelUiState(
    val isLoading: Boolean = true,
    val preferences: UserPreferences = UserPreferences(),
    val daysRemaining: Int = 48,
    val examDateFormatted: String = "27 Jan 2027",
    val studyBlocks: List<StudyBlockEntity> = emptyList(),
    val completedStudyMinutes: Int = 0,
    val plannedStudyMinutes: Int = 480,
    val dailyCompletionPercent: Int = 0,
    val syllabusTopics: List<SyllabusTopicEntity> = emptyList(),
    val allSubtopics: List<SyllabusSubtopicEntity> = emptyList(),
    val subtopicsByTopicId: Map<String, List<SyllabusSubtopicEntity>> = emptyMap(),
    val subjectSummaries: List<SubjectProgressSummary> = emptyList(),
    val completedSubtopicsCount: Int = 0,
    val pendingSubtopicsCount: Int = 0,
    val revisionDueSubtopicsCount: Int = 0,
    val totalSubtopicsCount: Int = 0,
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
    val mockBlueprints: List<MockTestBlueprint> = emptyList(),
    // Personalised Day-Wise Study Planner state
    val plannerTasks: List<PlannerTaskEntity> = emptyList(),
    val plannerTasksByDay: Map<Int, List<PlannerTaskEntity>> = emptyMap(),
    val totalPlannerDays: Int = 1,
    val currentStudyDay: Int = 1,
    val plannerStartEpochDay: Long = 0L,
    val missedTasksCount: Int = 0,
    val weakRevisionTasksCount: Int = 0,
    val weeklyTestDays: List<Int> = emptyList(),
    val topicPracticeScores: Map<String, Pair<Int, Int>> = emptyMap(),
    // Stage 6 Student Performance Analytics
    val analytics: PerformanceAnalyticsSnapshot = PerformanceAnalyticsSnapshot(),
    // Topic Mastery System (5 states + retention + next recommended action per subtopic & topic)
    val subtopicMasteryById: Map<String, SubtopicMasterySnapshot> = emptyMap(),
    val topicMasteryById: Map<String, TopicMasterySnapshot> = emptyMap(),
    val overallMastery: OverallMasterySummary = OverallMasterySummary(),
    // Complete Beginner-to-BHEL 11-Topic Electrical Learning Pathway
    val electricalPathway: ElectricalPathwaySnapshot = ElectricalPathwaySnapshot(),
    // BHEL ST 2027 Complete Upgrade State
    val currentAffairs: List<CurrentAffairsEntity> = emptyList(),
    val todayQuestionsSolvedCount: Int = 0,
    val dailyAllocation: DailyAllocationBreakdown = StudyPlannerEngine.computeDailyAllocation(480),
    val official2025PaperSummary: OfficialPaperAnalysisSummary = OfficialPaper2025Repository.analysisSummary,
    val allLookupQuestions: List<PracticeQuestion> = emptyList(),
    val topicTestPapers: List<TopicTestPaper> = TopicTestPapersRepository.papers
)

private data class BaseLocalData(
    val prefs: UserPreferences,
    val blocks: List<StudyBlockEntity>,
    val topics: List<SyllabusTopicEntity>,
    val subtopics: List<SyllabusSubtopicEntity>
)

private data class AssessmentAndPlannerData(
    val attempts: List<PracticeAttemptEntity>,
    val mockResults: List<MockTestResultEntity>,
    val plannerTasks: List<PlannerTaskEntity>
)

private data class AnalyticsLocalData(
    val studyLogs: List<StudySessionLogEntity>,
    val mistakes: List<MistakeNoteEntity>,
    val aiProgress: List<AiTeacherProgressEntity>,
    val aiWeakConcepts: List<AiWeakConceptEntity>,
    val currentAffairs: List<CurrentAffairsEntity>
)

class BhelPrepViewModel(
    private val repository: BhelRepository,
    private val cloudSyncRepository: CloudSyncRepository?,
    private val networkMonitor: NetworkMonitor,
    private val currentUserId: String,
    private val userDisplayName: String? = null,
    private val userEmail: String? = null,
    private val userPhotoUrl: String? = null
) : ViewModel() {

    private val syncMutex = Mutex()
    private val mockSubmissionGuard = MockSubmissionGuard()
    private var debouncedSyncJob: Job? = null
    private var hasCompletedInitialSync = false

    private val _syncUiState = MutableStateFlow(
        SyncUiState(
            userId = currentUserId,
            accountDisplayName = userDisplayName?.takeIf { it.isNotBlank() } ?: "Student Account",
            accountEmail = userEmail.orEmpty(),
            isOnline = networkMonitor.isCurrentlyOnline(),
            syncStatus = when {
                cloudSyncRepository == null -> CloudSyncStatus.OFFLINE
                networkMonitor.isCurrentlyOnline() -> CloudSyncStatus.IDLE
                else -> CloudSyncStatus.OFFLINE
            }
        )
    )
    val syncUiState: StateFlow<SyncUiState> = _syncUiState.asStateFlow()

    private val _activeHomeTab = MutableStateFlow(HomeWorkspaceTab.DASHBOARD)
    val activeHomeTab: StateFlow<HomeWorkspaceTab> = _activeHomeTab.asStateFlow()

    private val _selectedPlannerDay = MutableStateFlow(1)
    val selectedPlannerDay: StateFlow<Int> = _selectedPlannerDay.asStateFlow()

    private val _activeLearnSection = MutableStateFlow(LearnWorkspaceSection.LEARN)
    val activeLearnSection: StateFlow<LearnWorkspaceSection> = _activeLearnSection.asStateFlow()

    private val _selectedSubjectForLearn = MutableStateFlow<String?>(null)
    val selectedSubjectForLearn: StateFlow<String?> = _selectedSubjectForLearn.asStateFlow()

    private val _selectedTopicForLearn = MutableStateFlow<String?>(null)
    val selectedTopicForLearn: StateFlow<String?> = _selectedTopicForLearn.asStateFlow()

    private val _selectedSubtopicForLearn = MutableStateFlow<String?>(null)
    val selectedSubtopicForLearn: StateFlow<String?> = _selectedSubtopicForLearn.asStateFlow()

    private val _practiceFilterSubject = MutableStateFlow("All")
    val practiceFilterSubject: StateFlow<String> = _practiceFilterSubject.asStateFlow()

    private val _practiceWeakOnly = MutableStateFlow(false)
    val practiceWeakOnly: StateFlow<Boolean> = _practiceWeakOnly.asStateFlow()

    private val _selectedTopicGroupForTests = MutableStateFlow("ALL")
    val selectedTopicGroupForTests: StateFlow<String> = _selectedTopicGroupForTests.asStateFlow()

    private val _focusTimer = MutableStateFlow<ActiveFocusTimer?>(null)
    val focusTimer: StateFlow<ActiveFocusTimer?> = _focusTimer.asStateFlow()
    private var focusTimerJob: Job? = null

    private val _activeMock = MutableStateFlow<ActiveMockSession?>(null)
    val activeMock: StateFlow<ActiveMockSession?> = _activeMock.asStateFlow()
    private var mockTimerJob: Job? = null

    private val _reviewingSavedMock = MutableStateFlow<MockTestResultEntity?>(null)
    val reviewingSavedMock: StateFlow<MockTestResultEntity?> = _reviewingSavedMock.asStateFlow()

    private val _activeMistakeRetest = MutableStateFlow<ActiveMistakeRetestSession?>(null)
    val activeMistakeRetest: StateFlow<ActiveMistakeRetestSession?> = _activeMistakeRetest.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                repository.ensureSeeded(currentEpochDay())
                val snapshot = repository.getLocalSnapshotForCloud()
                if (!userDisplayName.isNullOrBlank() && snapshot.preferences.candidateName == "BHEL Aspirant") {
                    repository.setCandidateName(userDisplayName)
                }
                _syncUiState.update {
                    it.copy(lastSyncedMillis = snapshot.preferences.lastSyncedEpochMillis)
                }
                if (networkMonitor.isCurrentlyOnline()) {
                    syncWithCloud(showSnackbarOnSuccess = false)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _syncUiState.update {
                    it.copy(errorMessage = "Initialization issue: ${e.localizedMessage ?: "retry shortly"}")
                }
            }
        }

        // Observe connectivity to auto-sync safely when internet returns
        viewModelScope.launch {
            var previouslyOnline = networkMonitor.isCurrentlyOnline()
            networkMonitor.isOnlineFlow.collect { online ->
                _syncUiState.update { state ->
                    state.copy(
                        isOnline = online,
                        syncStatus = when {
                            !online -> CloudSyncStatus.OFFLINE
                            state.syncStatus == CloudSyncStatus.OFFLINE -> CloudSyncStatus.IDLE
                            else -> state.syncStatus
                        },
                        errorMessage = if (online && state.errorMessage?.contains("Internet unavailable") == true) {
                            null
                        } else state.errorMessage
                    )
                }
                if (online && (!previouslyOnline || !hasCompletedInitialSync || _syncUiState.value.pendingLocalChanges)) {
                    syncWithCloud(showSnackbarOnSuccess = false)
                }
                previouslyOnline = online
            }
        }
    }

    fun notifyExternalLocalChange() {
        markLocalChangeForCloudSync()
    }

    private fun markLocalChangeForCloudSync() {
        if (cloudSyncRepository == null) return
        _syncUiState.update {
            it.copy(
                pendingLocalChanges = true,
                syncStatus = if (!it.isOnline) CloudSyncStatus.OFFLINE else it.syncStatus
            )
        }
        if (!_syncUiState.value.isOnline) return
        debouncedSyncJob?.cancel()
        debouncedSyncJob = viewModelScope.launch {
            delay(3500L)
            syncWithCloud(showSnackbarOnSuccess = false)
        }
    }

    fun syncWithCloud(showSnackbarOnSuccess: Boolean = true) {
        val syncRepo = cloudSyncRepository
        if (syncRepo == null) {
            _syncUiState.update {
                it.copy(
                    syncStatus = CloudSyncStatus.OFFLINE,
                    snackbarMessage = if (showSnackbarOnSuccess) {
                        "Cloud sync is unavailable in this local-only build. Use Export/Import JSON Backup in Profile to save your progress."
                    } else it.snackbarMessage
                )
            }
            return
        }
        if (currentUserId.isBlank()) return
        if (!networkMonitor.isCurrentlyOnline()) {
            _syncUiState.update {
                it.copy(
                    isOnline = false,
                    syncStatus = CloudSyncStatus.OFFLINE,
                    snackbarMessage = if (showSnackbarOnSuccess) {
                        "You are offline. All progress is safely stored on this device and will sync automatically when online."
                    } else it.snackbarMessage
                )
            }
            return
        }

        viewModelScope.launch {
            syncMutex.withLock {
                _syncUiState.update {
                    it.copy(
                        syncStatus = CloudSyncStatus.SYNCING,
                        errorMessage = null
                    )
                }
                try {
                    val pullResult = syncRepo.pullFullSnapshot(currentUserId)
                    val cloudSnapshot = pullResult.getOrElse { error ->
                        _syncUiState.update {
                            it.copy(
                                syncStatus = CloudSyncStatus.ERROR,
                                errorMessage = friendlyCloudErrorMessage(error)
                            )
                        }
                        return@withLock
                    }

                    val mergedCount = repository.mergeCloudSnapshot(cloudSnapshot)
                    val localSnapshot = repository.getLocalSnapshotForCloud()

                    val pushResult = syncRepo.pushLocalSnapshot(
                        userId = currentUserId,
                        email = userEmail,
                        photoUrl = userPhotoUrl,
                        preferences = localSnapshot.preferences,
                        subtopics = localSnapshot.subtopics,
                        plannerTasks = localSnapshot.plannerTasks,
                        mockResults = localSnapshot.mockResults,
                        mistakeNotes = localSnapshot.mistakeNotes,
                        studyLogs = localSnapshot.studyLogs,
                        aiTeacherProgress = localSnapshot.aiTeacherProgress,
                        aiWeakConcepts = localSnapshot.aiWeakConcepts,
                        existingCloud = cloudSnapshot
                    )
                    val uploadedCount = pushResult.getOrElse { error ->
                        _syncUiState.update {
                            it.copy(
                                syncStatus = CloudSyncStatus.ERROR,
                                errorMessage = friendlyCloudErrorMessage(error)
                            )
                        }
                        return@withLock
                    }

                    val syncedAt = System.currentTimeMillis()
                    repository.setLastSyncedEpochMillis(syncedAt)
                    hasCompletedInitialSync = true

                    _syncUiState.update {
                        it.copy(
                            syncStatus = CloudSyncStatus.SYNCED,
                            lastSyncedMillis = syncedAt,
                            pendingLocalChanges = false,
                            errorMessage = null,
                            snackbarMessage = if (showSnackbarOnSuccess) {
                                "Cloud sync complete ($uploadedCount updated, $mergedCount merged)."
                            } else it.snackbarMessage
                        )
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    _syncUiState.update {
                        it.copy(
                            syncStatus = CloudSyncStatus.ERROR,
                            errorMessage = friendlyCloudErrorMessage(e)
                        )
                    }
                }
            }
        }
    }

    suspend fun exportBackupJson(): Result<String> {
        _syncUiState.update { it.copy(isBackupBusy = true, errorMessage = null) }
        return try {
            val payload = repository.exportBackupPayload()
            val json = BackupRestoreManager.serializeToJson(payload)
            _syncUiState.update {
                it.copy(
                    isBackupBusy = false,
                    snackbarMessage = "Backup ready (${payload.subtopicProgress.count { s -> s.isCompleted }} subtopics, ${payload.mockTestResults.size} mock tests)."
                )
            }
            Result.success(json)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            val msg = "Backup export failed: ${e.localizedMessage ?: "unknown error"}"
            _syncUiState.update { it.copy(isBackupBusy = false, errorMessage = msg) }
            Result.failure(e)
        }
    }

    fun restoreBackupJson(rawJson: String) {
        viewModelScope.launch {
            _syncUiState.update { it.copy(isBackupBusy = true, errorMessage = null) }
            val parsed = BackupRestoreManager.deserializeFromJson(rawJson)
            parsed.onSuccess { payload ->
                try {
                    repository.restoreBackupPayload(payload, currentEpochDay())
                    _selectedPlannerDay.value = 1
                    _syncUiState.update {
                        it.copy(
                            isBackupBusy = false,
                            pendingLocalChanges = true,
                            snackbarMessage = "Backup restored (${payload.subtopicProgress.count { s -> s.isCompleted }} completed subtopics, ${payload.mockTestResults.size} mocks)."
                        )
                    }
                    markLocalChangeForCloudSync()
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    _syncUiState.update {
                        it.copy(
                            isBackupBusy = false,
                            errorMessage = "Restore failed safely: ${e.localizedMessage ?: "could not apply backup"}"
                        )
                    }
                }
            }.onFailure { err ->
                _syncUiState.update {
                    it.copy(
                        isBackupBusy = false,
                        errorMessage = err.message ?: "Invalid backup JSON file."
                    )
                }
            }
        }
    }

    fun showTransientMessage(message: String) {
        _syncUiState.update { it.copy(snackbarMessage = message) }
    }

    fun dismissSnackbar() {
        _syncUiState.update { it.copy(snackbarMessage = null) }
    }

    fun dismissError() {
        _syncUiState.update { it.copy(errorMessage = null) }
    }

    suspend fun prepareForSignOut() {
        debouncedSyncJob?.cancel()
        focusTimerJob?.cancel()
        mockTimerJob?.cancel()
    }

    private val baseDataFlow = combine(
        repository.preferencesFlow,
        repository.studyBlocksFlow,
        repository.syllabusTopicsFlow,
        repository.syllabusSubtopicsFlow
    ) { prefs, blocks, topics, subtopics ->
        BaseLocalData(prefs, blocks, topics, subtopics)
    }

    private val assessmentAndPlannerFlow = combine(
        repository.practiceAttemptsFlow,
        repository.mockTestResultsFlow,
        repository.plannerTasksFlow
    ) { attempts, mockResults, plannerTasks ->
        AssessmentAndPlannerData(attempts, mockResults, plannerTasks)
    }

    private val analyticsLocalFlow = combine(
        repository.studySessionLogsFlow,
        repository.mistakeNotesFlow,
        repository.aiTeacherProgressFlow,
        repository.aiWeakConceptsFlow,
        repository.currentAffairsFlow
    ) { logs, mistakes, aiProgress, aiWeak, currentAffairs ->
        AnalyticsLocalData(logs, mistakes, aiProgress, aiWeak, currentAffairs)
    }

    val uiState: StateFlow<BhelUiState> = combine(
        baseDataFlow,
        assessmentAndPlannerFlow,
        analyticsLocalFlow
    ) { base, extra, analyticsLocal ->
        val prefs = base.prefs
        val blocks = base.blocks
        val topics = base.topics
        val subtopics = base.subtopics
        val attempts = extra.attempts
        val mockResults = extra.mockResults
        val plannerTasks = extra.plannerTasks
        val studyLogs = analyticsLocal.studyLogs
        val mistakes = analyticsLocal.mistakes
        val aiProgress = analyticsLocal.aiProgress
        val aiWeakConcepts = analyticsLocal.aiWeakConcepts
        val currentAffairs = analyticsLocal.currentAffairs

        val todayEpochDay = currentEpochDay()
        val daysLeft = max(0, (prefs.targetExamEpochDay - todayEpochDay).toInt())
        val todayKey = currentDayKey()

        val effectiveStartDay = if (prefs.plannerStartEpochDay > 0L) prefs.plannerStartEpochDay else todayEpochDay
        val tasksByDay = plannerTasks.groupBy { it.dayNumber }
            .mapValues { (_, list) -> list.sortedBy { it.sortOrder } }
        val totalDays = max(1, plannerTasks.maxOfOrNull { it.dayNumber } ?: 1)
        val rawStudyDay = max(1, (todayEpochDay - effectiveStartDay + 1L).toInt())
        val currentStudyDay = rawStudyDay.coerceAtMost(totalDays)

        val todayPlannerTasks = tasksByDay[currentStudyDay].orEmpty()
        val plannedMins = if (todayPlannerTasks.isNotEmpty()) {
            todayPlannerTasks.sumOf { it.durationMinutes }
        } else {
            blocks.sumOf { it.durationMinutes }.takeIf { it > 0 } ?: prefs.dailyTargetMinutes
        }
        val completedMins = if (todayPlannerTasks.isNotEmpty()) {
            todayPlannerTasks.filter { it.isCompleted }.sumOf { it.durationMinutes }
        } else {
            blocks.filter { it.isCompleted }.sumOf { it.durationMinutes }
        }
        val dailyPct = if (plannedMins > 0) {
            ((completedMins.toFloat() / plannedMins.toFloat()) * 100f).roundToInt().coerceIn(0, 100)
        } else 0

        val missedCount = plannerTasks.count { !it.isCompleted && it.dayNumber < currentStudyDay }
        val weakRevCount = plannerTasks.count { !it.isCompleted && it.typeEnum == PlannerTaskType.WEAK_REVISION }
        val weeklyTestDays = tasksByDay.entries
            .filter { (_, dayTasks) -> dayTasks.any { it.typeEnum == PlannerTaskType.WEEKLY_TEST } }
            .map { it.key }
            .sorted()

        val topicPracticeScores = attempts.groupBy { it.topicId }.mapValues { (_, topicAttempts) ->
            val latestByQuestion = topicAttempts.distinctBy { it.questionId }
            latestByQuestion.count { it.isCorrect } to latestByQuestion.size
        }

        val subtopicsByTopic = subtopics.groupBy { it.topicId }
            .mapValues { (_, list) -> list.sortedBy { it.sortOrder } }

        val subjectSummaries = BhelSubjects.orderedMainSubjects.map { subjectName ->
            val subjTopics = topics.filter { it.subject == subjectName }
            val subjSubtopics = subtopics.filter { it.subject == subjectName }
            val revDueCount = subjSubtopics.count { it.needsRevision }
            val doneCount = subjSubtopics.count { it.isCompleted && !it.needsRevision }
            val pendingCount = subjSubtopics.count { !it.isCompleted && !it.needsRevision }
            val rawCompleted = subjSubtopics.count { it.isCompleted }
            val pct = if (subjSubtopics.isNotEmpty()) {
                ((rawCompleted.toFloat() / subjSubtopics.size.toFloat()) * 100f).roundToInt()
            } else 0
            SubjectProgressSummary(
                subject = subjectName,
                isTechnical = subjectName == BhelSubjects.ELECTRICAL_ENGINEERING,
                topicCount = subjTopics.size,
                subtopicCount = subjSubtopics.size,
                completedSubtopics = doneCount,
                pendingSubtopics = pendingCount,
                revisionDueSubtopics = revDueCount,
                progressPercent = pct
            )
        }

        val techSubtopics = subtopics.filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
        val techProgress = if (techSubtopics.isNotEmpty()) {
            ((techSubtopics.count { it.isCompleted }.toFloat() / techSubtopics.size.toFloat()) * 100f).roundToInt()
        } else 0

        val overallProgress = if (subtopics.isNotEmpty()) {
            ((subtopics.count { it.isCompleted }.toFloat() / subtopics.size.toFloat()) * 100f).roundToInt()
        } else 0

        val revDueSubCount = subtopics.count { it.needsRevision }
        val doneSubCount = subtopics.count { it.isCompleted && !it.needsRevision }
        val pendingSubCount = subtopics.count { !it.isCompleted && !it.needsRevision }

        val weakAndRev = topics.filter { topic ->
            val topicSubs = subtopicsByTopic[topic.id].orEmpty()
            topic.isWeak || topic.needsRevision || topicSubs.any { it.needsRevision || it.isWeak }
        }.sortedWith(
            compareByDescending<SyllabusTopicEntity> { it.isWeak }
                .thenByDescending { it.needsRevision }
                .thenBy { it.progressPercent }
        )

        val continueTopic = topics.firstOrNull { it.id == prefs.lastTopicId }
            ?: topics.firstOrNull { it.isTechnical && it.progressPercent < 100 }
            ?: topics.firstOrNull()

        val todayLatest = mockResults.firstOrNull { it.dayKey == todayKey }

        val distinctAttempted = attempts.distinctBy { it.questionId }
        val correctCount = attempts.count { it.isCorrect }
        val accuracyPct = if (attempts.isNotEmpty()) {
            ((correctCount.toFloat() / attempts.size) * 100f).roundToInt()
        } else 0

        val analyticsSnapshot = PerformanceAnalyticsEngine.compute(
            todayEpochDay = todayEpochDay,
            dailyTargetMinutes = prefs.dailyTargetMinutes,
            topics = topics,
            subtopics = subtopics,
            plannerTasks = plannerTasks,
            studyLogs = studyLogs,
            attempts = attempts,
            mockResults = mockResults,
            mistakes = mistakes,
            allQuestions = repository.allQuestions
        )

        val (subMasteryMap, topicMasteryMap, overallMasterySummary) = TopicMasteryEngine.computeAll(
            topics = topics,
            subtopics = subtopics,
            aiProgressList = aiProgress,
            weakConcepts = aiWeakConcepts,
            practiceAttempts = attempts
        )

        val electricalPathwaySnapshot = BeginnerToBhelPathwayEngine.compute(
            topics = topics,
            subtopics = subtopics,
            subtopicMasteryById = subMasteryMap,
            topicMasteryById = topicMasteryMap,
            unresolvedWeakConcepts = aiWeakConcepts,
            practiceAttempts = attempts,
            dailyTargetMinutes = prefs.dailyTargetMinutes
        )

        val todayQuestionsSolved = attempts.count { it.dayKey == todayKey }
        val dailyAllocation = StudyPlannerEngine.computeDailyAllocation(prefs.dailyTargetMinutes)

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
            allSubtopics = subtopics,
            subtopicsByTopicId = subtopicsByTopic,
            subjectSummaries = subjectSummaries,
            completedSubtopicsCount = doneSubCount,
            pendingSubtopicsCount = pendingSubCount,
            revisionDueSubtopicsCount = revDueSubCount,
            totalSubtopicsCount = subtopics.size,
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
            mockBlueprints = repository.mockBlueprints,
            plannerTasks = plannerTasks,
            plannerTasksByDay = tasksByDay,
            totalPlannerDays = totalDays,
            currentStudyDay = currentStudyDay,
            plannerStartEpochDay = effectiveStartDay,
            missedTasksCount = missedCount,
            weakRevisionTasksCount = weakRevCount,
            weeklyTestDays = weeklyTestDays,
            topicPracticeScores = topicPracticeScores,
            analytics = analyticsSnapshot,
            subtopicMasteryById = subMasteryMap,
            topicMasteryById = topicMasteryMap,
            overallMastery = overallMasterySummary,
            electricalPathway = electricalPathwaySnapshot,
            currentAffairs = currentAffairs,
            todayQuestionsSolvedCount = todayQuestionsSolved,
            dailyAllocation = dailyAllocation,
            official2025PaperSummary = OfficialPaper2025Repository.analysisSummary,
            allLookupQuestions = repository.allCombinedQuestionsForLookup,
            topicTestPapers = TopicTestPapersRepository.papers
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = BhelUiState(
            allQuestions = repository.allQuestions,
            mockBlueprints = repository.mockBlueprints,
            allLookupQuestions = repository.allCombinedQuestionsForLookup,
            topicTestPapers = TopicTestPapersRepository.papers
        )
    )

    // Home & Personalised Study Planner Actions
    fun setHomeWorkspaceTab(tab: HomeWorkspaceTab) {
        _activeHomeTab.value = tab
    }

    fun setSelectedTopicGroupForTests(groupId: String) {
        _selectedTopicGroupForTests.value = groupId
    }

    fun toggleSprintItemCompleted(sprintId: String) {
        viewModelScope.launch {
            repository.toggleSprintItemCompleted(sprintId)
            markLocalChangeForCloudSync()
        }
    }

    fun selectPlannerDay(dayNumber: Int) {
        val maxDay = uiState.value.totalPlannerDays.coerceAtLeast(1)
        _selectedPlannerDay.value = dayNumber.coerceIn(1, maxDay)
    }

    fun togglePlannerTaskCompleted(task: PlannerTaskEntity) {
        viewModelScope.launch {
            repository.togglePlannerTaskCompleted(
                task = task,
                dayKey = currentDayKey(),
                epochDay = currentEpochDay()
            )
            markLocalChangeForCloudSync()
        }
    }

    fun recordPlannerTaskScore(task: PlannerTaskEntity, correct: Int, total: Int) {
        val studyDay = uiState.value.currentStudyDay
        viewModelScope.launch {
            repository.recordPlannerTaskScore(task, correct, total, studyDay)
            markLocalChangeForCloudSync()
        }
    }

    fun cyclePlannerTaskRevisionStatus(task: PlannerTaskEntity) {
        val next = task.revisionStatusEnum.nextCycle()
        viewModelScope.launch {
            repository.setPlannerTaskRevisionStatus(task, next)
            markLocalChangeForCloudSync()
        }
    }

    fun setPlannerTaskRevisionStatus(task: PlannerTaskEntity, status: PlannerRevisionStatus) {
        viewModelScope.launch {
            repository.setPlannerTaskRevisionStatus(task, status)
            markLocalChangeForCloudSync()
        }
    }

    fun updateDailyStudyTimeMinutes(minutes: Int) {
        val currentDay = uiState.value.currentStudyDay
        viewModelScope.launch {
            repository.updateDailyStudyTimeAndRebalance(minutes, currentDay)
            markLocalChangeForCloudSync()
        }
    }

    fun rescheduleMissedDays() {
        val currentDay = uiState.value.currentStudyDay
        viewModelScope.launch {
            repository.rescheduleMissedDays(currentDay)
            _selectedPlannerDay.value = currentDay
            markLocalChangeForCloudSync()
        }
    }

    fun markSelectedDayMissedAndShift() {
        val day = _selectedPlannerDay.value
        viewModelScope.launch {
            repository.shiftSelectedDayForward(day)
            _selectedPlannerDay.value = day + 1
            markLocalChangeForCloudSync()
        }
    }

    fun syncAutoWeakTopicRevisions() {
        val currentDay = uiState.value.currentStudyDay
        viewModelScope.launch {
            repository.syncAllWeakTopicRevisions(currentDay)
            markLocalChangeForCloudSync()
        }
    }

    fun startPlannerTaskFocusTimer(task: PlannerTaskEntity) {
        focusTimerJob?.cancel()
        val durationSec = (task.durationMinutes.coerceIn(15, 120)) * 60
        _focusTimer.value = ActiveFocusTimer(
            blockId = -1,
            taskId = task.id,
            blockTitle = "${task.topicTitle}: ${task.subtopicTitle}",
            remainingSeconds = durationSec,
            totalSeconds = durationSec,
            isRunning = true
        )
        runFocusTicker()
    }

    // Legacy Study block actions (kept for backwards compatibility)
    fun toggleStudyBlock(block: StudyBlockEntity) {
        viewModelScope.launch {
            repository.toggleStudyBlock(
                block = block,
                completed = !block.isCompleted,
                dayKey = currentDayKey(),
                epochDay = currentEpochDay()
            )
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

    // Focus timer actions (never auto-completes any task or topic!)
    fun startFocusTimer(block: StudyBlockEntity) {
        focusTimerJob?.cancel()
        val durationSec = (block.durationMinutes.coerceAtMost(90)) * 60
        _focusTimer.value = ActiveFocusTimer(
            blockId = block.id,
            taskId = null,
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
        val current = _focusTimer.value
        focusTimerJob?.cancel()
        _focusTimer.value = null
        if (current != null) {
            val elapsedSec = (current.totalSeconds - current.remainingSeconds).coerceAtLeast(0)
            if (elapsedSec >= 60) {
                val mins = (elapsedSec / 60).coerceAtLeast(1)
                viewModelScope.launch {
                    repository.logManualStudySession(
                        minutes = mins,
                        subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                        dayKey = currentDayKey(),
                        epochDay = currentEpochDay(),
                        source = "FOCUS_TIMER"
                    )
                    markLocalChangeForCloudSync()
                }
            }
        }
    }

    fun completeActiveTimerBlock() {
        val current = _focusTimer.value ?: return
        focusTimerJob?.cancel()
        _focusTimer.value = null
        viewModelScope.launch {
            if (current.taskId != null) {
                val task = uiState.value.plannerTasks.firstOrNull { it.id == current.taskId }
                if (task != null && !task.isCompleted) {
                    repository.togglePlannerTaskCompleted(task, currentDayKey(), currentEpochDay())
                    markLocalChangeForCloudSync()
                }
            } else if (current.blockId > 0) {
                val block = uiState.value.studyBlocks.firstOrNull { it.id == current.blockId }
                if (block != null) {
                    repository.toggleStudyBlock(block, true, currentDayKey(), currentEpochDay())
                } else {
                    repository.toggleStudyBlockById(current.blockId, true)
                }
                markLocalChangeForCloudSync()
            }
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
                    // Never auto-mark any topic or task complete — wait for explicit user confirmation!
                    _focusTimer.value = current.copy(remainingSeconds = 0, isRunning = false)
                    break
                } else {
                    _focusTimer.value = current.copy(remainingSeconds = current.remainingSeconds - 1)
                }
            }
        }
    }

    // Learn & Syllabus 3-level navigation (Pathway / Subjects -> Topics -> Subtopic Page)
    fun setLearnWorkspaceSection(section: LearnWorkspaceSection) {
        _activeLearnSection.value = section
    }

    fun openLearningPathway() {
        _selectedSubjectForLearn.value = null
        _selectedTopicForLearn.value = null
        _selectedSubtopicForLearn.value = null
        _activeLearnSection.value = LearnWorkspaceSection.PATHWAY
    }

    fun openSubjectInLearn(subject: String?) {
        _activeLearnSection.value = LearnWorkspaceSection.LEARN
        _selectedSubjectForLearn.value = subject
        _selectedTopicForLearn.value = null
        _selectedSubtopicForLearn.value = null
    }

    fun openTopicInLearn(topicId: String) {
        val topic = uiState.value.syllabusTopics.firstOrNull { it.id == topicId }
        if (topic != null) {
            _selectedSubjectForLearn.value = topic.subject
        }
        _activeLearnSection.value = LearnWorkspaceSection.LEARN
        _selectedTopicForLearn.value = topicId
        _selectedSubtopicForLearn.value = null
        viewModelScope.launch {
            repository.setLastTopicId(topicId)
        }
    }

    fun openSubtopicInLearn(subtopicId: String) {
        val sub = uiState.value.allSubtopics.firstOrNull { it.id == subtopicId }
        if (sub != null) {
            _selectedSubjectForLearn.value = sub.subject
            _selectedTopicForLearn.value = sub.topicId
        }
        _activeLearnSection.value = LearnWorkspaceSection.LEARN
        _selectedSubtopicForLearn.value = subtopicId
    }

    fun closeSubtopicDetail() {
        _selectedSubtopicForLearn.value = null
    }

    fun closeTopicDetail() {
        _selectedSubtopicForLearn.value = null
        _selectedTopicForLearn.value = null
    }

    fun toggleSubtopicCompleted(subtopic: SyllabusSubtopicEntity) {
        viewModelScope.launch {
            repository.toggleSubtopicCompleted(subtopic)
            markLocalChangeForCloudSync()
        }
    }

    fun toggleSubtopicRevisionDue(subtopic: SyllabusSubtopicEntity) {
        viewModelScope.launch {
            repository.setSubtopicRevisionDue(subtopic, !subtopic.needsRevision)
            markLocalChangeForCloudSync()
        }
    }

    fun markSubtopicRevised(subtopic: SyllabusSubtopicEntity) {
        viewModelScope.launch {
            repository.markSubtopicRevised(subtopic)
            markLocalChangeForCloudSync()
        }
    }

    fun toggleSubtopicWeak(subtopic: SyllabusSubtopicEntity) {
        val currentDay = uiState.value.currentStudyDay
        viewModelScope.launch {
            repository.setSubtopicWeak(subtopic, !subtopic.isWeak, currentDay)
            markLocalChangeForCloudSync()
        }
    }

    fun toggleSubtopicBookmark(subtopic: SyllabusSubtopicEntity) {
        viewModelScope.launch {
            repository.setSubtopicBookmarked(subtopic, !subtopic.isBookmarked)
            markLocalChangeForCloudSync()
        }
    }

    fun saveSubtopicNotes(subtopicId: String, notes: String) {
        viewModelScope.launch {
            repository.saveSubtopicNotes(subtopicId, notes)
            markLocalChangeForCloudSync()
        }
    }

    fun toggleWholeTopicCompleted(topic: SyllabusTopicEntity) {
        viewModelScope.launch {
            val markDone = topic.progressPercent < 100
            repository.toggleWholeTopicCompleted(topic.id, markDone)
            markLocalChangeForCloudSync()
        }
    }

    fun updateTopicProgress(topicId: String, progressPercent: Int) {
        viewModelScope.launch {
            repository.updateTopicProgress(topicId, progressPercent)
            markLocalChangeForCloudSync()
        }
    }

    fun toggleTopicWeak(topicId: String, isWeak: Boolean) {
        val currentDay = uiState.value.currentStudyDay
        viewModelScope.launch {
            repository.setTopicWeakFlag(topicId, isWeak, currentDay)
            markLocalChangeForCloudSync()
        }
    }

    fun toggleTopicRevision(topicId: String, needsRevision: Boolean) {
        viewModelScope.launch {
            repository.setTopicRevisionFlag(topicId, needsRevision)
            markLocalChangeForCloudSync()
        }
    }

    // Practice actions
    fun setPracticeFilter(subject: String, weakOnly: Boolean = false) {
        _practiceFilterSubject.value = subject
        _practiceWeakOnly.value = weakOnly
    }

    fun submitPracticeAnswer(
        question: PracticeQuestion,
        selectedIndex: Int,
        responseTimeSeconds: Int = 0
    ) {
        val currentDay = uiState.value.currentStudyDay
        viewModelScope.launch {
            repository.recordPracticeAttempt(
                question = question,
                selectedIndex = selectedIndex,
                responseTimeSeconds = responseTimeSeconds,
                dayKey = currentDayKey(),
                source = "PRACTICE",
                currentStudyDay = currentDay
            )
            markLocalChangeForCloudSync()
        }
    }

    // Stage 6 Analytics, Study Hours Log, & Mistake Notebook Retest actions
    fun logManualStudyMinutes(minutes: Int, subject: String) {
        if (minutes <= 0) return
        viewModelScope.launch {
            repository.logManualStudySession(
                minutes = minutes,
                subject = subject,
                dayKey = currentDayKey(),
                epochDay = currentEpochDay(),
                source = "MANUAL_LOG"
            )
            markLocalChangeForCloudSync()
        }
    }

    fun saveMistakePersonalNote(questionId: String, note: String) {
        viewModelScope.launch {
            repository.saveMistakePersonalNote(questionId, note)
            markLocalChangeForCloudSync()
        }
    }

    fun scheduleRecommendedRevision(topicId: String) {
        val currentDay = uiState.value.currentStudyDay
        viewModelScope.launch {
            repository.setTopicRevisionFlag(topicId, true)
            repository.ensureAutoWeakRevisionForTopic(topicId = topicId, targetDay = currentDay)
            markLocalChangeForCloudSync()
        }
    }

    fun startMistakeRetest(onlyRepeated: Boolean = false, singleQuestionId: String? = null) {
        val entries = uiState.value.analytics.mistakeEntries
        val targetQuestions = when {
            singleQuestionId != null -> entries.filter { it.question.id == singleQuestionId }.map { it.question }
            onlyRepeated -> entries.filter { !it.note.isResolved && it.isRepeated }.map { it.question }
            else -> entries.filter { !it.note.isResolved }.map { it.question }
        }.ifEmpty {
            if (singleQuestionId != null) emptyList() else entries.map { it.question }
        }
        if (targetQuestions.isEmpty()) return

        val title = when {
            singleQuestionId != null -> "Single Mistake Retest"
            onlyRepeated -> "Repeated Mistakes Retest (${targetQuestions.size} Qs)"
            else -> "Mistake Notebook Retest (${targetQuestions.size} Qs)"
        }
        _activeMistakeRetest.value = ActiveMistakeRetestSession(
            title = title,
            questions = targetQuestions,
            currentIndex = 0,
            answers = emptyMap(),
            responseTimes = emptyMap(),
            isFinished = false
        )
    }

    fun submitMistakeRetestAnswer(
        question: PracticeQuestion,
        selectedIndex: Int,
        responseTimeSeconds: Int
    ) {
        _activeMistakeRetest.update { session ->
            if (session == null || session.isFinished) return@update session
            session.copy(
                answers = session.answers + (question.id to selectedIndex),
                responseTimes = session.responseTimes + (question.id to responseTimeSeconds.coerceAtLeast(1))
            )
        }
        val currentDay = uiState.value.currentStudyDay
        viewModelScope.launch {
            repository.recordPracticeAttempt(
                question = question,
                selectedIndex = selectedIndex,
                responseTimeSeconds = responseTimeSeconds.coerceAtLeast(1),
                dayKey = currentDayKey(),
                source = "MISTAKE_RETEST",
                currentStudyDay = currentDay
            )
            markLocalChangeForCloudSync()
        }
    }

    fun advanceMistakeRetest() {
        _activeMistakeRetest.update { session ->
            if (session == null) return@update null
            if (session.currentIndex < session.questions.lastIndex) {
                session.copy(currentIndex = session.currentIndex + 1)
            } else {
                session.copy(isFinished = true)
            }
        }
    }

    fun previousMistakeRetest() {
        _activeMistakeRetest.update { session ->
            if (session == null) return@update null
            session.copy(currentIndex = (session.currentIndex - 1).coerceAtLeast(0))
        }
    }

    fun closeMistakeRetest() {
        _activeMistakeRetest.value = null
    }

    // Mock Test Simulator actions
    fun startMockTest(blueprint: MockTestBlueprint) {
        mockTimerJob?.cancel()
        mockSubmissionGuard.resetSession()
        _reviewingSavedMock.value = null
        val prefs = uiState.value.preferences
        val configuredBlueprint = blueprint.copy(
            durationMinutes = if (blueprint.id == "full_bhel_150") {
                prefs.examDurationMinutes
            } else {
                blueprint.durationMinutes
            },
            positiveMark = prefs.positiveMark,
            negativeMark = prefs.negativeMark
        )
        val selectedQuestions = ExamScoringEngine.buildExamPaper(configuredBlueprint, repository.allQuestions)
        val totalSec = configuredBlueprint.durationMinutes * 60
        _activeMock.value = ActiveMockSession(
            attemptKey = "attempt_${UUID.randomUUID().toString().replace("-", "").take(20)}",
            blueprint = configuredBlueprint,
            questions = selectedQuestions,
            currentIndex = 0,
            answers = emptyMap(),
            markedForReview = emptySet(),
            questionTimesSeconds = emptyMap(),
            remainingSeconds = totalSec,
            totalSeconds = totalSec,
            isSubmitting = false,
            isSubmitted = false,
            lastResult = null,
            scoreReport = null
        )
        runMockTicker()
    }

    /**
     * Launches the authentic 150-question BHEL ST Electrical Official Paper (11 Apr 2025, Shift 1)
     * as a real timed CBT mock exam using the user's configured duration and marking scheme.
     */
    fun startOfficial2025PaperMock() {
        mockTimerJob?.cancel()
        mockSubmissionGuard.resetSession()
        _reviewingSavedMock.value = null
        val prefs = uiState.value.preferences
        val blueprint = MockTestBlueprint(
            id = "official_2025_shift1_150",
            title = "Official Paper: 11 Apr 2025 Shift 1 (150 Qs)",
            subtitle = "Authentic BHEL ST Electrical Paper · 100 Tech + 20 Reas + 10 GK + 20 Eng",
            durationMinutes = prefs.examDurationMinutes,
            questionCount = 150,
            category = MockTestCategory.OFFICIAL_PYQ,
            positiveMark = prefs.positiveMark,
            negativeMark = prefs.negativeMark
        )
        val officialQuestions = OfficialPaper2025Repository.practiceQuestionsForMock
        val totalSec = blueprint.durationMinutes * 60
        _activeMock.value = ActiveMockSession(
            attemptKey = "attempt_pyq2025_${UUID.randomUUID().toString().replace("-", "").take(16)}",
            blueprint = blueprint,
            questions = officialQuestions,
            currentIndex = 0,
            answers = emptyMap(),
            markedForReview = emptySet(),
            questionTimesSeconds = emptyMap(),
            remainingSeconds = totalSec,
            totalSeconds = totalSec,
            isSubmitting = false,
            isSubmitted = false,
            lastResult = null,
            scoreReport = null
        )
        runMockTicker()
    }

    fun startSectionalMock(subject: String) {
        val (title, qCount, mins) = when (subject) {
            BhelSubjects.REASONING -> Triple("Sectional Test · Reasoning (20 Qs)", 20, 20)
            BhelSubjects.ENGLISH -> Triple("Sectional Test · General English (20 Qs)", 20, 15)
            BhelSubjects.GENERAL_KNOWLEDGE -> Triple("Sectional Test · General Knowledge (10 Qs)", 10, 10)
            else -> Triple("Sectional Test · Electrical Core (50 Qs)", 50, 50)
        }
        val blueprint = MockTestBlueprint(
            id = "sectional_${subject.lowercase(Locale.US).replace(" ", "_")}",
            title = title,
            subtitle = "BHEL ST Sectional Timed Drill · Configurable Marking",
            durationMinutes = mins,
            questionCount = qCount,
            category = MockTestCategory.SECTIONAL_TEST,
            subjectsFilter = setOf(subject)
        )
        startMockTest(blueprint)
    }

    /**
     * Launches a dedicated Topic Test Paper (e.g., DC Machines Paper 1 / Paper 2) in strict
     * exam mode: exact paper order, answers strictly hidden until submission, and user-editable duration.
     */
    fun startTopicTestPaper(paperId: String, customDurationMinutes: Int? = null) {
        val paper = TopicTestPapersRepository.getPaperById(paperId) ?: return
        mockTimerJob?.cancel()
        mockSubmissionGuard.resetSession()
        _reviewingSavedMock.value = null
        val prefs = uiState.value.preferences
        val safeMinutes = (customDurationMinutes ?: paper.defaultDurationMinutes).coerceIn(1, 180)
        val blueprint = MockTestBlueprint(
            id = paper.id,
            title = paper.title,
            subtitle = paper.subtitle,
            durationMinutes = safeMinutes,
            questionCount = paper.questions.size,
            positiveMark = prefs.positiveMark,
            negativeMark = prefs.negativeMark,
            topicIdFilter = paper.questions.firstOrNull()?.topicId,
            category = MockTestCategory.TOPIC_TEST
        )
        val totalSec = safeMinutes * 60
        _activeMock.value = ActiveMockSession(
            attemptKey = "attempt_topic_${UUID.randomUUID().toString().replace("-", "").take(16)}",
            blueprint = blueprint,
            questions = paper.questions,
            currentIndex = 0,
            answers = emptyMap(),
            markedForReview = emptySet(),
            questionTimesSeconds = emptyMap(),
            remainingSeconds = totalSec,
            totalSeconds = totalSec,
            isSubmitting = false,
            isSubmitted = false,
            lastResult = null,
            scoreReport = null
        )
        runMockTicker()
    }

    fun updateExamConfiguration(
        durationMinutes: Int,
        positiveMark: Float,
        negativeMark: Float,
        dailyQuestionTarget: Int
    ) {
        viewModelScope.launch {
            repository.setExamConfiguration(
                durationMinutes = durationMinutes,
                positiveMark = positiveMark,
                negativeMark = negativeMark,
                dailyQuestionTarget = dailyQuestionTarget
            )
            showTransientMessage("2027 Exam settings saved (${durationMinutes}m · +$positiveMark / −$negativeMark · $dailyQuestionTarget Q/day).")
            markLocalChangeForCloudSync()
        }
    }

    fun saveCurrentAffair(
        title: String,
        summary: String,
        category: String,
        dateLabel: String,
        sourceTag: String
    ) {
        viewModelScope.launch {
            repository.upsertCurrentAffair(title, summary, category, dateLabel, sourceTag)
            showTransientMessage("Dated Current Affairs note saved.")
        }
    }

    fun deleteCurrentAffair(id: String) {
        viewModelScope.launch {
            repository.deleteCurrentAffair(id)
        }
    }

    fun flagSubtopicRevisionFromLesson(subtopicId: String, topicId: String) {
        val currentDay = uiState.value.currentStudyDay
        viewModelScope.launch {
            repository.flagSubtopicRevisionFromLesson(subtopicId, topicId, currentDay)
            showTransientMessage("Added to Revision Due & Weak-Area Planner.")
            markLocalChangeForCloudSync()
        }
    }

    private fun runMockTicker() {
        mockTimerJob?.cancel()
        mockTimerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val session = _activeMock.value ?: break
                if (session.isSubmitted || session.isSubmitting) break
                val currentQId = session.questions.getOrNull(session.currentIndex)?.id
                if (session.remainingSeconds <= 1) {
                    if (currentQId != null) {
                        _activeMock.update { s ->
                            if (s == null || s.isSubmitted || s.isSubmitting) s else s.copy(
                                questionTimesSeconds = s.questionTimesSeconds + (currentQId to ((s.questionTimesSeconds[currentQId] ?: 0) + 1))
                            )
                        }
                    }
                    submitMockTest(autoSubmitted = true)
                    break
                } else {
                    _activeMock.update { s ->
                        if (s == null || s.isSubmitted || s.isSubmitting) s else {
                            val updatedTimes = if (currentQId != null) {
                                s.questionTimesSeconds + (currentQId to ((s.questionTimesSeconds[currentQId] ?: 0) + 1))
                            } else s.questionTimesSeconds
                            s.copy(
                                remainingSeconds = s.remainingSeconds - 1,
                                questionTimesSeconds = updatedTimes
                            )
                        }
                    }
                }
            }
        }
    }

    fun selectMockAnswer(questionId: String, optionIndex: Int) {
        _activeMock.update { session ->
            if (session == null || session.isSubmitted || session.isSubmitting) return@update session
            session.copy(answers = session.answers + (questionId to optionIndex))
        }
    }

    fun clearMockAnswer(questionId: String) {
        _activeMock.update { session ->
            if (session == null || session.isSubmitted || session.isSubmitting) return@update session
            session.copy(answers = session.answers - questionId)
        }
    }

    fun toggleMockReviewFlag(questionId: String) {
        _activeMock.update { session ->
            if (session == null || session.isSubmitted || session.isSubmitting) return@update session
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

    fun submitMockTest(autoSubmitted: Boolean = false) {
        val session = _activeMock.value ?: return
        if (session.isSubmitted || session.isSubmitting) return
        // Atomic lock prevents rapid double-taps or timer auto-submit + manual tap race
        if (!mockSubmissionGuard.tryAcquire(session.attemptKey)) return

        mockTimerJob?.cancel()
        _activeMock.update { it?.copy(isSubmitting = true) }

        val report = ExamScoringEngine.evaluate(
            questions = session.questions,
            answers = session.answers,
            positiveMark = session.blueprint.positiveMark,
            negativeMark = session.blueprint.negativeMark
        )
        val elapsedSec = if (autoSubmitted) {
            session.totalSeconds
        } else {
            (session.totalSeconds - session.remainingSeconds).coerceAtLeast(1)
        }

        val result = MockTestResultEntity(
            attemptKey = session.attemptKey,
            testId = session.blueprint.id,
            testTitle = session.blueprint.title,
            totalQuestions = report.totalQuestions,
            correctCount = report.correctCount,
            wrongCount = report.incorrectCount,
            unattemptedCount = report.unansweredCount,
            netScore = report.netScore,
            maxScore = report.maxScore,
            negativeMarksDeducted = report.negativeMarksDeducted,
            accuracyPercent = report.accuracyPercent,
            durationSeconds = elapsedSec,
            dayKey = currentDayKey(),
            questionIdsSerialized = ExamScoringEngine.serializeIdList(session.questions.map { it.id }),
            answersSerialized = ExamScoringEngine.serializeAnswers(session.answers),
            markedForReviewSerialized = ExamScoringEngine.serializeIdList(session.markedForReview),
            autoSubmitted = autoSubmitted
        )

        _activeMock.value = session.copy(
            remainingSeconds = if (autoSubmitted) 0 else session.remainingSeconds,
            isSubmitting = false,
            isSubmitted = true,
            lastResult = result,
            scoreReport = report
        )

        val currentDay = uiState.value.currentStudyDay
        val todayEpoch = currentEpochDay()
        viewModelScope.launch {
            try {
                val persisted = repository.saveMockTestResult(
                    result = result,
                    questions = session.questions,
                    answers = session.answers,
                    questionTimesSeconds = session.questionTimesSeconds,
                    wrongTopicIds = report.wrongTopicIds,
                    epochDay = todayEpoch,
                    currentStudyDay = currentDay
                )
                if (persisted) {
                    markLocalChangeForCloudSync()
                }
            } finally {
                mockSubmissionGuard.releaseInFlight()
            }
        }
    }

    fun exitMockSession() {
        mockTimerJob?.cancel()
        mockSubmissionGuard.resetSession()
        _activeMock.value = null
    }

    fun openSavedMockReview(result: MockTestResultEntity) {
        _reviewingSavedMock.value = result
    }

    fun closeSavedMockReview() {
        _reviewingSavedMock.value = null
    }

    // Preferences & Profile actions
    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch {
            repository.setThemeMode(mode)
            markLocalChangeForCloudSync()
        }
    }

    fun toggleQuickTheme(currentlyDark: Boolean) {
        setThemeMode(if (currentlyDark) ThemeMode.LIGHT else ThemeMode.DARK)
    }

    fun updateCandidateName(name: String) {
        viewModelScope.launch {
            repository.setCandidateName(name)
            markLocalChangeForCloudSync()
        }
    }

    fun shiftExamDateDays(deltaDays: Int) {
        val currentTarget = uiState.value.preferences.targetExamEpochDay
        val minTarget = currentEpochDay() + 1L
        val next = (currentTarget + deltaDays).coerceAtLeast(minTarget)
        viewModelScope.launch {
            repository.setTargetExamEpochDay(next)
            markLocalChangeForCloudSync()
        }
    }

    fun setExamPresetDaysFromToday(daysAhead: Int) {
        val next = currentEpochDay() + daysAhead.coerceAtLeast(7)
        viewModelScope.launch {
            repository.setTargetExamEpochDay(next)
            markLocalChangeForCloudSync()
        }
    }

    fun updateDailyTargetHours(hours: Int) {
        updateDailyStudyTimeMinutes(hours * 60)
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            repository.resetAllUserProgress(currentEpochDay())
            _selectedPlannerDay.value = 1
            showTransientMessage("Local study progress has been reset.")
            markLocalChangeForCloudSync()
        }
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

        fun formatShortDate(epochDay: Long): String {
            val sdf = SimpleDateFormat("dd MMM", Locale.US)
            sdf.timeZone = TimeZone.getTimeZone("UTC")
            return sdf.format(Date(epochDay * MILLIS_PER_DAY))
        }

        fun formatDurationClock(totalSeconds: Int): String {
            val clamped = totalSeconds.coerceAtLeast(0)
            val mins = clamped / 60
            val secs = clamped % 60
            return String.format(Locale.US, "%02d:%02d", mins, secs)
        }

        fun formatExamClock(totalSeconds: Int): String {
            val clamped = totalSeconds.coerceAtLeast(0)
            val hours = clamped / 3600
            val mins = (clamped % 3600) / 60
            val secs = clamped % 60
            return if (hours > 0) {
                String.format(Locale.US, "%02d:%02d:%02d", hours, mins, secs)
            } else {
                String.format(Locale.US, "%02d:%02d", mins, secs)
            }
        }
    }
}
