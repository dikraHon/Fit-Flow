package com.app.training.presentation.timer.components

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
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun SetProgressCard(
    currentSet: Int,
    totalSets: Int,
    targetText: String,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(22.dp)
    val safeTotal = totalSets.coerceAtLeast(1)
    val segmentCount = safeTotal.coerceAtMost(20)
    val activeSegments = ((currentSet.toFloat() / safeTotal.toFloat()) * segmentCount)
        .toInt()
        .coerceIn(1, segmentCount)

    Row(
        modifier = modifier
            .clip(shape)
            .background(FitFlowColors.TimerCardBg, shape)
            .border(1.dp, FitFlowColors.CardBorder, shape)
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(FitFlowColors.TimerIconBg)
                .border(1.dp, FitFlowColors.BrandAccent.copy(alpha = 0.35f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.FitnessCenter,
                contentDescription = null,
                tint = FitFlowColors.BrandAccent,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Текущий подход",
                color = FitFlowColors.TextSecondary,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "$currentSet из $safeTotal",
                color = FitFlowColors.TextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (index in 0 until segmentCount) {
                    val isActive = index < activeSegments
                    val pillShape = RoundedCornerShape(3.dp)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(11.dp)
                            .clip(pillShape)
                            .then(
                                if (isActive) {
                                    Modifier.background(
                                        brush = Brush.verticalGradient(
                                            colors = listOf(FitFlowColors.CyanStart, FitFlowColors.BlueEnd)
                                        ),
                                        shape = pillShape
                                    )
                                } else {
                                    Modifier.background(FitFlowColors.TimerSegmentInactive, pillShape)
                                }
                            )
                    )
                }
            }

            if (targetText.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = targetText,
                    color = FitFlowColors.TextPlaceholder,
                    fontSize = 12.5.sp
                )
            }
        }
    }
}
