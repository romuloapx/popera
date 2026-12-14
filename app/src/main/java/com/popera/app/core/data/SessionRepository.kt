package com.popera.app.core.data

import com.popera.app.core.model.Category
import com.popera.app.core.model.GameDefinition
import com.popera.app.core.model.GameEngineRegistry
import com.popera.app.core.model.GameModeState
import com.popera.app.core.model.GameSession
import com.popera.app.core.model.Participant
import com.popera.app.core.model.SessionStatus
import com.popera.app.core.model.ValidationResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class SessionRepository {

    private val _participants = MutableStateFlow(
        listOf(
            Participant(id = "p1", name = "Ana"),
            Participant(id = "p2", name = "Lucas")
        )
    )
    val participants: StateFlow<List<Participant>> = _participants.asStateFlow()

    private val _activeSession = MutableStateFlow<GameSession?>(null)
    val activeSession: StateFlow<GameSession?> = _activeSession.asStateFlow()

    private val _modeState = MutableStateFlow<GameModeState?>(null)
    val modeState: StateFlow<GameModeState?> = _modeState.asStateFlow()

    fun addParticipant(rawName: String): Boolean {
        val trimmed = rawName.trim()
        if (trimmed.isBlank()) return false
        if (_participants.value.any { it.name.equals(trimmed, ignoreCase = true) }) return false

        val newParticipant = Participant(
            id = UUID.randomUUID().toString(),
            name = trimmed
        )
        _participants.value = _participants.value + newParticipant
        return true
    }

    fun removeParticipant(participantId: String) {
        _participants.value = _participants.value.filterNot { it.id == participantId }
    }

    fun startSession(game: GameDefinition, category: Category): ValidationResult {
        val currentParticipants = _participants.value
        val contract = GameEngineRegistry.resolve(game.modeContractId)
        val validation = contract.validateParticipants(currentParticipants, game)
        if (validation is ValidationResult.Invalid) {
            return validation
        }

        val session = GameSession(
            id = UUID.randomUUID().toString(),
            selectedGame = game,
            selectedCategory = category,
            participants = currentParticipants,
            status = SessionStatus.READY_FOR_EXECUTION
        )
        _activeSession.value = session
        _modeState.value = contract.createInitialState(session)
        return ValidationResult.Valid
    }

    fun clearSession() {
        _activeSession.value = null
        _modeState.value = null
    }
}
