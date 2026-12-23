package com.app.training.presentation.settings.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.domain.model.CustomExercise
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun ExerciseRow(
    exercise: CustomExercise,
    onToggle: (Boolean) -> Unit,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onDelete: () -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(
                color = if (exercise.isEnabled) FitFlowColors.CardBackground else FitFlowColors.CardBackgroundDisabled,
                shape = shape
            )
            .border(
                width = 1.dp,
                color = if (exercise.isEnabled) FitFlowColors.CardBorder else FitFlowColors.CardBorder.copy(alpha = 0.45f),
                shape = shape
            )
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Switch(
                    checked = exercise.isEnabled,
                    onCheckedChange = onToggle,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = FitFlowColors.BrandAccent,
                        uncheckedThumbColor = FitFlowColors.TextSecondary,
                        uncheckedTrackColor = FitFlowColors.SwitchUncheckedTrack,
                        uncheckedBorderColor = FitFlowColors.CardBorder
                    )
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = if (exercise.isEnabled) "Активно" else "Отключено",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (exercise.isEnabled) FitFlowColors.RestGreen else FitFlowColors.TextPlaceholder
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = exercise.name,
                fontSize = 15.5.sp,
                fontWeight = FontWeight.Bold,
                color = if (exercise.isEnabled) FitFlowColors.TextPrimary else FitFlowColors.TextPlaceholder
            )

            Text(
                text = exercise.targetText,
                fontSize = 12.sp,
                color = FitFlowColors.TextSecondary
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            SmallCircleStepperButton(icon = Icons.Default.Remove, contentDescription = "Уменьшить", onClick = onDecrement)
            Text(
                text = "${exercise.targetValue}",
                color = FitFlowColors.TextPrimary,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.width(34.dp),
                textAlign = TextAlign.Center
            )
            SmallCircleStepperButton(icon = Icons.Default.Add, contentDescription = "Увеличить", onClick = onIncrement)

            if (!exercise.isDefault) {
                IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Удалить",
                        tint = FitFlowColors.ExerciseRed,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
