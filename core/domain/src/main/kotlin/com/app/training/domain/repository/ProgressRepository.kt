package com.app.training.domain.repository

import com.app.training.domain.model.UserProgress
import kotlinx.coroutines.flow.Flow

interface ProgressRepository {
    fun getUserProgress(): Flow<UserProgress>
    suspend fun addXp(xpEarned: Int)
    suspend fun resetProgress()
}
