package com.popera.app.core.data

import com.popera.app.core.model.Category
import com.popera.app.core.model.CategoryId
import com.popera.app.core.model.GameAvailability
import com.popera.app.core.model.GameDefinition

/**
 * Dados demonstrativos iniciais do Popera.
 * Claramente identificados como exemplos para validar arquitetura, catálogo e navegação.
 */
object DemoCatalogData {

    val categories: List<Category> = listOf(
        Category(
            id = CategoryId.MUSIC,
            name = "Música",
            subtitle = "Hits, álbuns, artistas e trilhas marcantes",
            isAvailable = true,
            accentColorHex = 0xFFFF4D6D
        ),
        Category(
            id = CategoryId.MOVIES,
            name = "Filmes",
            subtitle = "Clássicos, bilheterias, diretores e falas icônicas",
            isAvailable = true,
            accentColorHex = 0xFFFFC83D
        ),
        Category(
            id = CategoryId.SERIES_TV,
            name = "Séries e TV",
            subtitle = "Maratonas, aberturas, personagens e temporadas",
            isAvailable = true,
            accentColorHex = 0xFF00D2FF
        ),
        Category(
            id = CategoryId.VIDEOGAMES,
            name = "Videogames",
            subtitle = "Franquias, consoles, chefões e trilhas sonoras",
            isAvailable = true,
            accentColorHex = 0xFF7B61FF
        ),
        Category(
            id = CategoryId.FUTURE_EXPANSION,
            name = "Novas categorias",
            subtitle = "Espaço reservado para expansões temáticas futuras",
            isAvailable = false,
            accentColorHex = 0xFF8C92AC
        )
    )

    val games: List<GameDefinition> = listOf(
        GameDefinition(
            id = "demo_hit_relampago",
            title = "Hit Relâmpago (Demo)",
            categoryId = CategoryId.MUSIC,
            shortDescription = "Exemplo de desafio rápido em grupo sobre músicas, artistas e décadas.",
            minPlayers = 2,
            maxPlayers = 8,
            availability = GameAvailability.AVAILABLE,
            estimatedMinutes = 10,
            isDemo = true,
            modeContractId = "mode_quick_quiz"
        ),
        GameDefinition(
            id = "demo_cena_secreta",
            title = "Cena Secreta (Demo)",
            categoryId = CategoryId.MOVIES,
            shortDescription = "Exemplo de jogo social com pistas progressivas sobre filmes populares.",
            minPlayers = 3,
            maxPlayers = 10,
            availability = GameAvailability.AVAILABLE,
            estimatedMinutes = 15,
            isDemo = true,
            modeContractId = "mode_team_battle"
        ),
        GameDefinition(
            id = "demo_maratona_tv",
            title = "Desafio de Maratona (Demo)",
            categoryId = CategoryId.SERIES_TV,
            shortDescription = "Protótipo de modo em grupo para testar memória sobre séries e TV.",
            minPlayers = 2,
            maxPlayers = 8,
            availability = GameAvailability.IN_DEVELOPMENT,
            estimatedMinutes = 12,
            isDemo = true,
            modeContractId = "mode_quick_quiz"
        ),
        GameDefinition(
            id = "demo_press_start",
            title = "Linha do Tempo Gamer (Demo)",
            categoryId = CategoryId.VIDEOGAMES,
            shortDescription = "Conceito futuro para ordenar lançamentos e marcos dos videogames.",
            minPlayers = 2,
            maxPlayers = 6,
            availability = GameAvailability.COMING_SOON,
            estimatedMinutes = 15,
            isDemo = true,
            modeContractId = "mode_timeline"
        )
    )
}
