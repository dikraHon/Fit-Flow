package com.app.training.presentation.statistics.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.presentation.statistics.DayActivity
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun WeeklyActivitySection(
    weeklyActivity: List<DayActivity>
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Активность за неделю",
            color = FitFlowColors.TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(8.dp))
        val shape = RoundedCornerShape(18.dp)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape)
                .background(FitFlowColors.CardBackground, shape)
                .border(1.dp, FitFlowColors.CardBorder, shape)
                .padding(16.dp)
        ) {
            WeeklyBarChart(weeklyActivity = weeklyActivity)
        }
    }
}
