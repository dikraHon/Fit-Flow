package com.app.training.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val FitFlowDarkColorScheme = darkColorScheme(
    primary = FitFlowColors.BrandAccent,
    onPrimary = FitFlowColors.OnPrimaryDark,
    secondary = FitFlowColors.BlueEnd,
    onSecondary = Color.White,
    tertiary = FitFlowColors.CyanStart,
    background = FitFlowColors.BackgroundDark,
    onBackground = FitFlowColors.TextPrimary,
    surface = FitFlowColors.SurfaceDark,
    onSurface = FitFlowColors.TextPrimary,
    surfaceVariant = FitFlowColors.SurfaceVariantDark,
    onSurfaceVariant = FitFlowColors.TextSecondary,
    outline = FitFlowColors.InputBorder,
    error = FitFlowColors.ExerciseRed,
    onError = Color.White
)

@Composable
fun TRAININGTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = FitFlowDarkColorScheme,
        typography = Typography,
        content = content
    )
}
