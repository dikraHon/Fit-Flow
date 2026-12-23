package com.app.training.presentation.timer.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.domain.model.WorkoutResult
import com.app.training.ui.components.FitFlowGradientButton
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun WorkoutResultCard(
    result: WorkoutResult,
    onDismiss: () -> Unit
) {
    val outerShape = RoundedCornerShape(24.dp)
    val outerGradient = Brush.linearGradient(
        colorStops = arrayOf(
            0.31f to FitFlowColors.ResultBgStart,
            0.98f to FitFlowColors.ResultBgEnd
        ),
        start = Offset(0f, 0f),
        end = Offset(600f, 1100f)
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp)
            .shadow(
                elevation = 14.dp,
                shape = outerShape,
                ambientColor = FitFlowColors.CyanGlow,
                spotColor = FitFlowColors.CyanGlow
            )
            .clip(outerShape)
            .background(brush = outerGradient, shape = outerShape)
            .border(1.dp, FitFlowColors.CardAccentBorder.copy(alpha = 0.7f), outerShape)
            .padding(horizontal = 20.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Outlined.CheckCircle,
                contentDescription = null,
                tint = FitFlowColors.CardAccentBorder,
                modifier = Modifier
                    .padding(top = 2.dp)
                    .size(28.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "Тренировка окончена!",
                    color = FitFlowColors.TextPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "Отличная работа! Ты становишься\nсильнее с каждым днём.",
                    color = FitFlowColors.TextSecondary,
                    fontSize = 12.5.sp,
                    lineHeight = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        WorkoutResultXpPill(xpEarned = result.xpEarned)

        Spacer(modifier = Modifier.height(22.dp))

        WorkoutResultStatsTable(result = result)

        Spacer(modifier = Modifier.height(18.dp))

        FitFlowGradientButton(
            text = "Отлично!",
            onClick = onDismiss,
            modifier = Modifier.height(48.dp)
        )
    }
}
