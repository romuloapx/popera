package com.popera.app.core.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.popera.app.core.model.CategoryId
import com.popera.app.core.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "popera_preferences")

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val PLAYER_NAME = stringPreferencesKey("player_name")
        val PREFER_DARK_THEME = booleanPreferencesKey("prefer_dark_theme")
        val SOUND_EFFECTS = booleanPreferencesKey("sound_effects")
        val HAPTIC_FEEDBACK = booleanPreferencesKey("haptic_feedback")
        val FAVORITE_CATEGORY = stringPreferencesKey("favorite_category")
    }

    val userPreferences: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val categoryName = prefs[Keys.FAVORITE_CATEGORY] ?: CategoryId.MUSIC.name
        val categoryId = runCatching { CategoryId.valueOf(categoryName) }.getOrDefault(CategoryId.MUSIC)

        UserPreferences(
            playerName = prefs[Keys.PLAYER_NAME] ?: "Jogador Popera",
            preferDarkTheme = prefs[Keys.PREFER_DARK_THEME] ?: true,
            soundEffectsEnabled = prefs[Keys.SOUND_EFFECTS] ?: true,
            hapticFeedbackEnabled = prefs[Keys.HAPTIC_FEEDBACK] ?: true,
            favoriteCategoryId = categoryId
        )
    }

    suspend fun updatePlayerName(name: String) {
        val sanitized = name.trim().ifBlank { "Jogador Popera" }
        context.dataStore.edit { it[Keys.PLAYER_NAME] = sanitized }
    }

    suspend fun updateDarkTheme(enabled: Boolean) {
        context.dataStore.edit { it[Keys.PREFER_DARK_THEME] = enabled }
    }

    suspend fun updateSoundEffects(enabled: Boolean) {
        context.dataStore.edit { it[Keys.SOUND_EFFECTS] = enabled }
    }

    suspend fun updateHapticFeedback(enabled: Boolean) {
        context.dataStore.edit { it[Keys.HAPTIC_FEEDBACK] = enabled }
    }

    suspend fun updateFavoriteCategory(categoryId: CategoryId) {
        context.dataStore.edit { it[Keys.FAVORITE_CATEGORY] = categoryId.name }
    }
}
