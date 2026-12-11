package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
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
    }

    val preferencesFlow: Flow<UserPreferences> = context.bhelPrefsDataStore.data.map { prefs ->
        UserPreferences(
            themeMode = ThemeMode.fromKey(prefs[Keys.THEME_MODE]),
            candidateName = prefs[Keys.CANDIDATE_NAME] ?: "BHEL Aspirant",
            targetExamEpochDay = prefs[Keys.TARGET_EXAM_EPOCH_DAY] ?: DEFAULT_EXAM_EPOCH_DAY,
            dailyTargetMinutes = prefs[Keys.DAILY_TARGET_MINUTES] ?: 480,
            lastTopicId = prefs[Keys.LAST_TOPIC_ID] ?: "ee_05_machines",
            plannerStartEpochDay = prefs[Keys.PLANNER_START_EPOCH_DAY] ?: 0L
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

    companion object {
        // 27 January 2027 — Official tentative exam date from BHEL ST 2027 Advt. 03/2026
        const val DEFAULT_EXAM_EPOCH_DAY = 20845L
    }
}
