package com.app.training.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.training.ui.theme.FitFlowColors

@Composable
fun FitFlowCircularTimer(
    progress: Float,
    timeText: String,
    subtitle: String,
    isRest: Boolean,
    modifier: Modifier = Modifier,
    size: Dp = 224.dp,
    tickCount: Int = 20
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 220),
        label = "timer_progress"
    )

    val startColor = if (isRest) FitFlowColors.TimerRestStart else FitFlowColors.TimerWorkStart
    val midColor = if (isRest) FitFlowColors.TimerRestEnd else FitFlowColors.TimerWorkMid
    val endColor = if (isRest) FitFlowColors.TimerRestEnd else FitFlowColors.TimerWorkEnd

    val subtitleBrush = Brush.horizontalGradient(
        colors = if (isRest) {
            listOf(FitFlowColors.TimerRestEnd, FitFlowColors.TimerRestStart)
        } else {
            listOf(FitFlowColors.TimerWorkEnd, FitFlowColors.TimerWorkStart)
        }
    )

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        FitFlowCircularTimerCanvas(
            animatedProgress = animatedProgress,
            startColor = startColor,
            midColor = midColor,
            endColor = endColor,
            size = size,
            tickCount = tickCount
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = timeText,
                style = TextStyle(
                    color = FitFlowColors.TimerText,
                    fontSize = 44.sp,
                    fontWeight = FontWeight.ExtraBold,
                    fontFeatureSettings = "tnum"
                ),
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle.uppercase(),
                style = TextStyle(
                    brush = subtitleBrush,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                ),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
