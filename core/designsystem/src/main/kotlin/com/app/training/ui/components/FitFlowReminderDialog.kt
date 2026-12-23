package com.app.training.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.ui.theme.FitFlowColors

/**
 * Shared dark FitFlow dialog for configuring local workout reminder notifications.
 * frequencyIndex: 0 = Off, 1 = Daily, 2 = Every other day.
 */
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
        containerColor = Color(0xFF041428),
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

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    options.forEachIndexed { index, label ->
                        val isSelected = selectedFrequency == index
                        val shape = RoundedCornerShape(14.dp)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(shape)
                                .background(
                                    color = if (isSelected) FitFlowColors.DrawerActiveBg else FitFlowColors.InputBackground,
                                    shape = shape
                                )
                                .border(
                                    width = if (isSelected) 1.2.dp else 1.dp,
                                    color = if (isSelected) FitFlowColors.DrawerActiveBorder else FitFlowColors.InputBorder,
                                    shape = shape
                                )
                                .clickable { selectedFrequency = index }
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = label,
                                color = if (isSelected) FitFlowColors.DrawerActiveContent else FitFlowColors.TextPrimary,
                                fontSize = 15.sp,
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                            )
                            Box(
                                modifier = Modifier
                                    .size(16.dp)
                                    .clip(CircleShape)
                                    .border(
                                        width = 2.dp,
                                        color = if (isSelected) FitFlowColors.CyanStart else FitFlowColors.InputBorder,
                                        shape = CircleShape
                                    )
                                    .background(
                                        if (isSelected) FitFlowColors.CyanStart else Color.Transparent,
                                        CircleShape
                                    )
                            )
                        }
                    }
                }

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

@Composable
private fun TimeUnitStepper(
    value: String,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(
            onClick = onDecrement,
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(FitFlowColors.InputBorder.copy(alpha = 0.4f))
        ) {
            Icon(
                imageVector = Icons.Default.Remove,
                contentDescription = "Меньше",
                tint = FitFlowColors.TextPrimary,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = value,
            color = FitFlowColors.TextPrimary,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.width(34.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        IconButton(
            onClick = onIncrement,
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(FitFlowColors.InputBorder.copy(alpha = 0.4f))
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Больше",
                tint = FitFlowColors.TextPrimary,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}
