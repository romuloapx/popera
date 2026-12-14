package com.popera.app.core.data

import com.popera.app.core.model.Category
import com.popera.app.core.model.CategoryId
import com.popera.app.core.model.GameAvailability
import com.popera.app.core.model.GameDefinition

class CatalogRepository(
    private val categoriesSource: List<Category> = DemoCatalogData.categories,
    private val gamesSource: List<GameDefinition> = DemoCatalogData.games
) {
    fun getCategories(): List<Category> = categoriesSource

    fun getAvailableCategories(): List<Category> = categoriesSource.filter { it.isAvailable }

    fun getCategoryById(id: CategoryId): Category? = categoriesSource.find { it.id == id }

    fun getGames(): List<GameDefinition> = gamesSource

    fun getAvailableGames(): List<GameDefinition> =
        gamesSource.filter { it.availability == GameAvailability.AVAILABLE }

    fun getGamesByCategory(categoryId: CategoryId): List<GameDefinition> =
        gamesSource.filter { it.categoryId == categoryId }

    fun getGameById(gameId: String): GameDefinition? =
        gamesSource.find { it.id == gameId }
}
