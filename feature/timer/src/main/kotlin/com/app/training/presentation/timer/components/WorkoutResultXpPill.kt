package com.app.training.presentation.timer.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun WorkoutResultXpPill(
    xpEarned: Int
) {
    val xpPillShape = RoundedCornerShape(100.dp)
    Row(
        modifier = Modifier
            .width(254.dp)
            .height(81.dp)
            .shadow(
                elevation = 10.dp,
                shape = xpPillShape,
                ambientColor = FitFlowColors.CyanGlowStrong,
                spotColor = FitFlowColors.CyanGlowStrong
            )
            .clip(xpPillShape)
            .background(FitFlowColors.CardBackgroundSolid, xpPillShape)
            .border(1.dp, FitFlowColors.CardAccentBorder, xpPillShape)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .border(1.dp, FitFlowColors.CardAccentBorder.copy(alpha = 0.65f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "XP",
                color = FitFlowColors.CardAccentBorder,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column {
            Text(
                text = "+$xpEarned XP",
                style = TextStyle(
                    brush = Brush.horizontalGradient(
                        colors = listOf(FitFlowColors.CyanStart, FitFlowColors.BlueEnd)
                    ),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            )
            Text(
                text = "Получено за тренировку",
                color = FitFlowColors.TextSecondary,
                fontSize = 11.5.sp
            )
        }
    }
}
