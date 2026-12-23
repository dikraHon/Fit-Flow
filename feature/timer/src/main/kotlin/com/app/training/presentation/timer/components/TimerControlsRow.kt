package com.app.training.presentation.timer.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.ui.components.FitFlowGradientButton
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun TimerControlsRow(
    isPaused: Boolean,
    onTogglePause: () -> Unit,
    onNextClicked: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        FitFlowGradientButton(
            text = if (isPaused) "Старт" else "Пауза",
            onClick = onTogglePause,
            modifier = Modifier
                .weight(1f)
                .height(52.dp)
        )

        TimerOutlinedNextButton(
            onClick = onNextClicked,
            modifier = Modifier
                .weight(1f)
                .height(52.dp)
        )
    }
}

@Composable
private fun TimerOutlinedNextButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(16.dp)
    val borderBrush = Brush.horizontalGradient(
        colors = listOf(FitFlowColors.CyanStart, FitFlowColors.BlueEnd)
    )

    Box(
        modifier = modifier
            .clip(shape)
            .background(FitFlowColors.TimerOutlineButtonBg, shape)
            .border(width = 1.2.dp, brush = borderBrush, shape = shape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Далее",
            color = FitFlowColors.TextPrimary,
            fontSize = 17.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
