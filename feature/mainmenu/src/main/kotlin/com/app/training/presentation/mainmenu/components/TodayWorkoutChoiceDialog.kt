package com.app.training.presentation.mainmenu.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun TodayWorkoutChoiceDialog(
    completedSetsToday: Int,
    onDismiss: () -> Unit,
    onContinueWorkout: () -> Unit,
    onStartNewWorkout: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = FitFlowColors.DialogBackground,
        titleContentColor = FitFlowColors.TextPrimary,
        textContentColor = FitFlowColors.TextSecondary,
        title = {
            Text(
                text = "Тренировка за сегодня",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Text(
                text = "Вы сегодня уже тренировались (выполнено подходов: $completedSetsToday). Хотите продолжить или начать новую?",
                fontSize = 14.sp
            )
        },
        confirmButton = {
            Button(
                onClick = onContinueWorkout,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = FitFlowColors.TealActionAlt,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Продолжить",
                    fontWeight = FontWeight.SemiBold
                )
            }
        },
        dismissButton = {
            OutlinedButton(
                onClick = onStartNewWorkout,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, FitFlowColors.InputBorder)
            ) {
                Text(
                    text = "Новая тренировка",
                    color = FitFlowColors.BrandAccent
                )
            }
        },
        shape = RoundedCornerShape(22.dp)
    )
}
