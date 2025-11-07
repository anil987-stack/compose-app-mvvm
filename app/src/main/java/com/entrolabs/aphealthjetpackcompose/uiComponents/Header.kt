package com.entrolabs.aphealthjetpackcompose.uiComponents

import android.content.res.Configuration
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.entrolabs.aphealthjetpackcompose.ApHealthSharedElementKey
import com.entrolabs.aphealthjetpackcompose.ApHealthSharedElementType
import com.entrolabs.aphealthjetpackcompose.login.ui.ApHealthPreviewWrapper
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalSharedTransitionScope
import com.entrolabs.aphealthjetpackcompose.login.ui.apHealthBoundsTransform
import com.entrolabs.aphealthjetpackcompose.login.ui.nonSpatialExpressiveSpring
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme

/**
 * Created by Chakri on 21,May,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */



@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun Header(
        id: Long,
        origin: String
) {
    val sharedTransitionScope = LocalSharedTransitionScope.current ?: throw IllegalArgumentException("No Scope found")
    val animatedVisibilityScope = LocalNavAnimatedVisibilityScope.current ?: throw IllegalArgumentException("No Scope found")

    with(sharedTransitionScope) {
        val brushColors = APHealthJetpackComposeTheme.colors.tornado1

        val infiniteTransition = rememberInfiniteTransition(label = "background")
        val targetOffset = with(LocalDensity.current) {
            1000.dp.toPx()
        }
        val offset by infiniteTransition.animateFloat(
                initialValue = 0f,
                targetValue = targetOffset,
                animationSpec = infiniteRepeatable(
                        tween(
                                50000,
                                easing = LinearEasing
                        ),
                        repeatMode = RepeatMode.Reverse
                ),
                label = "offset"
        )
        Spacer(
                modifier = Modifier
                    .sharedBounds(
                            rememberSharedContentState(
                                    key = ApHealthSharedElementKey(
                                            id = id,
                                            origin = origin,
                                            type = ApHealthSharedElementType.Background
                                    )
                            ),
                            animatedVisibilityScope = `animatedVisibilityScope`,
                            boundsTransform = apHealthBoundsTransform,
                            enter = fadeIn(nonSpatialExpressiveSpring()),
                            exit = fadeOut(nonSpatialExpressiveSpring()),
                            resizeMode = SharedTransitionScope.ResizeMode.ScaleToBounds()
                    )
                    .fillMaxSize() //                    .height(280.dp)
                    //                    .fillMaxWidth()
                    .blur(40.dp)
                    .drawWithCache {
                        val brushSize = 400f
                        val brush = Brush.linearGradient(
                                colors = brushColors,
                                start = Offset(
                                        offset,
                                        offset
                                ),
                                end = Offset(
                                        offset + brushSize,
                                        offset + brushSize
                                ),
                                tileMode = TileMode.Mirror
                        )
                        onDrawBehind {
                            drawRect(brush)
                        }
                    })
    }
}



@Preview("default")
@Preview(
        "dark theme",
        uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Preview(
        "large font",
        fontScale = 2f
)
@Composable
private fun DetailPreview() {
    ApHealthPreviewWrapper {
        Header(
                id = 1L,
                origin = "details"
        )
    }
}
