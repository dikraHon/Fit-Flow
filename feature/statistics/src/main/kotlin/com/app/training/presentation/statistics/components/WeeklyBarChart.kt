package com.app.training.presentation.statistics.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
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
import com.app.training.presentation.statistics.DayActivity
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun WeeklyBarChart(weeklyActivity: List<DayActivity>) {
    val maxCount = (weeklyActivity.maxOfOrNull { it.count } ?: 1).coerceAtLeast(1)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Bottom
    ) {
        weeklyActivity.forEach { dayActivity ->
            val barRatio = dayActivity.count.toFloat() / maxCount.toFloat()
            val barHeight = (barRatio * 56).dp.coerceAtLeast(14.dp)
            val barShape = RoundedCornerShape(6.dp)

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom
            ) {
                if (dayActivity.count > 0) {
                    Text(
                        text = "${dayActivity.count}",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = FitFlowColors.BrandAccent
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                }

                Box(
                    modifier = Modifier
                        .width(18.dp)
                        .height(barHeight)
                        .clip(barShape)
                        .then(
                            if (dayActivity.count > 0) {
                                Modifier.background(
                                    brush = Brush.verticalGradient(
                                        colors = listOf(FitFlowColors.CyanStart, FitFlowColors.BlueEnd)
                                    ),
                                    shape = barShape
                                )
                            } else {
                                Modifier.background(FitFlowColors.BarTrackInactive, barShape)
                            }
                        )
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = dayActivity.label,
                    fontSize = 11.5.sp,
                    color = if (dayActivity.count > 0) FitFlowColors.TextPrimary else FitFlowColors.TextSecondary
                )
            }
        }
    }
}
