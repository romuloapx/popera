package com.popera.app.core.model

enum class CategoryId {
    MUSIC,
    MOVIES,
    SERIES_TV,
    VIDEOGAMES,
    FUTURE_EXPANSION
}

data class Category(
    val id: CategoryId,
    val name: String,
    val subtitle: String,
    val isAvailable: Boolean = true,
    val accentColorHex: Long
)

enum class GameAvailability(val label: String) {
    AVAILABLE("Disponível"),
    IN_DEVELOPMENT("Em desenvolvimento"),
    COMING_SOON("Futuro lançamento")
}

data class GameDefinition(
    val id: String,
    val title: String,
    val categoryId: CategoryId,
    val shortDescription: String,
    val minPlayers: Int,
    val maxPlayers: Int,
    val availability: GameAvailability,
    val estimatedMinutes: Int,
    val isDemo: Boolean = true,
    val modeContractId: String
) {
    val playersLabel: String
        get() = "$minPlayers–$maxPlayers jogadores"
}

data class Participant(
    val id: String,
    val name: String,
    val score: Int = 0
)

enum class SessionStatus {
    PREPARING,
    READY_FOR_EXECUTION,
    FINISHED
}

data class GameSession(
    val id: String,
    val selectedGame: GameDefinition,
    val selectedCategory: Category,
    val participants: List<Participant>,
    val status: SessionStatus = SessionStatus.PREPARING,
    val createdAtMillis: Long = System.currentTimeMillis()
)

data class UserPreferences(
    val playerName: String = "Jogador Popera",
    val preferDarkTheme: Boolean = true,
    val soundEffectsEnabled: Boolean = true,
    val hapticFeedbackEnabled: Boolean = true,
    val favoriteCategoryId: CategoryId = CategoryId.MUSIC
)
