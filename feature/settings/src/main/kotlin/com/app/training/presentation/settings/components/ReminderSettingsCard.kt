package com.app.training.presentation.settings.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.domain.model.ReminderFrequency
import com.app.training.domain.model.ReminderSettings
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun ReminderSettingsCard(
    reminderSettings: ReminderSettings,
    onClick: () -> Unit
) {
    val reminderSummary = when (reminderSettings.frequency) {
        ReminderFrequency.OFF -> "Выключены"
        ReminderFrequency.DAILY -> "Каждый день в ${reminderSettings.formattedTime}"
        ReminderFrequency.EVERY_OTHER_DAY -> "Через день в ${reminderSettings.formattedTime}"
    }
    val remShape = RoundedCornerShape(18.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(remShape)
            .background(FitFlowColors.CardBackground, remShape)
            .border(1.dp, FitFlowColors.CardBorder, remShape)
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Outlined.Notifications,
                contentDescription = null,
                tint = FitFlowColors.BrandAccent
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "Напоминания о тренировках",
                    color = FitFlowColors.TextPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = reminderSummary,
                    color = if (reminderSettings.isEnabled) FitFlowColors.BrandAccent else FitFlowColors.TextSecondary,
                    fontSize = 12.5.sp
                )
            }
        }
        Text(
            text = "Изменить",
            color = FitFlowColors.BrandAccent,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
