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
import com.app.training.domain.model.WorkoutPreset
import com.app.training.domain.model.WorkoutSettings

@Composable
internal fun WorkoutPresetsSection(
    presets: List<WorkoutPreset>,
    selectedPresetId: String,
    exercises: List<CustomExercise>,
    settings: WorkoutSettings,
    onAddPresetClick: () -> Unit,
    onSelectPreset: (String) -> Unit,
    onDeletePreset: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SectionHeader(title = "Карточки тренировок")
            SectionActionBadge(label = "Создать", onClick = onAddPresetClick)
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            val enabledNames = exercises.filter { it.isEnabled }.map { it.name }
            presets.forEach { preset ->
                val isSelected = preset.id == selectedPresetId
                val subtitle = if (preset.usesAllEnabledExercises) {
                    enabledNames.ifEmpty { CustomExercise.DEFAULT_EXERCISES.map { it.name } }
                        .joinToString(", ")
                } else {
                    preset.exerciseNames.joinToString(", ")
                }
                val durationSec = if (preset.usesAllEnabledExercises) settings.workIntervalSec else preset.workIntervalSec
                val setsCount = if (preset.usesAllEnabledExercises) settings.totalSets else preset.totalSets

                WorkoutPresetSettingsCard(
                    preset = preset,
                    subtitle = subtitle,
                    durationSec = durationSec,
                    setsCount = setsCount,
                    isSelected = isSelected,
                    onSelect = { onSelectPreset(preset.id) },
                    onDelete = if (!preset.isDefault) {
                        { onDeletePreset(preset.id) }
                    } else {
                        null
                    }
                )
            }
        }
    }
}
