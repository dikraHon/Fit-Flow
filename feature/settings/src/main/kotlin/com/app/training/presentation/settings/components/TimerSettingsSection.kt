package com.app.training.presentation.settings.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.domain.model.WorkoutSettings
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun TimerSettingsSection(
    settings: WorkoutSettings,
    onUpdateWorkInterval: (Int) -> Unit,
    onUpdateRestInterval: (Int) -> Unit,
    onUpdateTotalSets: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        SectionHeader(title = "Таймер и подходы")

        val timerCardShape = RoundedCornerShape(18.dp)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(timerCardShape)
                .background(FitFlowColors.CardBackground, timerCardShape)
                .border(1.dp, FitFlowColors.CardBorder, timerCardShape)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SettingStepperRow(
                title = "Интервал работы",
                valueText = "${settings.workIntervalSec} сек",
                onDecrement = { onUpdateWorkInterval(settings.workIntervalSec - 5) },
                onIncrement = { onUpdateWorkInterval(settings.workIntervalSec + 5) }
            )
            SettingStepperRow(
                title = "Интервал отдыха",
                valueText = "${settings.restIntervalSec} сек",
                onDecrement = { onUpdateRestInterval(settings.restIntervalSec - 5) },
                onIncrement = { onUpdateRestInterval(settings.restIntervalSec + 5) }
            )
            SettingStepperRow(
                title = "Количество подходов",
                valueText = "${settings.totalSets} подх.",
                onDecrement = { onUpdateTotalSets(settings.totalSets - 1) },
                onIncrement = { onUpdateTotalSets(settings.totalSets + 1) }
            )
        }

        Text(
            text = "Быстрый выбор длительности",
            color = FitFlowColors.TextSecondary,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(15 to "30 мин", 20 to "40 мин", 25 to "50 мин", 30 to "60 мин").forEach { (sets, label) ->
                val isSelected = settings.totalSets == sets
                val chipShape = RoundedCornerShape(12.dp)
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp)
                        .clip(chipShape)
                        .then(
                            if (isSelected) {
                                Modifier.background(
                                    brush = Brush.horizontalGradient(
                                        listOf(FitFlowColors.CyanStart, FitFlowColors.BlueEnd)
                                    ),
                                    shape = chipShape
                                )
                            } else {
                                Modifier
                                    .background(FitFlowColors.CardBackground, chipShape)
                                    .border(1.dp, FitFlowColors.CardBorder, chipShape)
                            }
                        )
                        .clickable { onUpdateTotalSets(sets) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        color = if (isSelected) Color.White else FitFlowColors.TextSecondary,
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }

        val totalSeconds = settings.totalSets * (settings.workIntervalSec + settings.restIntervalSec)
        val totalMinutes = totalSeconds / 60
        val summaryShape = RoundedCornerShape(18.dp)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(summaryShape)
                .background(FitFlowColors.CardBackground, summaryShape)
                .border(1.dp, FitFlowColors.CardAccentBorder.copy(alpha = 0.6f), summaryShape)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Общее время тренировки",
                color = FitFlowColors.TextSecondary,
                fontSize = 13.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "$totalMinutes мин ($totalSeconds сек)",
                color = FitFlowColors.BrandAccent,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
