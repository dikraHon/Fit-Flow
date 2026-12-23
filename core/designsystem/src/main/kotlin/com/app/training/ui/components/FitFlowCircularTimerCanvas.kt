package com.app.training.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.app.training.ui.theme.FitFlowColors
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
internal fun FitFlowCircularTimerCanvas(
    animatedProgress: Float,
    startColor: Color,
    midColor: Color,
    endColor: Color,
    size: Dp,
    tickCount: Int
) {
    Canvas(modifier = Modifier.size(size)) {
        val strokePx = 10.dp.toPx()
        val inset = strokePx / 2f + 2.dp.toPx()
        val arcSize = Size(this.size.width - inset * 2f, this.size.height - inset * 2f)
        val topLeft = Offset(inset, inset)
        val center = Offset(this.size.width / 2f, this.size.height / 2f)
        val ringRadius = arcSize.width / 2f

        drawArc(
            color = FitFlowColors.TimerTrack,
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokePx, cap = StrokeCap.Round)
        )

        val sweepAngle = 360f * animatedProgress
        if (sweepAngle > 0.5f) {
            drawArc(
                color = startColor.copy(alpha = 0.14f),
                startAngle = -90f,
                sweepAngle = sweepAngle,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokePx + 6.dp.toPx(), cap = StrokeCap.Round)
            )

            val arcBrush = Brush.linearGradient(
                colors = listOf(startColor, midColor, endColor),
                start = Offset(center.x, 0f),
                end = Offset(center.x, this.size.height)
            )
            drawArc(
                brush = arcBrush,
                startAngle = -90f,
                sweepAngle = sweepAngle,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )
        }

        val outerTickRadius = ringRadius - 14.dp.toPx()
        val innerTickRadius = outerTickRadius - 10.dp.toPx()
        val tickStrokePx = 3.dp.toPx()

        for (i in 0 until tickCount) {
            val fraction = i.toFloat() / tickCount.toFloat()
            val angleDeg = -90.0 + (360.0 * fraction)
            val angleRad = angleDeg * (PI / 180.0)
            val cosA = cos(angleRad).toFloat()
            val sinA = sin(angleRad).toFloat()

            val startOffset = Offset(
                x = center.x + innerTickRadius * cosA,
                y = center.y + innerTickRadius * sinA
            )
            val endOffset = Offset(
                x = center.x + outerTickRadius * cosA,
                y = center.y + outerTickRadius * sinA
            )

            val isTickActive = animatedProgress > 0f && fraction <= animatedProgress
            val tickColor = if (isTickActive) {
                lerp(startColor, endColor, (fraction / animatedProgress.coerceAtLeast(0.01f)).coerceIn(0f, 1f))
            } else {
                FitFlowColors.TimerTickInactive
            }

            drawLine(
                color = tickColor,
                start = startOffset,
                end = endOffset,
                strokeWidth = tickStrokePx,
                cap = StrokeCap.Round
            )
        }
    }
}
