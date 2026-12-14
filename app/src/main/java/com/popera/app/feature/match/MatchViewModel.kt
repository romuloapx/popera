package com.popera.app.feature.match

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.popera.app.core.data.CatalogRepository
import com.popera.app.core.data.SessionRepository
import com.popera.app.core.model.GameDefinition
import com.popera.app.core.model.GameModeState
import com.popera.app.core.model.GameSession
import com.popera.app.core.model.Participant
import com.popera.app.core.model.ValidationResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MatchViewModel(
    private val catalogRepository: CatalogRepository,
    private val sessionRepository: SessionRepository
) : ViewModel() {

    val participants: StateFlow<List<Participant>> = sessionRepository.participants
    val activeSession: StateFlow<GameSession?> = sessionRepository.activeSession
    val modeState: StateFlow<GameModeState?> = sessionRepository.modeState

    private val _availableGames = MutableStateFlow(catalogRepository.getAvailableGames())
    val availableGames: StateFlow<List<GameDefinition>> = _availableGames.asStateFlow()

    private val _selectedGame = MutableStateFlow(catalogRepository.getAvailableGames().firstOrNull())
    val selectedGame: StateFlow<GameDefinition?> = _selectedGame.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun selectGame(game: GameDefinition) {
        _selectedGame.value = game
        _errorMessage.value = null
    }

    fun selectGameById(gameId: String) {
        catalogRepository.getGameById(gameId)?.let { game ->
            _selectedGame.value = game
            _errorMessage.value = null
        }
    }

    fun addParticipant(name: String) {
        val added = sessionRepository.addParticipant(name)
        _errorMessage.value = if (!added) {
            "Informe um nome válido e não repetido."
        } else {
            null
        }
    }

    fun removeParticipant(participantId: String) {
        sessionRepository.removeParticipant(participantId)
        _errorMessage.value = null
    }

    fun startSession() {
        val game = _selectedGame.value ?: run {
            _errorMessage.value = "Selecione um jogo disponível para iniciar."
            return
        }
        val category = catalogRepository.getCategoryById(game.categoryId) ?: run {
            _errorMessage.value = "Categoria do jogo não encontrada."
            return
        }

        when (val result = sessionRepository.startSession(game, category)) {
            is ValidationResult.Valid -> _errorMessage.value = null
            is ValidationResult.Invalid -> _errorMessage.value = result.reason
        }
    }

    fun finishSession() {
        sessionRepository.clearSession()
        _errorMessage.value = null
    }

    class Factory(
        private val catalogRepository: CatalogRepository,
        private val sessionRepository: SessionRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MatchViewModel(catalogRepository, sessionRepository) as T
        }
    }
}
