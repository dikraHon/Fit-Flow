package com.app.training.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.app.training.domain.model.UserProgress

@Entity(tableName = "user_progress")
data class UserProgressEntity(
    @PrimaryKey
    val id: Int = 1,
    val totalXp: Int = 0,
    val level: Int = 1
) {
    fun toDomain(): UserProgress = UserProgress(
        totalXp = totalXp,
        level = level
    )
}
