package com.popera.app

import com.popera.app.core.data.CatalogRepository
import com.popera.app.core.data.SessionRepository
import com.popera.app.core.model.SessionStatus
import com.popera.app.core.model.ValidationResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SessionRepositoryTest {

    private val catalogRepository = CatalogRepository()

    @Test
    fun `adding blank or duplicate participant is rejected`() {
        val sessionRepo = SessionRepository()
        val initialCount = sessionRepo.participants.value.size

        assertFalse(sessionRepo.addParticipant("   "))
        assertFalse(sessionRepo.addParticipant("ana"))
        assertEquals(initialCount, sessionRepo.participants.value.size)

        assertTrue(sessionRepo.addParticipant("Marina"))
        assertEquals(initialCount + 1, sessionRepo.participants.value.size)
    }

    @Test
    fun `starting session with valid participants creates active session`() {
        val sessionRepo = SessionRepository()
        val game = catalogRepository.getAvailableGames().first()
        val category = catalogRepository.getCategoryById(game.categoryId)!!

        val result = sessionRepo.startSession(game, category)

        assertTrue(result is ValidationResult.Valid)
        assertNotNull(sessionRepo.activeSession.value)
        assertEquals(SessionStatus.READY_FOR_EXECUTION, sessionRepo.activeSession.value?.status)
        assertNotNull(sessionRepo.modeState.value)

        sessionRepo.clearSession()
        assertNull(sessionRepo.activeSession.value)
    }

    @Test
    fun `starting session below minimum participants fails validation`() {
        val sessionRepo = SessionRepository()
        sessionRepo.participants.value.forEach { sessionRepo.removeParticipant(it.id) }

        val game = catalogRepository.getAvailableGames().first()
        val category = catalogRepository.getCategoryById(game.categoryId)!!

        val result = sessionRepo.startSession(game, category)

        assertTrue(result is ValidationResult.Invalid)
        assertNull(sessionRepo.activeSession.value)
    }
}
