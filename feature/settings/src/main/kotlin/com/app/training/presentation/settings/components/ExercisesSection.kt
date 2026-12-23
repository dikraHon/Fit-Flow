package com.app.training.presentation.settings.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.training.domain.model.CustomExercise

@Composable
internal fun ExercisesSection(
    exercises: List<CustomExercise>,
    onAddExerciseClick: () -> Unit,
    onToggleExercise: (Long, Boolean) -> Unit,
    onUpdateTarget: (Long, Int) -> Unit,
    onRequestDelete: (CustomExercise) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SectionHeader(title = "Мои упражнения")
            SectionActionBadge(label = "Добавить", onClick = onAddExerciseClick)
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            exercises.forEach { exercise ->
                ExerciseRow(
                    exercise = exercise,
                    onToggle = { enabled -> onToggleExercise(exercise.id, enabled) },
                    onIncrement = {
                        val step = if (exercise.isRepetitions) 1 else 5
                        onUpdateTarget(exercise.id, exercise.targetValue + step)
                    },
                    onDecrement = {
                        val step = if (exercise.isRepetitions) 1 else 5
                        onUpdateTarget(exercise.id, exercise.targetValue - step)
                    },
                    onDelete = { onRequestDelete(exercise) }
                )
            }
        }
    }
}
