package com.app.training.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.app.training.domain.model.CustomExercise

@Entity(tableName = "custom_exercises")
data class CustomExerciseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val isRepetitions: Boolean,
    val targetValue: Int,
    val isEnabled: Boolean,
    val isDefault: Boolean
) {
    fun toDomain(): CustomExercise = CustomExercise(
        id = id,
        name = name,
        isRepetitions = isRepetitions,
        targetValue = targetValue,
        isEnabled = isEnabled,
        isDefault = isDefault
    )

    companion object {
        fun fromDomain(model: CustomExercise): CustomExerciseEntity = CustomExerciseEntity(
            id = model.id,
            name = model.name,
            isRepetitions = model.isRepetitions,
            targetValue = model.targetValue,
            isEnabled = model.isEnabled,
            isDefault = model.isDefault
        )
    }
}
