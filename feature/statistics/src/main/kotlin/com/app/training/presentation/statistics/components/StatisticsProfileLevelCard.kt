package com.app.training.presentation.statistics.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.domain.model.UserProgress
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun StatisticsProfileLevelCard(
    userName: String,
    userProgress: UserProgress
) {
    val cardShape = RoundedCornerShape(22.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(FitFlowColors.CardBackground, cardShape)
            .border(1.dp, FitFlowColors.CardAccentBorder.copy(alpha = 0.65f), cardShape)
            .padding(18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .shadow(
                        elevation = 10.dp,
                        shape = CircleShape,
                        ambientColor = FitFlowColors.CyanStart.copy(alpha = 0.45f),
                        spotColor = FitFlowColors.CyanStart.copy(alpha = 0.45f)
                    )
                    .clip(CircleShape)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(FitFlowColors.CyanStart, FitFlowColors.BlueEnd)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                if (userName.isNotBlank()) {
                    Text(
                        text = userName,
                        color = FitFlowColors.TextPrimary,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Уровень ${userProgress.level}",
                        color = if (userName.isNotBlank()) FitFlowColors.TextSecondary else FitFlowColors.TextPrimary,
                        fontSize = if (userName.isNotBlank()) 15.sp else 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "• ${userProgress.totalXp} XP",
                        color = FitFlowColors.BrandAccent,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(FitFlowColors.BarTrackInactive)
        ) {
            val fraction = userProgress.progressPercentage.coerceIn(0f, 1f)
            if (fraction > 0f) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraction)
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(FitFlowColors.CyanStart, FitFlowColors.BlueEnd)
                            )
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "${userProgress.xpInCurrentLevel} XP",
                color = FitFlowColors.BrandAccent,
                fontSize = 11.5.sp
            )
            Text(
                text = "${userProgress.nextLevelXp} XP до уровня ${userProgress.level + 1}",
                color = FitFlowColors.TextSecondary,
                fontSize = 11.5.sp
            )
        }
    }
}
