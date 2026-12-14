package com.popera.app

import com.popera.app.core.data.CatalogRepository
import com.popera.app.core.model.CategoryId
import com.popera.app.core.model.GameAvailability
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogRepositoryTest {

    private val repository = CatalogRepository()

    @Test
    fun `available categories exclude future expansion placeholder`() {
        val available = repository.getAvailableCategories()
        assertEquals(4, available.size)
        assertTrue(available.none { it.id == CategoryId.FUTURE_EXPANSION })
    }

    @Test
    fun `available games only return games with AVAILABLE status`() {
        val availableGames = repository.getAvailableGames()
        assertTrue(availableGames.isNotEmpty())
        assertTrue(availableGames.all { it.availability == GameAvailability.AVAILABLE })
    }

    @Test
    fun `filtering games by category returns matching games`() {
        val musicGames = repository.getGamesByCategory(CategoryId.MUSIC)
        assertTrue(musicGames.isNotEmpty())
        assertTrue(musicGames.all { it.categoryId == CategoryId.MUSIC })
    }
}
