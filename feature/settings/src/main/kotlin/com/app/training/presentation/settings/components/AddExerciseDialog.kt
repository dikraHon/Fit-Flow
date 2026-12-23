package com.app.training.presentation.settings.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.ui.components.FitFlowGradientButton
import com.app.training.ui.components.FitFlowTextField
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun AddExerciseDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, Boolean, Int) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var isRepetitions by remember { mutableStateOf(true) }
    var targetValue by remember { mutableIntStateOf(15) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = FitFlowColors.DialogBackground,
        shape = RoundedCornerShape(22.dp),
        title = {
            Text(
                text = "Новое упражнение",
                color = FitFlowColors.TextPrimary,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FitFlowTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = "Например: Приседания"
                )

                Text(
                    text = "Тип цели:",
                    color = FitFlowColors.TextSecondary,
                    fontSize = 13.sp
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = isRepetitions,
                            onClick = {
                                isRepetitions = true
                                targetValue = 15
                            },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = FitFlowColors.BrandAccent,
                                unselectedColor = FitFlowColors.TextSecondary
                            )
                        )
                        Text("Повторения", color = FitFlowColors.TextPrimary, fontSize = 13.5.sp)
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = !isRepetitions,
                            onClick = {
                                isRepetitions = false
                                targetValue = 45
                            },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = FitFlowColors.BrandAccent,
                                unselectedColor = FitFlowColors.TextSecondary
                            )
                        )
                        Text("Секунды", color = FitFlowColors.TextPrimary, fontSize = 13.5.sp)
                    }
                }

                SettingStepperRow(
                    title = if (isRepetitions) "Повторений:" else "Секунд:",
                    valueText = "$targetValue",
                    onDecrement = {
                        val step = if (isRepetitions) 1 else 5
                        targetValue = (targetValue - step).coerceAtLeast(1)
                    },
                    onIncrement = {
                        val step = if (isRepetitions) 1 else 5
                        targetValue += step
                    }
                )
            }
        },
        confirmButton = {
            FitFlowGradientButton(
                text = "Добавить",
                onClick = { onConfirm(name, isRepetitions, targetValue) },
                enabled = name.isNotBlank(),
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
