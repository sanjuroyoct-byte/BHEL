package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.SettingsBrightness
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.cloud.CloudSyncStatus
import com.example.data.model.ThemeMode
import com.example.ui.BhelUiState
import com.example.ui.SyncUiState
import com.example.ui.components.BhelCard
import com.example.ui.components.MetricPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProfileScreen(
    uiState: BhelUiState,
    syncUiState: SyncUiState = SyncUiState(),
    onSetThemeMode: (ThemeMode) -> Unit,
    onUpdateCandidateName: (String) -> Unit,
    onShiftExamDate: (Int) -> Unit,
    onSetExamPresetDays: (Int) -> Unit,
    onUpdateDailyTargetHours: (Int) -> Unit,
    onUpdateExamConfiguration: (Int, Float, Float, Int) -> Unit = { _, _, _, _ -> },
    onResetAllProgress: () -> Unit,
    onOpenAnalytics: () -> Unit = {},
    onSyncNow: () -> Unit = {},
    onExportBackupJson: suspend () -> Result<String> = { Result.failure(IllegalStateException("Unavailable")) },
    onRestoreBackupJson: (String) -> Unit = {},
    onShowMessage: (String) -> Unit = {},
    onSignOut: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var showEditNameDialog by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }
    var showSignOutDialog by remember { mutableStateOf(false) }
    var pendingRestoreJson by remember { mutableStateOf<String?>(null) }

    // Zero-permission Storage Access Framework backup exporter
    val exportBackupLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val jsonResult = onExportBackupJson()
            jsonResult.onSuccess { json ->
                val writeOutcome = withContext(Dispatchers.IO) {
                    runCatching {
                        context.contentResolver.openOutputStream(uri)?.use { stream ->
                            stream.write(json.toByteArray(Charsets.UTF_8))
                            stream.flush()
                        } ?: error("Could not open selected destination for writing.")
                    }
                }
                writeOutcome.onSuccess {
                    onShowMessage("Backup JSON exported successfully.")
                }.onFailure { err ->
                    onShowMessage("Export failed: ${err.localizedMessage ?: "write error"}")
                }
            }
        }
    }

    // Zero-permission Storage Access Framework backup restorer
    val importBackupLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val readOutcome = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.openInputStream(uri)?.use { stream ->
                        stream.bufferedReader(Charsets.UTF_8).readText()
                    } ?: error("Could not read selected backup file.")
                }
            }
            readOutcome.onSuccess { text ->
                if (text.isBlank()) {
                    onShowMessage("Selected backup file is empty.")
                } else {
                    pendingRestoreJson = text
                }
            }.onFailure { err ->
                onShowMessage("Could not open backup file: ${err.localizedMessage ?: "read error"}")
            }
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "candidate_card") {
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Person,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = uiState.preferences.candidateName,
                                style = MaterialTheme.typography.titleLarge,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = syncUiState.accountEmail.ifBlank {
                                    "BHEL Supervisor Trainee · Electrical 2027"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            val (statusLabel, badgeBg, badgeFg) = when {
                                !syncUiState.isOnline -> Triple(
                                    "Offline · Local Storage Active",
                                    ext.warning.copy(alpha = 0.16f),
                                    ext.warning
                                )
                                syncUiState.syncStatus == CloudSyncStatus.SYNCING -> Triple(
                                    "Syncing with Cloud...",
                                    ext.tealSurface,
                                    ext.onTealSurface
                                )
                                syncUiState.syncStatus == CloudSyncStatus.ERROR -> Triple(
                                    "Sync Attention Needed",
                                    ext.danger.copy(alpha = 0.15f),
                                    ext.danger
                                )
                                else -> Triple(
                                    "Cloud Sync & Offline Cache Active",
                                    ext.tealSurface,
                                    ext.onTealSurface
                                )
                            }
                            MetricPillBadge(
                                label = statusLabel,
                                containerColor = badgeBg,
                                contentColor = badgeFg
                            )
                        }
                        IconButton(
                            onClick = { showEditNameDialog = true },
                            modifier = Modifier.testTag("edit_candidate_name_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Edit,
                                contentDescription = "Edit candidate name"
                            )
                        }
                    }
                }
            }

            item(key = "cloud_sync_card") {
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val (icon, tint) = when {
                            !syncUiState.isOnline -> Icons.Filled.CloudOff to ext.warning
                            syncUiState.syncStatus == CloudSyncStatus.SYNCING -> Icons.Filled.CloudSync to ext.tealAccent
                            syncUiState.syncStatus == CloudSyncStatus.ERROR -> Icons.Filled.ErrorOutline to ext.danger
                            else -> Icons.Filled.CloudDone to ext.success
                        }
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = tint,
                            modifier = Modifier.size(22.dp)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Student Account & Cloud Sync",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = formatLastSyncedLabel(syncUiState),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    if (syncUiState.errorMessage != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = syncUiState.errorMessage,
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.danger
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onSyncNow,
                            enabled = syncUiState.syncStatus != CloudSyncStatus.SYNCING,
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("profile_sync_now_button")
                        ) {
                            if (syncUiState.syncStatus == CloudSyncStatus.SYNCING) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Syncing...")
                            } else {
                                Icon(Icons.Filled.CloudSync, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Sync Now")
                            }
                        }
                        OutlinedButton(
                            onClick = { showSignOutDialog = true },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("profile_sign_out_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Logout,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Sign Out")
                        }
                    }
                }
            }

            item(key = "backup_restore_card") {
                BhelCard {
                    Text(
                        text = "Backup & Restore (JSON)",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Export a portable JSON backup of your syllabus progress, notes, bookmarks, planner tasks, mistake notebook, and mock test history — or restore from a saved file anytime.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                val stamp = SimpleDateFormat("yyyyMMdd_HHmm", Locale.US).format(Date())
                                exportBackupLauncher.launch("bhel_st_2027_backup_$stamp.json")
                            },
                            enabled = !syncUiState.isBackupBusy,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("profile_export_backup_button")
                        ) {
                            Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Export JSON")
                        }
                        OutlinedButton(
                            onClick = {
                                importBackupLauncher.launch(arrayOf("application/json", "text/plain", "*/*"))
                            },
                            enabled = !syncUiState.isBackupBusy,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("profile_restore_backup_button")
                        ) {
                            Icon(Icons.Filled.Upload, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Restore JSON")
                        }
                    }
                }
            }

            item(key = "readiness_stats") {
                BhelCard {
                    Text(
                        text = "Preparation Snapshot",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        ProfileStatColumn(
                            label = "Tech Syllabus",
                            value = "${uiState.technicalSyllabusPercent}%",
                            accent = ext.tealAccent
                        )
                        ProfileStatColumn(
                            label = "MCQs Solved",
                            value = "${uiState.totalPracticeSolved}",
                            accent = MaterialTheme.colorScheme.primary
                        )
                        ProfileStatColumn(
                            label = "Mocks Taken",
                            value = "${uiState.mockResults.size}",
                            accent = ext.success
                        )
                        val avgAcc = if (uiState.mockResults.isNotEmpty()) {
                            "${uiState.mockResults.map { it.accuracyPercent }.average().toInt()}%"
                        } else "—"
                        ProfileStatColumn(
                            label = "Mock Acc.",
                            value = avgAcc,
                            accent = ext.warning
                        )
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = onOpenAnalytics,
                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("profile_open_analytics_button")
                    ) {
                        Icon(Icons.Filled.Analytics, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Open Performance Analytics & Mistake Notebook")
                    }
                }
            }

            item(key = "appearance_header") {
                SectionHeader(
                    title = "Appearance & Theme",
                    subtitle = "Switch between crisp Light Mode and Midnight Navy Dark Mode"
                )
            }

            item(key = "theme_selector") {
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ThemeMode.entries.forEach { mode ->
                            val selected = uiState.preferences.themeMode == mode
                            val icon = when (mode) {
                                ThemeMode.LIGHT -> Icons.Filled.LightMode
                                ThemeMode.DARK -> Icons.Filled.DarkMode
                                ThemeMode.SYSTEM -> Icons.Filled.SettingsBrightness
                            }
                            FilterChip(
                                selected = selected,
                                onClick = { onSetThemeMode(mode) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                label = {
                                    Text(
                                        text = when (mode) {
                                            ThemeMode.LIGHT -> "Light"
                                            ThemeMode.DARK -> "Dark"
                                            ThemeMode.SYSTEM -> "Auto"
                                        }
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("theme_mode_${mode.key}")
                            )
                        }
                    }
                }
            }

            item(key = "schedule_header") {
                SectionHeader(
                    title = "Exam Date & Study Target",
                    subtitle = "Customize countdown target and daily hours"
                )
            }

            item(key = "exam_date_card") {
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CalendarMonth,
                                contentDescription = null,
                                tint = ext.tealAccent
                            )
                            Column {
                                Text(
                                    text = "Target Exam Date",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = "${uiState.examDateFormatted} (${uiState.daysRemaining} days left)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onShiftExamDate(-7) },
                            modifier = Modifier.weight(1f)
                        ) { Text("-7d") }
                        OutlinedButton(
                            onClick = { onShiftExamDate(7) },
                            modifier = Modifier.weight(1f)
                        ) { Text("+7d") }
                        OutlinedButton(
                            onClick = { onSetExamPresetDays(90) },
                            modifier = Modifier.weight(1f)
                        ) { Text("90d") }
                        OutlinedButton(
                            onClick = { onSetExamPresetDays(180) },
                            modifier = Modifier.weight(1f)
                        ) { Text("180d") }
                    }
                }
            }

            item(key = "daily_goal_card") {
                BhelCard {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Schedule,
                            contentDescription = null,
                            tint = ext.tealAccent
                        )
                        Column {
                            Text(
                                text = "Daily Study Target",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = String.format(
                                    Locale.US,
                                    "Current daily target: %d hours",
                                    uiState.preferences.dailyTargetMinutes / 60
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(6, 8, 10).forEach { hrs ->
                            FilterChip(
                                selected = uiState.preferences.dailyTargetMinutes == hrs * 60,
                                onClick = { onUpdateDailyTargetHours(hrs) },
                                label = { Text("$hrs Hours") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("daily_goal_${hrs}h")
                            )
                        }
                    }
                }
            }

            item(key = "exam_pattern_config_header") {
                SectionHeader(
                    title = "2027 Exam Pattern & Marking Rules",
                    subtitle = "Configurable for Advt. 03/2026 or any updated BHEL notification"
                )
            }

            item(key = "exam_pattern_config_card") {
                val prefs = uiState.preferences
                var durationDraft by remember(prefs.examDurationMinutes) { mutableStateOf(prefs.examDurationMinutes) }
                var positiveDraft by remember(prefs.positiveMark) { mutableStateOf(prefs.positiveMark) }
                var negativeDraft by remember(prefs.negativeMark) { mutableStateOf(prefs.negativeMark) }
                var dailyQDraft by remember(prefs.dailyQuestionTarget) { mutableStateOf(prefs.dailyQuestionTarget) }

                BhelCard {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Verified,
                            contentDescription = null,
                            tint = ext.tealAccent,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = prefs.examNotificationLabel,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Official Advt. 03/2026 baseline: 30 EE vacancies · Tentative CBT: 27 Jan 2027 · Qualifying: 40% UR / 30% Reserved · 1:3 DV shortlist. Customize duration & marking below if BHEL revises the pattern:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Text("CBT Duration (Full 150Q Mock)", style = MaterialTheme.typography.labelMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(120, 150, 180).forEach { mins ->
                            FilterChip(
                                selected = durationDraft == mins,
                                onClick = { durationDraft = mins },
                                label = { Text("${mins}m") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("config_duration_${mins}")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Positive Mark per Correct Answer", style = MaterialTheme.typography.labelMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(1.0f to "+1.0", 2.0f to "+2.0").forEach { (value, label) ->
                            FilterChip(
                                selected = positiveDraft == value,
                                onClick = { positiveDraft = value },
                                label = { Text(label) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Negative Marking Penalty", style = MaterialTheme.typography.labelMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(0.0f to "No Neg", 0.25f to "-0.25", 0.33f to "-0.33").forEach { (value, label) ->
                            FilterChip(
                                selected = kotlin.math.abs(negativeDraft - value) < 0.01f,
                                onClick = { negativeDraft = value },
                                label = { Text(label) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Daily Practice Question Target", style = MaterialTheme.typography.labelMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(20, 40, 60, 100).forEach { target ->
                            FilterChip(
                                selected = dailyQDraft == target,
                                onClick = { dailyQDraft = target },
                                label = { Text("${target}Q") },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = {
                            onUpdateExamConfiguration(
                                durationDraft,
                                positiveDraft,
                                negativeDraft,
                                dailyQDraft
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("save_exam_configuration_button")
                    ) {
                        Icon(Icons.Filled.Tune, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Save 2027 Exam Settings")
                    }
                }
            }

            item(key = "reset_data_card") {
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Reset Local Progress",
                                style = MaterialTheme.typography.titleSmall,
                                color = ext.danger
                            )
                            Text(
                                text = "Clears study checkmarks, syllabus percentages, practice attempts, and test history.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        OutlinedButton(
                            onClick = { showResetDialog = true },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = ext.danger),
                            modifier = Modifier.testTag("reset_all_progress_button")
                        ) {
                            Icon(Icons.Filled.RestartAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Reset")
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }

    if (showEditNameDialog) {
        var nameDraft by remember { mutableStateOf(uiState.preferences.candidateName) }
        AlertDialog(
            onDismissRequest = { showEditNameDialog = false },
            title = { Text("Update Candidate Name") },
            text = {
                OutlinedTextField(
                    value = nameDraft,
                    onValueChange = { nameDraft = it },
                    label = { Text("Display Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(onClick = {
                    onUpdateCandidateName(nameDraft)
                    showEditNameDialog = false
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showEditNameDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset All Local Progress?") },
            text = { Text("This will clear your daily study completion, syllabus mastery percentages, MCQ logs, and mock test history on this device.") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetAllProgress()
                        showResetDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ext.danger, contentColor = Color.White)
                ) { Text("Reset Everything") }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showSignOutDialog) {
        AlertDialog(
            onDismissRequest = { showSignOutDialog = false },
            title = { Text("Sign Out of Student Account?") },
            text = {
                Text(
                    "Your local progress stays safely stored on this device. Any unsynced changes will sync once you sign back in online."
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSignOutDialog = false
                        onSignOut()
                    }
                ) { Text("Sign Out") }
            },
            dismissButton = {
                TextButton(onClick = { showSignOutDialog = false }) { Text("Cancel") }
            }
        )
    }

    val restoreCandidate = pendingRestoreJson
    if (restoreCandidate != null) {
        AlertDialog(
            onDismissRequest = { pendingRestoreJson = null },
            title = { Text("Restore Progress From Backup?") },
            text = {
                Text(
                    "Restoring this JSON backup will replace your current syllabus checkboxes, notes, bookmarks, study planner progress, mistake notebook, and mock test history on this device."
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val jsonToRestore = restoreCandidate
                        pendingRestoreJson = null
                        onRestoreBackupJson(jsonToRestore)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent)
                ) { Text("Restore Backup") }
            },
            dismissButton = {
                TextButton(onClick = { pendingRestoreJson = null }) { Text("Cancel") }
            }
        )
    }
}

private fun formatLastSyncedLabel(syncUiState: SyncUiState): String {
    if (!syncUiState.isOnline) {
        return if (syncUiState.pendingLocalChanges) {
            "Offline · Pending changes will auto-sync when connected"
        } else {
            "Offline · All study tools remain available on device"
        }
    }
    if (syncUiState.syncStatus == CloudSyncStatus.SYNCING) {
        return "Syncing syllabus, planner, notes, and mock results..."
    }
    val millis = syncUiState.lastSyncedMillis
    if (millis <= 0L) {
        return "Ready to sync with your private cloud backup"
    }
    val formatted = SimpleDateFormat("dd MMM, hh:mm a", Locale.US).format(Date(millis))
    return if (syncUiState.pendingLocalChanges) {
        "Last synced $formatted · Syncing latest edits shortly"
    } else {
        "Last synced $formatted"
    }
}

@Composable
private fun ProfileStatColumn(
    label: String,
    value: String,
    accent: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            fontFamily = MonoFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = accent
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
