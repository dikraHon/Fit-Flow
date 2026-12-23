package com.app.training.presentation.timer.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun TimerTopBar(
    isWorkInterval: Boolean,
    onOpenMenu: () -> Unit,
    onFinishEarly: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onOpenMenu) {
            Icon(
                imageVector = Icons.Outlined.Menu,
                contentDescription = "Меню",
                tint = FitFlowColors.BrandAccent
            )
        }

        Text(
            text = if (isWorkInterval) "Тренировка" else "Отдых",
            color = FitFlowColors.TextPrimary,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        IconButton(onClick = onFinishEarly) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Завершить тренировку",
                tint = FitFlowColors.TextSecondary
            )
        }
    }
}
