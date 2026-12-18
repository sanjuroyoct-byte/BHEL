package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.Assignment
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.R
import com.example.data.cloud.CloudSyncStatus
import com.example.data.model.AiLessonStep
import com.example.ui.screens.AiTeacherScreen
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.MockTestScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.PracticeWorkspaceMode
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.StudyPlannerScreen
import com.example.ui.theme.BhelTheme

object BhelRoutes {
    const val HOME = "home"
    const val LEARN = "learn"
    const val PRACTICE = "practice"
    const val MOCK_TEST = "mock_test"
    const val PERFORMANCE = "performance"
    const val PROFILE = "profile"
    const val AI_TEACHER = "ai_teacher"
}

private data class BhelNavDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val topTitle: String
)

private val TopLevelDestinations = listOf(
    BhelNavDestination(
        route = BhelRoutes.HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        topTitle = "BHEL ST 2027"
    ),
    BhelNavDestination(
        route = BhelRoutes.LEARN,
        labelRes = R.string.nav_learn,
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        topTitle = "Lessons & Syllabus"
    ),
    BhelNavDestination(
        route = BhelRoutes.PRACTICE,
        labelRes = R.string.nav_practice,
        selectedIcon = Icons.Filled.Quiz,
        unselectedIcon = Icons.Outlined.Quiz,
        topTitle = "Practice MCQs"
    ),
    BhelNavDestination(
        route = BhelRoutes.MOCK_TEST,
        labelRes = R.string.nav_mock_test,
        selectedIcon = Icons.Filled.Assignment,
        unselectedIcon = Icons.Outlined.Assignment,
        topTitle = "TESTS"
    ),
    BhelNavDestination(
        route = BhelRoutes.PERFORMANCE,
        labelRes = R.string.nav_performance,
        selectedIcon = Icons.Filled.Analytics,
        unselectedIcon = Icons.Outlined.Analytics,
        topTitle = "Performance"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BhelAppShell(
    viewModel: BhelPrepViewModel,
    aiTeacherViewModel: AiTeacherViewModel,
    isDarkTheme: Boolean,
    onSignOut: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val aiUiState by aiTeacherViewModel.uiState.collectAsStateWithLifecycle()
    val syncUiState by viewModel.syncUiState.collectAsStateWithLifecycle()
    val focusTimer by viewModel.focusTimer.collectAsStateWithLifecycle()
    val activeHomeTab by viewModel.activeHomeTab.collectAsStateWithLifecycle()
    val selectedPlannerDay by viewModel.selectedPlannerDay.collectAsStateWithLifecycle()
    val activeLearnSection by viewModel.activeLearnSection.collectAsStateWithLifecycle()
    val selectedLearnSubject by viewModel.selectedSubjectForLearn.collectAsStateWithLifecycle()
    val selectedLearnTopicId by viewModel.selectedTopicForLearn.collectAsStateWithLifecycle()
    val selectedLearnSubtopicId by viewModel.selectedSubtopicForLearn.collectAsStateWithLifecycle()
    val practiceSubject by viewModel.practiceFilterSubject.collectAsStateWithLifecycle()
    val practiceWeakOnly by viewModel.practiceWeakOnly.collectAsStateWithLifecycle()
    val selectedTopicGroupForTests by viewModel.selectedTopicGroupForTests.collectAsStateWithLifecycle()
    val activeMock by viewModel.activeMock.collectAsStateWithLifecycle()
    val reviewingSavedMock by viewModel.reviewingSavedMock.collectAsStateWithLifecycle()
    val activeMistakeRetest by viewModel.activeMistakeRetest.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(syncUiState.snackbarMessage) {
        val message = syncUiState.snackbarMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(
            message = message,
            duration = SnackbarDuration.Short
        )
        viewModel.dismissSnackbar()
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: BhelRoutes.HOME
    val currentDest = TopLevelDestinations.firstOrNull { it.route == currentRoute } ?: TopLevelDestinations.first()
    val isAiTeacherRoute = currentRoute == BhelRoutes.AI_TEACHER
    val isProfileRoute = currentRoute == BhelRoutes.PROFILE
    var practiceWorkspaceMode by remember { mutableStateOf(PracticeWorkspaceMode.PRACTICE_BANK) }

    fun navigateToTab(route: String) {
        if (route != currentRoute) {
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    fun openAiTeacher(subtopicId: String? = null, stepNumber: Int? = null) {
        if (subtopicId != null) {
            val sub = uiState.allSubtopics.firstOrNull { it.id == subtopicId }
            val top = sub?.let { s -> uiState.syllabusTopics.firstOrNull { it.id == s.topicId } }
            if (sub != null && top != null) {
                aiTeacherViewModel.openSubtopic(
                    subtopic = sub,
                    topic = top,
                    forceStep = stepNumber?.let { AiLessonStep.fromNumber(it) }
                )
            }
        }
        if (currentRoute != BhelRoutes.AI_TEACHER) {
            navController.navigate(BhelRoutes.AI_TEACHER) {
                launchSingleTop = true
            }
        }
    }

    val ext = BhelTheme.extendedColors

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                Column {
                    TopAppBar(
                        title = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(ext.heroStart),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Bolt,
                                        contentDescription = null,
                                        tint = ext.tealAccent,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Column {
                                    Text(
                                        text = when {
                                            isAiTeacherRoute -> stringResource(id = R.string.nav_ai_teacher)
                                            isProfileRoute -> "Profile & 2027 Settings"
                                            else -> currentDest.topTitle
                                        },
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = when {
                                            isAiTeacherRoute -> "1-on-1 Beginner Electrical Tutor"
                                            isProfileRoute -> uiState.preferences.examNotificationLabel
                                            else -> "BHEL ST Electrical · Advt. 03/2026"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ext.tealAccent,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        },
                        actions = {
                            IconButton(
                                onClick = { openAiTeacher() },
                                modifier = Modifier.testTag("top_bar_ai_teacher_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = stringResource(id = R.string.cd_open_ai_teacher),
                                    tint = if (isAiTeacherRoute) ext.tealAccent else MaterialTheme.colorScheme.primary
                                )
                            }
                            IconButton(
                                onClick = { viewModel.syncWithCloud(showSnackbarOnSuccess = true) },
                                enabled = syncUiState.syncStatus != CloudSyncStatus.SYNCING,
                                modifier = Modifier.testTag("top_bar_sync_button")
                            ) {
                                val (syncIcon, syncTint, syncDesc) = when {
                                    !syncUiState.isOnline || syncUiState.syncStatus == CloudSyncStatus.OFFLINE -> Triple(
                                        Icons.Filled.CloudOff,
                                        ext.warning,
                                        if (!syncUiState.isOnline) {
                                            "Offline mode — local progress active"
                                        } else {
                                            "Local-only build — cloud sync unavailable"
                                        }
                                    )
                                    syncUiState.syncStatus == CloudSyncStatus.SYNCING -> Triple(
                                        Icons.Filled.CloudSync,
                                        ext.tealAccent,
                                        "Syncing progress with cloud"
                                    )
                                    syncUiState.syncStatus == CloudSyncStatus.ERROR -> Triple(
                                        Icons.Filled.ErrorOutline,
                                        ext.danger,
                                        "Cloud sync error — tap to retry"
                                    )
                                    else -> Triple(
                                        Icons.Filled.CloudDone,
                                        ext.tealAccent,
                                        "Synced with cloud — tap to sync now"
                                    )
                                }
                                Icon(
                                    imageVector = syncIcon,
                                    contentDescription = syncDesc,
                                    tint = syncTint
                                )
                            }
                            IconButton(
                                onClick = { viewModel.toggleQuickTheme(isDarkTheme) },
                                modifier = Modifier.testTag("top_bar_theme_toggle")
                            ) {
                                Icon(
                                    imageVector = if (isDarkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                                    contentDescription = stringResource(id = R.string.cd_toggle_theme),
                                    tint = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            IconButton(
                                onClick = {
                                    if (isProfileRoute) {
                                        navController.popBackStack()
                                    } else {
                                        navController.navigate(BhelRoutes.PROFILE) {
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                modifier = Modifier.testTag("top_bar_profile_button")
                            ) {
                                Icon(
                                    imageVector = if (isProfileRoute) Icons.Filled.Person else Icons.Outlined.Person,
                                    contentDescription = stringResource(id = R.string.cd_open_profile),
                                    tint = if (isProfileRoute) ext.tealAccent else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    )
                    HorizontalDivider(thickness = 1.dp, color = ext.cardBorder)
                    SyncStatusBanner(
                        syncUiState = syncUiState,
                        onRetrySync = { viewModel.syncWithCloud(showSnackbarOnSuccess = true) },
                        onDismissError = viewModel::dismissError
                    )
                }
            },
            bottomBar = {
                if (!useNavRail) {
                    Column {
                        HorizontalDivider(thickness = 1.dp, color = ext.cardBorder)
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 0.dp,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            TopLevelDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                val label = stringResource(id = dest.labelRes)
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateToTab(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = ext.onTealSurface,
                                        selectedTextColor = ext.tealAccent,
                                        indicatorColor = ext.tealSurface,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag("nav_item_${dest.route}")
                                )
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        Spacer(modifier = Modifier.size(8.dp))
                        TopLevelDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            val label = stringResource(id = dest.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = ext.onTealSurface,
                                    selectedTextColor = ext.tealAccent,
                                    indicatorColor = ext.tealSurface
                                ),
                                modifier = Modifier.testTag("rail_item_${dest.route}")
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .width(1.dp)
                            .background(ext.cardBorder)
                    )
                }

                if (uiState.isLoading) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.padding(24.dp)
                        ) {
                            CircularProgressIndicator(color = ext.tealAccent)
                            Text(
                                text = "Preparing your BHEL ST 2027 workspace...",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                NavHost(
                    navController = navController,
                    startDestination = BhelRoutes.HOME,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(BhelRoutes.HOME) {
                        Column(modifier = Modifier.fillMaxSize()) {
                            HomeWorkspaceToggleBar(
                                activeTab = activeHomeTab,
                                missedCount = uiState.missedTasksCount,
                                activeMistakesCount = uiState.analytics.activeMistakeCount,
                                onSelectTab = viewModel::setHomeWorkspaceTab
                            )
                            HorizontalDivider(thickness = 1.dp, color = ext.cardBorder)

                            when (activeHomeTab) {
                                HomeWorkspaceTab.DASHBOARD -> {
                                    DashboardScreen(
                                        uiState = uiState,
                                        focusTimer = focusTimer,
                                        onContinueLearning = { topicId ->
                                            viewModel.openTopicInLearn(topicId)
                                            navigateToTab(BhelRoutes.LEARN)
                                        },
                                        onToggleBlock = viewModel::toggleStudyBlock,
                                        onStartBlockTimer = viewModel::startFocusTimer,
                                        onToggleTimerPause = viewModel::toggleFocusTimerPause,
                                        onCompleteTimerBlock = viewModel::completeActiveTimerBlock,
                                        onStopTimer = viewModel::stopFocusTimer,
                                        onAddStudyBlock = viewModel::addCustomStudyBlock,
                                        onResetTodayPlan = viewModel::resetTodayStudyPlan,
                                        onOpenLearnTab = {
                                            viewModel.openSubjectInLearn(null)
                                            navigateToTab(BhelRoutes.LEARN)
                                        },
                                        onOpenLearnSubtopic = { subtopicId ->
                                            viewModel.openSubtopicInLearn(subtopicId)
                                            navigateToTab(BhelRoutes.LEARN)
                                        },
                                        onOpenTopicDetail = { topicId ->
                                            viewModel.openTopicInLearn(topicId)
                                            navigateToTab(BhelRoutes.LEARN)
                                        },
                                        onOpenPracticeWeak = { subject ->
                                            viewModel.setPracticeFilter(subject, weakOnly = false)
                                            navigateToTab(BhelRoutes.PRACTICE)
                                        },
                                        onOpenMockTestTab = { navigateToTab(BhelRoutes.MOCK_TEST) },
                                        onOpenFullPlanner = {
                                            viewModel.selectPlannerDay(uiState.currentStudyDay)
                                            viewModel.setHomeWorkspaceTab(HomeWorkspaceTab.PLANNER)
                                        },
                                        onTogglePlannerTask = viewModel::togglePlannerTaskCompleted,
                                        onRecordPlannerTaskScore = viewModel::recordPlannerTaskScore,
                                        onCyclePlannerRevision = viewModel::cyclePlannerTaskRevisionStatus,
                                        onStartPlannerTimer = viewModel::startPlannerTaskFocusTimer,
                                        onUpdateDailyStudyMinutes = viewModel::updateDailyStudyTimeMinutes,
                                        aiMasteredCount = uiState.overallMastery.masteredCount,
                                        aiWeakConceptsCount = aiUiState.unresolvedWeakConcepts.size,
                                        onOpenAiTeacher = { openAiTeacher() },
                                        onOpenAiTeacherAction = { subId, stepNum -> openAiTeacher(subId, stepNum) },
                                        onOpenLearningPathway = {
                                            viewModel.openLearningPathway()
                                            navigateToTab(BhelRoutes.LEARN)
                                        },
                                        onOpenPreviousPaper = {
                                            practiceWorkspaceMode = PracticeWorkspaceMode.OFFICIAL_PAPER_2025
                                            navigateToTab(BhelRoutes.PRACTICE)
                                        },
                                        onOpenGoldModule1 = {
                                            viewModel.openTopicInLearn("ee_01_basic_ee")
                                            navigateToTab(BhelRoutes.LEARN)
                                        },
                                        onOpenPerformanceTab = {
                                            navigateToTab(BhelRoutes.PERFORMANCE)
                                        },
                                        onToggleSprintItem = viewModel::toggleSprintItemCompleted,
                                        onOpenTopicTestsGroup = { groupId ->
                                            viewModel.setSelectedTopicGroupForTests(groupId)
                                            navigateToTab(BhelRoutes.MOCK_TEST)
                                        },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                HomeWorkspaceTab.PLANNER -> {
                                    StudyPlannerScreen(
                                        uiState = uiState,
                                        selectedDay = selectedPlannerDay,
                                        onSelectDay = viewModel::selectPlannerDay,
                                        onToggleTaskCompleted = viewModel::togglePlannerTaskCompleted,
                                        onRecordTaskScore = viewModel::recordPlannerTaskScore,
                                        onCycleRevisionStatus = viewModel::cyclePlannerTaskRevisionStatus,
                                        onUpdateDailyStudyMinutes = viewModel::updateDailyStudyTimeMinutes,
                                        onRescheduleMissedDays = viewModel::rescheduleMissedDays,
                                        onShiftSelectedDayForward = viewModel::markSelectedDayMissedAndShift,
                                        onSyncWeakRevisions = viewModel::syncAutoWeakTopicRevisions,
                                        onStartTaskTimer = { task ->
                                            viewModel.startPlannerTaskFocusTimer(task)
                                            viewModel.setHomeWorkspaceTab(HomeWorkspaceTab.DASHBOARD)
                                        },
                                        onOpenLearnSubtopic = { subtopicId ->
                                            viewModel.openSubtopicInLearn(subtopicId)
                                            navigateToTab(BhelRoutes.LEARN)
                                        },
                                        onOpenPracticeForTask = { task ->
                                            viewModel.setPracticeFilter(task.subject, weakOnly = false)
                                            navigateToTab(BhelRoutes.PRACTICE)
                                        },
                                        onOpenWeeklyMockTest = { navigateToTab(BhelRoutes.MOCK_TEST) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                HomeWorkspaceTab.ANALYTICS -> {
                                    AnalyticsScreen(
                                        uiState = uiState,
                                        activeRetest = activeMistakeRetest,
                                        onStartMistakeRetest = viewModel::startMistakeRetest,
                                        onSubmitMistakeRetestAnswer = viewModel::submitMistakeRetestAnswer,
                                        onAdvanceMistakeRetest = viewModel::advanceMistakeRetest,
                                        onPreviousMistakeRetest = viewModel::previousMistakeRetest,
                                        onCloseMistakeRetest = viewModel::closeMistakeRetest,
                                        onSaveMistakeNote = viewModel::saveMistakePersonalNote,
                                        onLogManualStudyMinutes = viewModel::logManualStudyMinutes,
                                        onScheduleRecommendedRevision = { topicId ->
                                            viewModel.scheduleRecommendedRevision(topicId)
                                            viewModel.selectPlannerDay(uiState.currentStudyDay)
                                            viewModel.setHomeWorkspaceTab(HomeWorkspaceTab.PLANNER)
                                        },
                                        onOpenTopicInLearn = { topicId ->
                                            viewModel.openTopicInLearn(topicId)
                                            navigateToTab(BhelRoutes.LEARN)
                                        },
                                        onOpenPracticeSubject = { subject ->
                                            viewModel.setPracticeFilter(subject, weakOnly = false)
                                            navigateToTab(BhelRoutes.PRACTICE)
                                        },
                                        onOpenMockTestTab = { navigateToTab(BhelRoutes.MOCK_TEST) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }

                    composable(BhelRoutes.LEARN) {
                        LearnScreen(
                            uiState = uiState,
                            activeSection = activeLearnSection,
                            selectedSubject = selectedLearnSubject,
                            selectedTopicId = selectedLearnTopicId,
                            selectedSubtopicId = selectedLearnSubtopicId,
                            onSelectSection = viewModel::setLearnWorkspaceSection,
                            onSelectSubject = viewModel::openSubjectInLearn,
                            onSelectTopic = viewModel::openTopicInLearn,
                            onCloseTopic = viewModel::closeTopicDetail,
                            onSelectSubtopic = viewModel::openSubtopicInLearn,
                            onCloseSubtopic = viewModel::closeSubtopicDetail,
                            onToggleWholeTopicCompleted = viewModel::toggleWholeTopicCompleted,
                            onToggleTopicWeak = viewModel::toggleTopicWeak,
                            onToggleTopicRevision = viewModel::toggleTopicRevision,
                            onToggleSubtopicCompleted = viewModel::toggleSubtopicCompleted,
                            onToggleSubtopicBookmark = viewModel::toggleSubtopicBookmark,
                            onToggleSubtopicRevisionDue = viewModel::toggleSubtopicRevisionDue,
                            onMarkSubtopicRevised = viewModel::markSubtopicRevised,
                            onToggleSubtopicWeak = viewModel::toggleSubtopicWeak,
                            onSaveSubtopicNotes = viewModel::saveSubtopicNotes,
                            onPracticeSubject = { subject ->
                                viewModel.closeTopicDetail()
                                viewModel.setPracticeFilter(subject, weakOnly = false)
                                navigateToTab(BhelRoutes.PRACTICE)
                            },
                            onOpenAiTeacher = { subtopicId -> openAiTeacher(subtopicId) },
                            onOpenAiTeacherAction = { subtopicId, stepNum -> openAiTeacher(subtopicId, stepNum) }
                        )
                    }

                    composable(BhelRoutes.AI_TEACHER) {
                        AiTeacherScreen(
                            bhelUiState = uiState,
                            aiUiState = aiUiState,
                            aiViewModel = aiTeacherViewModel,
                            onBack = { navController.popBackStack() },
                            onOpenOfflineLesson = { subtopicId ->
                                viewModel.openSubtopicInLearn(subtopicId)
                                navigateToTab(BhelRoutes.LEARN)
                            }
                        )
                    }

                    composable(BhelRoutes.PRACTICE) {
                        PracticeScreen(
                            uiState = uiState,
                            selectedSubject = practiceSubject,
                            weakOnly = practiceWeakOnly,
                            activeMode = practiceWorkspaceMode,
                            onSelectMode = { practiceWorkspaceMode = it },
                            onSelectFilter = viewModel::setPracticeFilter,
                            onAnswerQuestion = viewModel::submitPracticeAnswer,
                            onOpenTopicNotes = { topicId ->
                                viewModel.openTopicInLearn(topicId)
                                navigateToTab(BhelRoutes.LEARN)
                            },
                            onLaunchOfficial2025Mock = {
                                viewModel.startOfficial2025PaperMock()
                                navigateToTab(BhelRoutes.MOCK_TEST)
                            },
                            onSaveCurrentAffair = viewModel::saveCurrentAffair,
                            onDeleteCurrentAffair = viewModel::deleteCurrentAffair
                        )
                    }

                    composable(BhelRoutes.MOCK_TEST) {
                        MockTestScreen(
                            uiState = uiState,
                            activeMock = activeMock,
                            reviewingSavedMock = reviewingSavedMock,
                            onStartMock = viewModel::startMockTest,
                            onStartOfficial2025Mock = viewModel::startOfficial2025PaperMock,
                            onStartSectionalMock = viewModel::startSectionalMock,
                            onStartTopicTestPaper = viewModel::startTopicTestPaper,
                            onSelectAnswer = viewModel::selectMockAnswer,
                            onClearAnswer = viewModel::clearMockAnswer,
                            onToggleReview = viewModel::toggleMockReviewFlag,
                            onJumpToQuestion = viewModel::jumpToMockQuestion,
                            onSubmitMock = { viewModel.submitMockTest(autoSubmitted = false) },
                            onExitMock = viewModel::exitMockSession,
                            onOpenSavedReview = viewModel::openSavedMockReview,
                            onCloseSavedReview = viewModel::closeSavedMockReview,
                            onOpenTopicLesson = { topicId ->
                                viewModel.closeSavedMockReview()
                                viewModel.exitMockSession()
                                viewModel.openTopicInLearn(topicId)
                                navigateToTab(BhelRoutes.LEARN)
                            },
                            onOpenExamSettings = {
                                navController.navigate(BhelRoutes.PROFILE) {
                                    launchSingleTop = true
                                }
                            },
                            selectedTopicGroupId = selectedTopicGroupForTests,
                            onSelectTopicGroupId = viewModel::setSelectedTopicGroupForTests
                        )
                    }

                    composable(BhelRoutes.PERFORMANCE) {
                        AnalyticsScreen(
                            uiState = uiState,
                            activeRetest = activeMistakeRetest,
                            onStartMistakeRetest = viewModel::startMistakeRetest,
                            onSubmitMistakeRetestAnswer = viewModel::submitMistakeRetestAnswer,
                            onAdvanceMistakeRetest = viewModel::advanceMistakeRetest,
                            onPreviousMistakeRetest = viewModel::previousMistakeRetest,
                            onCloseMistakeRetest = viewModel::closeMistakeRetest,
                            onSaveMistakeNote = viewModel::saveMistakePersonalNote,
                            onLogManualStudyMinutes = viewModel::logManualStudyMinutes,
                            onScheduleRecommendedRevision = { topicId ->
                                viewModel.scheduleRecommendedRevision(topicId)
                                viewModel.selectPlannerDay(uiState.currentStudyDay)
                                viewModel.setHomeWorkspaceTab(HomeWorkspaceTab.PLANNER)
                                navigateToTab(BhelRoutes.HOME)
                            },
                            onOpenTopicInLearn = { topicId ->
                                viewModel.openTopicInLearn(topicId)
                                navigateToTab(BhelRoutes.LEARN)
                            },
                            onOpenPracticeSubject = { subject ->
                                practiceWorkspaceMode = PracticeWorkspaceMode.PRACTICE_BANK
                                viewModel.setPracticeFilter(subject, weakOnly = false)
                                navigateToTab(BhelRoutes.PRACTICE)
                            },
                            onOpenMockTestTab = { navigateToTab(BhelRoutes.MOCK_TEST) }
                        )
                    }

                    composable(BhelRoutes.PROFILE) {
                        ProfileScreen(
                            uiState = uiState,
                            syncUiState = syncUiState,
                            onSetThemeMode = viewModel::setThemeMode,
                            onUpdateCandidateName = viewModel::updateCandidateName,
                            onShiftExamDate = viewModel::shiftExamDateDays,
                            onSetExamPresetDays = viewModel::setExamPresetDaysFromToday,
                            onUpdateDailyTargetHours = viewModel::updateDailyTargetHours,
                            onUpdateExamConfiguration = viewModel::updateExamConfiguration,
                            onResetAllProgress = viewModel::resetAllProgress,
                            onOpenAnalytics = {
                                navigateToTab(BhelRoutes.PERFORMANCE)
                            },
                            onSyncNow = { viewModel.syncWithCloud(showSnackbarOnSuccess = true) },
                            onExportBackupJson = { viewModel.exportBackupJson() },
                            onRestoreBackupJson = viewModel::restoreBackupJson,
                            onShowMessage = viewModel::showTransientMessage,
                            onSignOut = onSignOut
                        )
                    }
                }
                }
            }
        }
    }
}

@Composable
private fun SyncStatusBanner(
    syncUiState: SyncUiState,
    onRetrySync: () -> Unit,
    onDismissError: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val errorText = syncUiState.errorMessage
    when {
        errorText != null -> {
            Surface(
                color = ext.danger.copy(alpha = 0.12f),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("sync_error_banner")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.ErrorOutline,
                        contentDescription = null,
                        tint = ext.danger,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = errorText,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(onClick = onRetrySync) {
                        Text("Retry", style = MaterialTheme.typography.labelMedium)
                    }
                    IconButton(
                        onClick = onDismissError,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Dismiss sync alert",
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
        !syncUiState.isOnline -> {
            Surface(
                color = ext.warning.copy(alpha = 0.14f),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("offline_mode_banner")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.CloudOff,
                        contentDescription = null,
                        tint = ext.warning,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (syncUiState.pendingLocalChanges) {
                            "Offline mode · Changes saved locally and queued to sync when internet returns."
                        } else {
                            "Offline mode · Full syllabus, notes, and mock tests work offline."
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeWorkspaceToggleBar(
    activeTab: HomeWorkspaceTab,
    missedCount: Int,
    activeMistakesCount: Int,
    onSelectTab: (HomeWorkspaceTab) -> Unit
) {
    val ext = BhelTheme.extendedColors
    Surface(
        color = MaterialTheme.colorScheme.surface,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf(HomeWorkspaceTab.DASHBOARD, HomeWorkspaceTab.PLANNER).forEach { tab ->
                val selected = tab == activeTab
                val icon = when (tab) {
                    HomeWorkspaceTab.DASHBOARD -> Icons.Filled.Dashboard
                    HomeWorkspaceTab.PLANNER -> Icons.Filled.CalendarMonth
                    HomeWorkspaceTab.ANALYTICS -> Icons.Filled.Analytics
                }
                val baseLabel = when (tab) {
                    HomeWorkspaceTab.DASHBOARD -> "40-Day Sprint"
                    HomeWorkspaceTab.PLANNER -> "Daily Planner"
                    HomeWorkspaceTab.ANALYTICS -> "Analytics"
                }
                val suffix = when (tab) {
                    HomeWorkspaceTab.PLANNER -> if (missedCount > 0) " ($missedCount)" else ""
                    HomeWorkspaceTab.ANALYTICS -> if (activeMistakesCount > 0) " ($activeMistakesCount)" else ""
                    else -> ""
                }
                Surface(
                    onClick = { onSelectTab(tab) },
                    shape = RoundedCornerShape(12.dp),
                    color = if (selected) ext.tealSurface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (selected) ext.tealAccent else ext.cardBorder
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_tab_${tab.name.lowercase()}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = if (selected) ext.tealAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "$baseLabel$suffix",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (selected) ext.onTealSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

