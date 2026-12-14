package com.popera.app.feature.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.popera.app.core.data.PreferencesRepository
import com.popera.app.core.model.CategoryId
import com.popera.app.core.model.UserPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val preferencesRepository: PreferencesRepository
) : ViewModel() {

    val preferences: StateFlow<UserPreferences> = preferencesRepository.userPreferences
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = UserPreferences()
        )

    fun updatePlayerName(name: String) {
        viewModelScope.launch {
            preferencesRepository.updatePlayerName(name)
        }
    }

    fun updateDarkTheme(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.updateDarkTheme(enabled)
        }
    }

    fun updateSoundEffects(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.updateSoundEffects(enabled)
        }
    }

    fun updateHapticFeedback(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.updateHapticFeedback(enabled)
        }
    }

    fun updateFavoriteCategory(categoryId: CategoryId) {
        viewModelScope.launch {
            preferencesRepository.updateFavoriteCategory(categoryId)
        }
    }

    class Factory(
        private val preferencesRepository: PreferencesRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ProfileViewModel(preferencesRepository) as T
        }
    }
}
