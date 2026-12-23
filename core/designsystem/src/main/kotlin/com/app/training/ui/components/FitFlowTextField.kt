package com.app.training.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.ui.theme.FitFlowColors

@Composable
fun FitFlowTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    val shape = RoundedCornerShape(16.dp)

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        singleLine = singleLine,
        shape = shape,
        textStyle = TextStyle(
            color = FitFlowColors.TextPrimary,
            fontSize = 16.sp
        ),
        placeholder = {
            Text(
                text = placeholder,
                color = FitFlowColors.TextPlaceholder,
                fontSize = 16.sp,
                fontStyle = FontStyle.Italic
            )
        },
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = FitFlowColors.InputBackground,
            unfocusedContainerColor = FitFlowColors.InputBackground,
            disabledContainerColor = FitFlowColors.InputBackground,
            focusedBorderColor = FitFlowColors.InputBorderFocused,
            unfocusedBorderColor = FitFlowColors.InputBorder,
            cursorColor = FitFlowColors.CyanStart,
            focusedTextColor = FitFlowColors.TextPrimary,
            unfocusedTextColor = FitFlowColors.TextPrimary,
            focusedPlaceholderColor = FitFlowColors.TextPlaceholder,
            unfocusedPlaceholderColor = FitFlowColors.TextPlaceholder,
            focusedLeadingIconColor = FitFlowColors.BrandAccent,
            unfocusedLeadingIconColor = Color.Gray
        )
    )
}
