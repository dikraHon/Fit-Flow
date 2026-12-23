package com.app.training.presentation.settings.components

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
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun DeleteExerciseDialog(
    exerciseName: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = FitFlowColors.DialogBackground,
        shape = RoundedCornerShape(22.dp),
        title = {
            Text(
                text = "Удалить упражнение?",
                color = FitFlowColors.TextPrimary,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Text(
                text = "Вы уверены, что хотите удалить «$exerciseName»?",
                color = FitFlowColors.TextSecondary
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(containerColor = FitFlowColors.ExerciseRed)
            ) {
                Text("Удалить", color = Color.White)
            }
        },
        dismissButton = {
            OutlinedButton(
                onClick = onDismiss,
                border = BorderStroke(1.dp, FitFlowColors.CardBorder)
            ) {
                Text("Отмена", color = FitFlowColors.TextSecondary)
            }
        }
    )
}
