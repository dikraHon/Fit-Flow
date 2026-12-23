package com.app.training.presentation.statistics.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Timer
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun StatisticsMetricsRow(
    uniqueDaysCount: Int,
    totalWorkoutsCount: Int,
    totalDurationSeconds: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        MetricCard(
            title = "Пройд. дней",
            value = "$uniqueDaysCount",
            icon = Icons.Default.CalendarToday,
            modifier = Modifier.weight(1f)
        )
        MetricCard(
            title = "Тренировок",
            value = "$totalWorkoutsCount",
            icon = Icons.Default.FitnessCenter,
            modifier = Modifier.weight(1f)
        )
        MetricCard(
            title = "Время",
            value = formatDuration(totalDurationSeconds),
            icon = Icons.Default.Timer,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
internal fun StatisticsExerciseTotalsCard(
    totalPushUps: Int,
    totalCrunches: Int,
    totalPlankSeconds: Int
) {
    val shape = RoundedCornerShape(18.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(FitFlowColors.CardBackground, shape)
            .border(1.dp, FitFlowColors.CardBorder, shape)
            .padding(vertical = 16.dp, horizontal = 12.dp),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        StatSubItem("Отжимания", "$totalPushUps")
        StatSubItem("Скручивания", "$totalCrunches")
        StatSubItem("Планка", "${totalPlankSeconds / 60} мин")
    }
}
