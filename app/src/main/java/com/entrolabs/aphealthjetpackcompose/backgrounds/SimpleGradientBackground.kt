package com.entrolabs.aphealthjetpackcompose.backgrounds

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Brush
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose6
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose9

fun Modifier.simpleGradient(): Modifier = drawWithCache {
    val gradientBrush = Brush.verticalGradient(
            listOf(
                    Rose9,
                    Rose6,
                    Neutral0
            )
    )
    onDrawBehind {
        drawRect(
                gradientBrush,
                alpha = 1f
        )
    }
}
