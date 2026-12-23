package com.app.training.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.app.training.data.local.db.dao.CustomExerciseDao
import com.app.training.data.local.db.dao.UserProgressDao
import com.app.training.data.local.db.dao.WorkoutResultDao
import com.app.training.data.local.db.entity.CustomExerciseEntity
import com.app.training.data.local.db.entity.UserProgressEntity
import com.app.training.data.local.db.entity.WorkoutResultEntity

data class DatabaseConfig(
    val name: String = "fitflow_db"
)

@Database(
    entities = [
        WorkoutResultEntity::class,
        UserProgressEntity::class,
        CustomExerciseEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class FitFlowDatabase : RoomDatabase() {
    abstract fun workoutResultDao(): WorkoutResultDao
    abstract fun userProgressDao(): UserProgressDao
    abstract fun customExerciseDao(): CustomExerciseDao
}
