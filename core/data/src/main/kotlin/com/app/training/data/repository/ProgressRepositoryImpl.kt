package com.app.training.data.repository

import com.app.training.data.local.db.dao.UserProgressDao
import com.app.training.data.local.db.entity.UserProgressEntity
import com.app.training.domain.model.UserProgress
import com.app.training.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProgressRepositoryImpl(
    private val userProgressDao: UserProgressDao
) : ProgressRepository {

    override fun getUserProgress(): Flow<UserProgress> =
        userProgressDao.getUserProgress().map { entity ->
            entity?.toDomain() ?: UserProgress(totalXp = 0, level = 1)
        }

    override suspend fun addXp(xpEarned: Int) {
        val currentEntity = userProgressDao.getUserProgressOnce()
        val currentXp = currentEntity?.totalXp ?: 0
        val newXp = currentXp + xpEarned
        val newLevel = UserProgress.calculateLevel(newXp)

        userProgressDao.insertOrUpdateProgress(
            UserProgressEntity(
                id = 1,
                totalXp = newXp,
                level = newLevel
            )
        )
    }

    override suspend fun resetProgress() {
        userProgressDao.insertOrUpdateProgress(
            UserProgressEntity(
                id = 1,
                totalXp = 0,
                level = 1
            )
        )
    }
}
