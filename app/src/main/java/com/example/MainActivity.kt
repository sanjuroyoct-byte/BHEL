package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.BhelRepository
import com.example.data.ai.configureAppCheck
import com.example.data.cloud.CloudSyncRepository
import com.example.data.cloud.NetworkMonitor
import com.example.data.cloud.attemptAutoSignIn
import com.example.data.cloud.authStateFlow
import com.example.data.cloud.signOutGoogleAccount
import com.example.data.local.BhelDatabase
import com.example.data.local.UserPreferencesRepository
import com.example.data.model.ThemeMode
import com.example.ui.AiTeacherViewModel
import com.example.ui.BhelAppShell
import com.example.ui.BhelPrepViewModel
import com.example.ui.screens.AuthScreen
import com.example.ui.theme.BhelPrepTheme
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.auth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Configure Firebase App Check with launch intent before any UI, ViewModel, or Firebase call
        configureAppCheck(this, intent)
        enableEdgeToEdge()
        setContent {
            BhelRootApp()
        }
    }
}

@Composable
private fun BhelRootApp() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val networkMonitor = remember(context) { NetworkMonitor(context.applicationContext) }
    val isOnline by networkMonitor.isOnlineFlow.collectAsStateWithLifecycle(
        initialValue = networkMonitor.isCurrentlyOnline()
    )
    val isFirebaseConfigured = remember(context) {
        FirebaseApp.getApps(context).isNotEmpty()
    }
    val systemDark = isSystemInDarkTheme()

    if (!isFirebaseConfigured) {
        var useLocalOfflineMode by remember { mutableStateOf(false) }
        if (!useLocalOfflineMode) {
            ApplyEdgeToEdgeBars(useDarkTheme = systemDark)
            BhelPrepTheme(darkTheme = systemDark) {
                AuthScreen(
                    isOnline = isOnline,
                    isAutoSigningIn = false,
                    isFirebaseConfigured = false,
                    onAuthSuccess = {},
                    onContinueLocalOnly = { useLocalOfflineMode = true }
                )
            }
        } else {
            BhelAuthenticatedWorkspace(
                userKey = "local_offline_student",
                userId = "local_offline_student",
                displayName = "BHEL Aspirant (Local)",
                email = null,
                photoUrl = null,
                enableCloudSync = false,
                systemDark = systemDark,
                onSignOut = { useLocalOfflineMode = false }
            )
        }
        return
    }

    val auth = remember { Firebase.auth }
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    var isAutoSigningIn by remember { mutableStateOf(auth.currentUser == null) }

    LaunchedEffect(Unit) {
        if (auth.currentUser == null) {
            attemptAutoSignIn(
                context = context,
                credentialManager = credentialManager,
                onAuthSuccess = { isAutoSigningIn = false },
                onUnauthenticated = { isAutoSigningIn = false },
                scope = scope
            )
        } else {
            isAutoSigningIn = false
        }
    }

    val user = currentUser

    if (user == null) {
        ApplyEdgeToEdgeBars(useDarkTheme = systemDark)
        BhelPrepTheme(darkTheme = systemDark) {
            AuthScreen(
                isOnline = isOnline,
                isAutoSigningIn = isAutoSigningIn,
                isFirebaseConfigured = true,
                onAuthSuccess = { isAutoSigningIn = false }
            )
        }
    } else {
        BhelAuthenticatedWorkspace(
            userKey = user.uid,
            userId = user.uid,
            displayName = user.displayName,
            email = user.email,
            photoUrl = user.photoUrl?.toString(),
            enableCloudSync = true,
            systemDark = systemDark,
            onSignOut = { prepVm, aiVm ->
                signOutGoogleAccount(
                    credentialManager = credentialManager,
                    scope = scope,
                    beforeSignOut = {
                        aiVm.cancelActiveJobs()
                        prepVm.prepareForSignOut()
                    }
                )
            }
        )
    }
}

@Composable
private fun BhelAuthenticatedWorkspace(
    userKey: String,
    userId: String,
    displayName: String?,
    email: String?,
    photoUrl: String?,
    enableCloudSync: Boolean,
    systemDark: Boolean,
    onSignOut: (BhelPrepViewModel, AiTeacherViewModel) -> Unit
) {
    // Key both composition and ViewModel by userKey so signing out or switching accounts
    // cleanly disposes state and re-binds repositories to the new account.
    key(userKey) {
        val prepViewModel: BhelPrepViewModel = viewModel(
            key = userKey,
            factory = viewModelFactory {
                initializer {
                    val app = checkNotNull(this[APPLICATION_KEY]) {
                        "APPLICATION_KEY missing from CreationExtras"
                    }
                    val cloudRepo = if (enableCloudSync) {
                        CloudSyncRepository(CloudSyncRepository.resolveFirestoreInstance(app))
                    } else null
                    BhelPrepViewModel(
                        repository = BhelRepository(
                            database = BhelDatabase.getInstance(app),
                            prefsRepo = UserPreferencesRepository(app)
                        ),
                        cloudSyncRepository = cloudRepo,
                        networkMonitor = NetworkMonitor(app),
                        currentUserId = userId,
                        userDisplayName = displayName,
                        userEmail = email,
                        userPhotoUrl = photoUrl
                    )
                }
            }
        )
        val aiTeacherViewModel: AiTeacherViewModel = viewModel(
            key = "${userKey}_ai_teacher",
            factory = viewModelFactory {
                initializer {
                    val app = checkNotNull(this[APPLICATION_KEY]) {
                        "APPLICATION_KEY missing from CreationExtras"
                    }
                    AiTeacherViewModel(
                        repository = BhelRepository(
                            database = BhelDatabase.getInstance(app),
                            prefsRepo = UserPreferencesRepository(app)
                        ),
                        onLocalDataMutated = { prepViewModel.notifyExternalLocalChange() }
                    )
                }
            }
        )
        val uiState by prepViewModel.uiState.collectAsStateWithLifecycle()
        val useDarkTheme = when (uiState.preferences.themeMode) {
            ThemeMode.DARK -> true
            ThemeMode.LIGHT -> false
            ThemeMode.SYSTEM -> systemDark
        }

        ApplyEdgeToEdgeBars(useDarkTheme = useDarkTheme)
        BhelPrepTheme(darkTheme = useDarkTheme) {
            BhelAppShell(
                viewModel = prepViewModel,
                aiTeacherViewModel = aiTeacherViewModel,
                isDarkTheme = useDarkTheme,
                onSignOut = { onSignOut(prepViewModel, aiTeacherViewModel) }
            )
        }
    }
}

@Composable
private fun BhelAuthenticatedWorkspace(
    userKey: String,
    userId: String,
    displayName: String?,
    email: String?,
    photoUrl: String?,
    enableCloudSync: Boolean,
    systemDark: Boolean,
    onSignOut: () -> Unit
) {
    BhelAuthenticatedWorkspace(
        userKey = userKey,
        userId = userId,
        displayName = displayName,
        email = email,
        photoUrl = photoUrl,
        enableCloudSync = enableCloudSync,
        systemDark = systemDark,
        onSignOut = { prepVm, aiVm ->
            aiVm.cancelActiveJobs()
            onSignOut()
        }
    )
}

@Composable
private fun ApplyEdgeToEdgeBars(useDarkTheme: Boolean) {
    val activity = LocalContext.current as? ComponentActivity ?: return
    DisposableEffect(activity, useDarkTheme) {
        activity.enableEdgeToEdge(
            statusBarStyle = if (useDarkTheme) {
                SystemBarStyle.dark(Color.TRANSPARENT)
            } else {
                SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
            },
            navigationBarStyle = if (useDarkTheme) {
                SystemBarStyle.dark(Color.TRANSPARENT)
            } else {
                SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
            }
        )
        onDispose {}
    }
}
