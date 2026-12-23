package com.app.training.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.ui.theme.FitFlowColors

@Composable
fun FitFlowReminderDialog(
    initialFrequencyIndex: Int,
    initialHour: Int,
    initialMinute: Int,
    onDismiss: () -> Unit,
    onSave: (frequencyIndex: Int, hour: Int, minute: Int) -> Unit
) {
    var selectedFrequency by remember { mutableIntStateOf(initialFrequencyIndex.coerceIn(0, 2)) }
    var hour by remember { mutableIntStateOf(initialHour.coerceIn(0, 23)) }
    var minute by remember { mutableIntStateOf(initialMinute.coerceIn(0, 59)) }

    val options = remember { listOf("Выкл", "Каждый день", "Через день") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = FitFlowColors.DialogBackground,
        shape = RoundedCornerShape(24.dp),
        title = {
            Text(
                text = "Напоминания",
                color = FitFlowColors.TextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "Выбери, как часто напоминать о тренировке:",
                    color = FitFlowColors.TextSecondary,
                    fontSize = 13.5.sp
                )

                ReminderFrequencySelector(
                    options = options,
                    selectedIndex = selectedFrequency,
                    onSelect = { selectedFrequency = it }
                )

                if (selectedFrequency != 0) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Время напоминания",
                        color = FitFlowColors.TextSecondary,
                        fontSize = 13.sp
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(FitFlowColors.InputBackground)
                            .border(1.dp, FitFlowColors.InputBorder, RoundedCornerShape(16.dp))
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TimeUnitStepper(
                            value = "%02d".format(hour),
                            onDecrement = { hour = (hour + 23) % 24 },
                            onIncrement = { hour = (hour + 1) % 24 }
                        )
                        Text(
                            text = ":",
                            color = FitFlowColors.BrandAccent,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp)
                        )
                        TimeUnitStepper(
                            value = "%02d".format(minute),
                            onDecrement = { minute = (minute + 55) % 60 },
                            onIncrement = { minute = (minute + 5) % 60 }
                        )
                    }
                }
            }
        },
        confirmButton = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FitFlowGradientButton(
                    text = "Сохранить",
                    onClick = { onSave(selectedFrequency, hour, minute) },
                    modifier = Modifier.height(48.dp)
                )
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, FitFlowColors.InputBorder)
                ) {
                    Text(
                        text = "Отмена",
                        color = FitFlowColors.TextSecondary
                    )
                }
            }
        }
    )
}
