package com.app.training.presentation.settings.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.ui.components.FitFlowGradientButton
import com.app.training.ui.components.FitFlowTextField
import com.app.training.ui.theme.FitFlowColors

@Composable
internal fun EditNameDialog(
    currentName: String,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    var name by remember { mutableStateOf(currentName) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = FitFlowColors.DialogBackground,
        shape = RoundedCornerShape(22.dp),
        title = {
            Text(
                text = "Изменить имя",
                color = FitFlowColors.TextPrimary,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            FitFlowTextField(
                value = name,
                onValueChange = { name = it },
                placeholder = "Введите имя"
            )
        },
        confirmButton = {
            FitFlowGradientButton(
                text = "Сохранить",
                onClick = { onSave(name) },
                enabled = name.isNotBlank(),
                modifier = Modifier.height(46.dp)
            )
        },
        dismissButton = {
            OutlinedButton(
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, FitFlowColors.CardBorder)
            ) {
                Text("Отмена", color = FitFlowColors.TextSecondary)
            }
        }
    )
}
