package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.ThemeMode
import com.example.data.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.bhelPrefsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "bhel_st_user_prefs"
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val CANDIDATE_NAME = stringPreferencesKey("candidate_name")
        val TARGET_EXAM_EPOCH_DAY = longPreferencesKey("target_exam_epoch_day")
        val DAILY_TARGET_MINUTES = intPreferencesKey("daily_target_minutes")
        val LAST_TOPIC_ID = stringPreferencesKey("last_topic_id")
        val PLANNER_START_EPOCH_DAY = longPreferencesKey("planner_start_epoch_day")
        val LAST_SYNCED_EPOCH_MILLIS = longPreferencesKey("last_synced_epoch_millis")
        val EXAM_DURATION_MINUTES = intPreferencesKey("exam_duration_minutes")
        val POSITIVE_MARK = floatPreferencesKey("positive_mark")
        val NEGATIVE_MARK = floatPreferencesKey("negative_mark")
        val DAILY_QUESTION_TARGET = intPreferencesKey("daily_question_target")
        val EXAM_NOTIFICATION_LABEL = stringPreferencesKey("exam_notification_label")
        val COMPLETED_SPRINT_IDS = stringSetPreferencesKey("completed_sprint_ids")
    }

    val preferencesFlow: Flow<UserPreferences> = context.bhelPrefsDataStore.data.map { prefs ->
        UserPreferences(
            themeMode = ThemeMode.fromKey(prefs[Keys.THEME_MODE]),
            candidateName = prefs[Keys.CANDIDATE_NAME] ?: "BHEL Aspirant",
            targetExamEpochDay = prefs[Keys.TARGET_EXAM_EPOCH_DAY] ?: DEFAULT_EXAM_EPOCH_DAY,
            dailyTargetMinutes = prefs[Keys.DAILY_TARGET_MINUTES] ?: 480,
            lastTopicId = prefs[Keys.LAST_TOPIC_ID] ?: "ee_01_basic_ee",
            plannerStartEpochDay = prefs[Keys.PLANNER_START_EPOCH_DAY] ?: 0L,
            lastSyncedEpochMillis = prefs[Keys.LAST_SYNCED_EPOCH_MILLIS] ?: 0L,
            examDurationMinutes = prefs[Keys.EXAM_DURATION_MINUTES] ?: 150,
            positiveMark = prefs[Keys.POSITIVE_MARK] ?: 1.0f,
            negativeMark = prefs[Keys.NEGATIVE_MARK] ?: 0.25f,
            dailyQuestionTarget = prefs[Keys.DAILY_QUESTION_TARGET] ?: 40,
            examNotificationLabel = prefs[Keys.EXAM_NOTIFICATION_LABEL] ?: "BHEL Advt. 03/2026 · ST Electrical 2027",
            completedSprintIds = prefs[Keys.COMPLETED_SPRINT_IDS] ?: emptySet()
        )
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.bhelPrefsDataStore.edit { it[Keys.THEME_MODE] = mode.key }
    }

    suspend fun setCandidateName(name: String) {
        val trimmed = name.trim().ifEmpty { "BHEL Aspirant" }
        context.bhelPrefsDataStore.edit { it[Keys.CANDIDATE_NAME] = trimmed }
    }

    suspend fun setTargetExamEpochDay(epochDay: Long) {
        context.bhelPrefsDataStore.edit { it[Keys.TARGET_EXAM_EPOCH_DAY] = epochDay }
    }

    suspend fun setDailyTargetMinutes(minutes: Int) {
        context.bhelPrefsDataStore.edit { it[Keys.DAILY_TARGET_MINUTES] = minutes.coerceIn(120, 720) }
    }

    suspend fun setLastTopicId(topicId: String) {
        context.bhelPrefsDataStore.edit { it[Keys.LAST_TOPIC_ID] = topicId }
    }

    suspend fun setPlannerStartEpochDay(epochDay: Long) {
        context.bhelPrefsDataStore.edit { it[Keys.PLANNER_START_EPOCH_DAY] = epochDay }
    }

    suspend fun setLastSyncedEpochMillis(millis: Long) {
        context.bhelPrefsDataStore.edit { it[Keys.LAST_SYNCED_EPOCH_MILLIS] = millis.coerceAtLeast(0L) }
    }

    suspend fun setExamConfiguration(
        durationMinutes: Int,
        positiveMark: Float,
        negativeMark: Float,
        dailyQuestionTarget: Int
    ) {
        context.bhelPrefsDataStore.edit {
            it[Keys.EXAM_DURATION_MINUTES] = durationMinutes.coerceIn(60, 240)
            it[Keys.POSITIVE_MARK] = positiveMark.coerceIn(0.5f, 4.0f)
            it[Keys.NEGATIVE_MARK] = negativeMark.coerceIn(0.0f, 2.0f)
            it[Keys.DAILY_QUESTION_TARGET] = dailyQuestionTarget.coerceIn(10, 200)
        }
    }

    suspend fun toggleSprintItemCompleted(sprintId: String): Boolean {
        var nowCompleted = false
        context.bhelPrefsDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_SPRINT_IDS].orEmpty().toMutableSet()
            nowCompleted = if (sprintId in current) {
                current.remove(sprintId)
                false
            } else {
                current.add(sprintId)
                true
            }
            prefs[Keys.COMPLETED_SPRINT_IDS] = current
        }
        return nowCompleted
    }

    suspend fun restorePreferences(prefs: UserPreferences) {
        context.bhelPrefsDataStore.edit {
            it[Keys.THEME_MODE] = prefs.themeMode.key
            it[Keys.CANDIDATE_NAME] = prefs.candidateName.trim().ifEmpty { "BHEL Aspirant" }
            it[Keys.TARGET_EXAM_EPOCH_DAY] = prefs.targetExamEpochDay.coerceIn(19000L, 30000L)
            it[Keys.DAILY_TARGET_MINUTES] = prefs.dailyTargetMinutes.coerceIn(120, 720)
            it[Keys.LAST_TOPIC_ID] = prefs.lastTopicId.ifBlank { "ee_01_basic_ee" }
            it[Keys.EXAM_DURATION_MINUTES] = prefs.examDurationMinutes.coerceIn(60, 240)
            it[Keys.POSITIVE_MARK] = prefs.positiveMark.coerceIn(0.5f, 4.0f)
            it[Keys.NEGATIVE_MARK] = prefs.negativeMark.coerceIn(0.0f, 2.0f)
            it[Keys.DAILY_QUESTION_TARGET] = prefs.dailyQuestionTarget.coerceIn(10, 200)
            it[Keys.COMPLETED_SPRINT_IDS] = prefs.completedSprintIds
            if (prefs.plannerStartEpochDay > 0L) {
                it[Keys.PLANNER_START_EPOCH_DAY] = prefs.plannerStartEpochDay
            }
        }
    }

    companion object {
        // 27 January 2027 — Official tentative exam date from BHEL ST 2027 Advt. 03/2026
        const val DEFAULT_EXAM_EPOCH_DAY = 20845L
    }
}
