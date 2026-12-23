package com.app.training.data.repository

import com.app.training.data.local.datastore.UserProfileDataStore
import com.app.training.domain.model.UserProfile
import com.app.training.domain.repository.UserProfileRepository
import kotlinx.coroutines.flow.Flow

class UserProfileRepositoryImpl(
    private val userProfileDataStore: UserProfileDataStore
) : UserProfileRepository {

    override fun getUserProfile(): Flow<UserProfile> = userProfileDataStore.userProfileFlow

    override suspend fun saveUserName(name: String) {
        userProfileDataStore.saveUserName(name)
    }
}
