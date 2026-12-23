package com.app.training.presentation.timer.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun RestFeedbackSection(
    exerciseName: String,
    isCompleted: Boolean,
    onSelectCompleted: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (exerciseName.isNotBlank()) {
                "Результат: $exerciseName"
            } else {
                "Результат тренировки:"
            },
            color = FitFlowColors.TextSecondary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val doneShape = RoundedCornerShape(14.dp)
            Row(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(doneShape)
                    .background(
                        color = if (isCompleted) FitFlowColors.TealAction else FitFlowColors.RestFeedbackUnselectedBg,
                        shape = doneShape
                    )
                    .border(
                        width = if (isCompleted) 1.2.dp else 1.dp,
                        color = if (isCompleted) FitFlowColors.CyanStart.copy(alpha = 0.7f) else FitFlowColors.CardBorder,
                        shape = doneShape
                    )
                    .clickable { onSelectCompleted(true) },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = if (isCompleted) Color.White else FitFlowColors.TextSecondary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Выполнено",
                    color = if (isCompleted) Color.White else FitFlowColors.TextSecondary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            val failShape = RoundedCornerShape(14.dp)
            Row(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(failShape)
                    .background(
                        color = if (!isCompleted) FitFlowColors.RestSkipSelected else FitFlowColors.RestFeedbackUnselectedBg,
                        shape = failShape
                    )
                    .border(
                        width = if (!isCompleted) 1.2.dp else 1.dp,
                        color = if (!isCompleted) FitFlowColors.ExerciseRed.copy(alpha = 0.8f) else FitFlowColors.CardBorder,
                        shape = failShape
                    )
                    .clickable { onSelectCompleted(false) },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = null,
                    tint = if (!isCompleted) Color.White else FitFlowColors.TextSecondary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Не выполнено",
                    color = if (!isCompleted) Color.White else FitFlowColors.TextSecondary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
