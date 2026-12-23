package com.app.training.presentation.statistics.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.domain.model.WorkoutResult
import com.app.training.ui.theme.FitFlowColors
import java.text.SimpleDateFormat
import java.util.Date

@Composable
internal fun WorkoutHistoryCard(workout: WorkoutResult) {
    val locale = LocalLocale.current.platformLocale
    val dateFormat = SimpleDateFormat("dd.MM.yyyy, HH:mm", locale)
    val dateStr = dateFormat.format(Date(workout.dateMillis))
    val shape = RoundedCornerShape(18.dp)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(FitFlowColors.CardBackground, shape)
            .border(1.dp, FitFlowColors.CardBorder, shape)
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = dateStr,
                color = FitFlowColors.TextPrimary,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Sets: ${workout.completedSets}/${workout.totalSets} • Time: ${formatDuration(workout.durationSeconds)}",
                color = FitFlowColors.TextSecondary,
                fontSize = 12.sp
            )
            Text(
                text = "Push-ups: ${workout.totalPushUps} | Crunches: ${workout.totalCrunches} | Plank: ${workout.totalPlankSeconds}s",
                color = FitFlowColors.TextPlaceholder,
                fontSize = 11.5.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            if (!workout.hasFailedExercises) {
                Text(
                    text = "All exercises completed (+difficulty)",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = FitFlowColors.RestGreen
                )
            } else {
                Text(
                    text = "Some exercises missed (difficulty kept)",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = FitFlowColors.WarningAmber
                )
            }
        }

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = "+${workout.xpEarned} XP",
            fontSize = 13.5.sp,
            fontWeight = FontWeight.Bold,
            color = FitFlowColors.BrandAccent
        )
    }
}
