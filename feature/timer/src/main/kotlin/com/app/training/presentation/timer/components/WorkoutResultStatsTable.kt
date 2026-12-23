package com.app.training.presentation.timer.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.domain.model.WorkoutResult
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun WorkoutResultStatsTable(
    result: WorkoutResult
) {
    val statsShape = RoundedCornerShape(24.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(statsShape)
            .background(FitFlowColors.CardBackgroundSolid, statsShape)
            .border(1.dp, FitFlowColors.CardAccentBorder, statsShape)
            .padding(horizontal = 14.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Статистика",
            color = FitFlowColors.TextPrimary,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(4.dp))
        ResultRow("Время тренировки", formatTime(result.durationSeconds))
        ResultRow("Выполнено подходов", "${result.completedSets}/${result.totalSets}")
        ResultRow("Отжимания", "${result.totalPushUps}")
        ResultRow("Скручивания", "${result.totalCrunches}")
        ResultRow(
            "Планка",
            "${result.totalPlankSeconds} сек",
            showDivider = result.bonusSeconds > 0
        )
        if (result.bonusSeconds > 0) {
            ResultRow(
                "Бонус за пропуск",
                "+${result.bonusSeconds / 60} мин (+${result.bonusSeconds / 20} XP)",
                showDivider = false
            )
        }
    }
}

@Composable
private fun ResultRow(
    label: String,
    value: String,
    showDivider: Boolean = true
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                color = FitFlowColors.TextSecondary,
                fontSize = 13.sp
            )
            Text(
                text = value,
                color = FitFlowColors.TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
        }
        if (showDivider) {
            Spacer(modifier = Modifier.height(6.dp))
            HorizontalDivider(color = FitFlowColors.CyanDivider, thickness = 0.5.dp)
        }
    }
}
