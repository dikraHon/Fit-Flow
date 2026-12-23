package com.app.training.presentation.settings.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.domain.model.CustomExercise
import com.app.training.ui.components.FitFlowGradientButton
import com.app.training.ui.components.FitFlowTextField
import com.app.training.ui.theme.FitFlowColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun AddWorkoutPresetDialog(
    availableExercises: List<CustomExercise>,
    defaultWorkSec: Int,
    defaultTotalSets: Int,
    onDismiss: () -> Unit,
    onConfirm: (String, List<String>, Int, Int, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    val selectedExercises = remember {
        mutableStateListOf<String>().apply {
            addAll(availableExercises.take(2).map { it.name })
        }
    }
    var workSec by remember { mutableIntStateOf(defaultWorkSec) }
    var totalSets by remember { mutableIntStateOf(defaultTotalSets) }
    var level by remember { mutableStateOf("Средний уровень") }
    val levels = listOf("Начальный", "Средний уровень", "Pro уровень")

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = FitFlowColors.DialogBackground,
        shape = RoundedCornerShape(22.dp),
        title = {
            Text(
                text = "Новая карточка тренировки",
                color = FitFlowColors.TextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FitFlowTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = "Например: Утренний пресс"
                )

                Text(
                    text = "Упражнения в тренировке:",
                    color = FitFlowColors.TextSecondary,
                    fontSize = 12.5.sp
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    availableExercises.forEach { ex ->
                        val checked = selectedExercises.contains(ex.name)
                        val chipShape = RoundedCornerShape(12.dp)
                        Box(
                            modifier = Modifier
                                .clip(chipShape)
                                .background(if (checked) FitFlowColors.DrawerActiveBg else FitFlowColors.InputBackground)
                                .border(
                                    1.dp,
                                    if (checked) FitFlowColors.CardAccentBorder else FitFlowColors.CardBorder,
                                    chipShape
                                )
                                .clickable {
                                    if (checked) selectedExercises.remove(ex.name)
                                    else selectedExercises.add(ex.name)
                                }
                                .padding(horizontal = 12.dp, vertical = 7.dp)
                        ) {
                            Text(
                                text = ex.name,
                                color = if (checked) FitFlowColors.CyanStart else FitFlowColors.TextSecondary,
                                fontSize = 12.5.sp
                            )
                        }
                    }
                }

                SettingStepperRow(
                    title = "Работа (сек)",
                    valueText = "$workSec сек",
                    onDecrement = { workSec = (workSec - 5).coerceAtLeast(10) },
                    onIncrement = { workSec = (workSec + 5).coerceAtMost(300) }
                )

                SettingStepperRow(
                    title = "Подходы",
                    valueText = "$totalSets подх.",
                    onDecrement = { totalSets = (totalSets - 1).coerceAtLeast(1) },
                    onIncrement = { totalSets = (totalSets + 1).coerceAtMost(50) }
                )

                Text(
                    text = "Уровень сложности:",
                    color = FitFlowColors.TextSecondary,
                    fontSize = 12.5.sp
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    levels.forEach { lvl ->
                        val isSel = level == lvl
                        val shape = RoundedCornerShape(10.dp)
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(shape)
                                .background(if (isSel) FitFlowColors.DrawerActiveBg else FitFlowColors.InputBackground)
                                .border(
                                    1.dp,
                                    if (isSel) FitFlowColors.CardAccentBorder else FitFlowColors.CardBorder,
                                    shape
                                )
                                .clickable { level = lvl }
                                .padding(vertical = 8.dp, horizontal = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = lvl.replace(" уровень", ""),
                                color = if (isSel) FitFlowColors.CyanStart else FitFlowColors.TextSecondary,
                                fontSize = 11.5.sp,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            FitFlowGradientButton(
                text = "Сохранить",
                onClick = {
                    onConfirm(name, selectedExercises.toList(), workSec, totalSets, level)
                },
                enabled = name.isNotBlank() && selectedExercises.isNotEmpty(),
                modifier = Modifier.height(46.dp)
            )
        },
        dismissButton = {
            OutlinedButton(
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, FitFlowColors.CardBorder)
            ) {
                Text("Отмена", color = FitFlowColors.TextSecondary)
            }
        }
    )
}
