package com.popera.app.core.model

/**
 * Extensible contract for future game modes in Popera.
 *
 * New party game mechanics can implement this interface and register themselves
 * in [GameEngineRegistry] without modifying navigation or session management.
 */
interface GameModeContract {
    val contractId: String
    val modeName: String
    val supportsTeams: Boolean

    fun validateParticipants(participants: List<Participant>, game: GameDefinition): ValidationResult
    fun createInitialState(session: GameSession): GameModeState
}

sealed interface ValidationResult {
    data object Valid : ValidationResult
    data class Invalid(val reason: String) : ValidationResult
}

data class GameModeState(
    val contractId: String,
    val roundNumber: Int = 1,
    val statusMessage: String,
    val isPlaceholder: Boolean = true
)

class SkeletonGameModeContract(
    override val contractId: String,
    override val modeName: String,
    override val supportsTeams: Boolean = false
) : GameModeContract {

    override fun validateParticipants(
        participants: List<Participant>,
        game: GameDefinition
    ): ValidationResult {
        return when {
            participants.size < game.minPlayers ->
                ValidationResult.Invalid("Mínimo de ${game.minPlayers} participantes necessário.")
            participants.size > game.maxPlayers ->
                ValidationResult.Invalid("Máximo de ${game.maxPlayers} participantes permitido.")
            else -> ValidationResult.Valid
        }
    }

    override fun createInitialState(session: GameSession): GameModeState {
        return GameModeState(
            contractId = contractId,
            roundNumber = 1,
            statusMessage = "Área reservada para a execução de '${session.selectedGame.title}' (${session.participants.size} participantes).",
            isPlaceholder = true
        )
    }
}

object GameEngineRegistry {
    private val contracts = mutableMapOf<String, GameModeContract>()

    init {
        register(SkeletonGameModeContract("mode_quick_quiz", "Desafio Rápido (Esqueleto)"))
        register(SkeletonGameModeContract("mode_team_battle", "Batalha em Grupo (Esqueleto)", supportsTeams = true))
        register(SkeletonGameModeContract("mode_timeline", "Linha do Tempo (Esqueleto)"))
    }

    fun register(contract: GameModeContract) {
        contracts[contract.contractId] = contract
    }

    fun resolve(contractId: String): GameModeContract {
        return contracts[contractId] ?: SkeletonGameModeContract(contractId, "Modo Genérico (Esqueleto)")
    }
}
