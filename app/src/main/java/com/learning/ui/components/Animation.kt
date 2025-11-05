package com.learning.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

fun Modifier.shimmerEffect(
    baseColor: Color = Color.Gray.copy(alpha = 0.1f),
    highlightColor: Color = Color.White.copy(alpha = 0.2f),
    tilt: Float = 60f
): Modifier = composed {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val translateAnim = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "translate"
    )

    val brush = Brush.linearGradient(
        colors = listOf(baseColor, highlightColor),
        start = Offset.Zero,
        end = Offset(x = translateAnim.value, y = translateAnim.value / tilt)
    )

    drawWithContent {
        drawRect(brush = brush)
    }
}