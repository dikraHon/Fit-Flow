package com.app.training.domain.usecase

import com.app.training.domain.model.UserProfile
import com.app.training.domain.repository.UserProfileRepository
import kotlinx.coroutines.flow.Flow

class GetUserProfileUseCase(
    private val userProfileRepository: UserProfileRepository
) {
    operator fun invoke(): Flow<UserProfile> = userProfileRepository.getUserProfile()
}

class SaveUserNameUseCase(
    private val userProfileRepository: UserProfileRepository
) {
    suspend operator fun invoke(name: String) {
        val trimmed = name.trim()
        if (trimmed.isNotEmpty()) {
            userProfileRepository.saveUserName(trimmed)
        }
    }
}
