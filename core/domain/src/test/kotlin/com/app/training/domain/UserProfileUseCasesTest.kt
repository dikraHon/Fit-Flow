package com.app.training.domain

import com.app.training.domain.model.UserProfile
import com.app.training.domain.repository.UserProfileRepository
import com.app.training.domain.usecase.GetUserProfileUseCase
import com.app.training.domain.usecase.SaveUserNameUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UserProfileUseCasesTest {

    @Test
    fun trimsAndSavesValidNameAndIgnoresBlank() = runBlocking {
        val state = MutableStateFlow(UserProfile())
        val repo = object : UserProfileRepository {
            override fun getUserProfile(): Flow<UserProfile> = state
            override suspend fun saveUserName(name: String) {
                state.value = UserProfile(name = name)
            }
        }

        val getProfile = GetUserProfileUseCase(repo)
        val saveName = SaveUserNameUseCase(repo)

        assertFalse(getProfile().first().isRegistered)

        saveName("   ")
        assertFalse(getProfile().first().isRegistered)

        saveName("  Алина  ")
        val saved = getProfile().first()
        assertTrue(saved.isRegistered)
        assertEquals("Алина", saved.name)
    }
}
