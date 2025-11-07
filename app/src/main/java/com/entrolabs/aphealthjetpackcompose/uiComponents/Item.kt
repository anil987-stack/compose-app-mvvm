package com.entrolabs.aphealthjetpackcompose.uiComponents

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.animateDp
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalSharedTransitionScope
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender10
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun Item( //    collectionId: Long,
        modifier: Modifier = Modifier,
        onClick: (Long, String) -> Unit
) {
    ApHealthSurface(
            shape = MaterialTheme.shapes.medium,
            modifier = modifier.padding(
                    start = 4.dp,
                    end = 4.dp,
                    bottom = 8.dp
            )

    ) {
        val sharedTransitionScope = LocalSharedTransitionScope.current ?: throw IllegalStateException("No sharedTransitionScope found")
        val animatedVisibilityScope = LocalNavAnimatedVisibilityScope.current ?: throw IllegalStateException("No animatedVisibilityScope found")

        with(sharedTransitionScope) {
            Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clickable(onClick = {
                        })
                        .padding(8.dp)
            ) {
                ApHealthImage(
                        imageRes = R.drawable.ap_health_icon_new,
                        elevation = 1.dp,
                        contentDescription = null,
                        modifier = Modifier.size(120.dp)/*.sharedBounds(
                            rememberSharedContentState(
                                key = sharedElementKey(
                                    id = ,
                                    origin = collectionId.toString(),
                                    type = sharedElementType.Image
                                )
                            ),
                            animatedVisibilityScope = animatedVisibilityScope,
                            boundsTransform = detailBoundsTransform
                        )*/
                )
                Text(
                        text = "Name",
                        style = MaterialTheme.typography.titleMedium,
                        color = APHealthJetpackComposeTheme.colors.textSecondary,
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .wrapContentWidth()/*.sharedBounds(
                            rememberSharedContentState(
                                key = sharedElementKey(
                                    id = ,
                                    origin = collectionId.toString(),
                                    type = SharedElementType.Title
                                )
                            ),
                            animatedVisibilityScope = animatedVisibilityScope,
                            enter = fadeIn(nonSpatialExpressiveSpring()),
                            exit = fadeOut(nonSpatialExpressiveSpring()),
                            resizeMode = SharedTransitionScope.ResizeMode.ScaleToBounds(),
                            boundsTransform = detailBoundsTransform
                        )*/
                )
            }
        }
    }
}


@Composable
fun ApHealthImage(
        @DrawableRes imageRes: Int,
        contentDescription: String?,
        modifier: Modifier = Modifier,
        elevation: Dp = 0.dp,
        colorFilter: ColorFilter? = null
) {
    ApHealthSurface(
            elevation = elevation,
            shape = CircleShape,
            modifier = modifier
    ) {

        AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(imageRes)
                    .crossfade(true)
                    .build(),
                placeholder = debugPlaceholder(debugPreview = R.drawable.ap_health_icon_new),
                contentDescription = contentDescription,
                modifier = Modifier.fillMaxSize().padding(10.dp),
                contentScale = ContentScale.Inside,
                colorFilter = colorFilter
        )
    }
}

@Composable
fun debugPlaceholder(@DrawableRes debugPreview: Int) = if (LocalInspectionMode.current) {
    painterResource(id = debugPreview)
} else {
    null
}

internal val HighlightCardWidth = 170.dp
private val HighlightCardPadding = 16.dp
internal val Density.cardWidthWithPaddingPx
    get() = (HighlightCardWidth + HighlightCardPadding).toPx()


private val HighlightCardWidth2 = 300.dp
private val HighlightCardPadding2 = 16.dp
private val Density.cardWidthWithPaddingPx2
    get() = (HighlightCardWidth2 + HighlightCardPadding2).toPx()


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun HighlightItem(
        collectionId: Long,
        onClick: (Long, String) -> Unit,
        index: Int,
        gradient: List<Color>,
        scrollProvider: () -> Float,
        modifier: Modifier = Modifier
) {
    val sharedTransitionScope = LocalSharedTransitionScope.current ?: throw IllegalStateException("No Scope found")
    val animatedVisibilityScope = LocalNavAnimatedVisibilityScope.current ?: throw IllegalStateException("No Scope found")
    with(sharedTransitionScope) {
        val roundedCornerAnimation by animatedVisibilityScope.transition.animateDp(label = "rounded corner") { enterExit: EnterExitState ->
            when (enterExit) {
                EnterExitState.PreEnter -> 0.dp
                EnterExitState.Visible -> 20.dp
                EnterExitState.PostExit -> 20.dp
            }
        }
        ApHealthCard(
                elevation = 0.dp,
                shape = RoundedCornerShape(roundedCornerAnimation),
                modifier = modifier
                    .padding(bottom = 16.dp)/*.sharedBounds(
                            sharedContentState = rememberSharedContentState(
                                    key = SharedElementKey(
                                            id = ,
                                            origin = collectionId.toString(),
                                            type = SharedElementType.Bounds
                                    )
                            ),
                            animatedVisibilityScope = animatedVisibilityScope,
                            boundsTransform = detailBoundsTransform,
                            clipInOverlayDuringTransition = OverlayClip(
                                    RoundedCornerShape(
                                            roundedCornerAnimation
                                    )
                            ),
                            enter = fadeIn(),
                            exit = fadeOut()
                    )*/
                    .size(
                            width = HighlightCardWidth,
                            height = 250.dp
                    )
                    .border(
                            1.dp,
                            APHealthJetpackComposeTheme.colors.uiBorder.copy(alpha = 0.12f),
                            RoundedCornerShape(roundedCornerAnimation)
                    )

        ) {
            Column(
                    modifier = Modifier
                        .clickable(onClick = {
                            onClick(
                                    1,
                                    collectionId.toString()
                            )
                        })
                        .fillMaxSize()

            ) {
                Box(
                        modifier = Modifier
                            .height(160.dp)
                            .fillMaxWidth()
                ) {
                    Box(
                            modifier = Modifier/*.sharedBounds(
                                        rememberSharedContentState(
                                                key = SharedElementKey(
                                                        id = ,
                                                        origin = collectionId.toString(),
                                                        type = SharedElementType.Background
                                                )
                                        ),
                                        animatedVisibilityScope = animatedVisibilityScope,
                                        boundsTransform = detailBoundsTransform,
                                        enter = fadeIn(nonSpatialExpressiveSpring()),
                                        exit = fadeOut(nonSpatialExpressiveSpring()),
                                        resizeMode = SharedTransitionScope.ResizeMode.ScaleToBounds()
                                )*/.height(100.dp)
                                .fillMaxWidth()
                                .offsetGradientBackground(
                                        colors = gradient,
                                        width = { // The Cards show a gradient which spans 6 cards and
                                            // scrolls with parallax.
                                            6 * cardWidthWithPaddingPx
                                        },
                                        offset = {
                                            val left = index * cardWidthWithPaddingPx
                                            val gradientOffset = left - (scrollProvider() / 3f)
                                            gradientOffset
                                        })
                    )

                    ApHealthImage(
                            imageRes = R.drawable.ap_health_icon_new,
                            contentDescription = null,
                            modifier = Modifier/*.sharedBounds(
                                        rememberSharedContentState(
                                                key = SharedElementKey(
                                                        id = ,
                                                        origin = collectionId.toString(),
                                                        type = SharedElementType.Image
                                                )
                                        ),
                                        animatedVisibilityScope = animatedVisibilityScope,
                                        exit = fadeOut(nonSpatialExpressiveSpring()),
                                        enter = fadeIn(nonSpatialExpressiveSpring()),
                                        boundsTransform = detailBoundsTransform
                                )*/.align(Alignment.BottomCenter)
                                .size(120.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                        text = "Name",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.titleLarge,
                        color = APHealthJetpackComposeTheme.colors.textSecondary,
                        modifier = Modifier
                            .padding(horizontal = 16.dp)/*.sharedBounds(
                                    rememberSharedContentState(
                                            key = SharedElementKey(
                                                    id = ,
                                                    origin = collectionId.toString(),
                                                    type = SharedElementType.Title
                                            )
                                    ),
                                    animatedVisibilityScope = animatedVisibilityScope,
                                    enter = fadeIn(nonSpatialExpressiveSpring()),
                                    exit = fadeOut(nonSpatialExpressiveSpring()),
                                    boundsTransform = detailBoundsTransform,
                                    resizeMode = SharedTransitionScope.ResizeMode.ScaleToBounds()
                            )*/
                            .wrapContentWidth()
                )
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun HighlightItem2(
        name: String,
        collectionId: Long,
        onkClick: (Long, String) -> Unit,
        index: Int,
        gradient: List<Color>,
        scrollProvider: () -> Float,
        modifier: Modifier = Modifier
) {
    val sharedTransitionScope = LocalSharedTransitionScope.current ?: throw IllegalStateException("No Scope found")
    val animatedVisibilityScope = LocalNavAnimatedVisibilityScope.current ?: throw IllegalStateException("No Scope found")
    with(sharedTransitionScope) {
        val roundedCornerAnimation by animatedVisibilityScope.transition.animateDp(label = "rounded corner") { enterExit: EnterExitState ->
            when (enterExit) {
                EnterExitState.PreEnter -> 0.dp
                EnterExitState.Visible -> 20.dp
                EnterExitState.PostExit -> 20.dp
            }
        }
        ApHealthCard(
                elevation = 0.dp,
                shape = RoundedCornerShape(roundedCornerAnimation),
                modifier = modifier
                    .padding(bottom = 16.dp)/*.sharedBounds(
                            sharedContentState = rememberSharedContentState(
                                    key = SharedElementKey(
                                            id = ,
                                            origin = collectionId.toString(),
                                            type = SharedElementType.Bounds
                                    )
                            ),
                            animatedVisibilityScope = animatedVisibilityScope,
                            boundsTransform = detailBoundsTransform,
                            clipInOverlayDuringTransition = OverlayClip(
                                    RoundedCornerShape(
                                            roundedCornerAnimation
                                    )
                            ),
                            enter = fadeIn(),
                            exit = fadeOut()
                    )*/
                    .size(
                            width = HighlightCardWidth2,
                            height = 60.dp
                    )
                    .border(
                            1.dp,
                            APHealthJetpackComposeTheme.colors.uiBorder.copy(alpha = 0.12f),
                            RoundedCornerShape(roundedCornerAnimation)
                    )

        ) {
            Row(
                    modifier = Modifier
                        .clickable(onClick = {
                            onkClick(
                                    1,
                                    collectionId.toString()
                            )
                        })
                        .fillMaxSize()

            ) {
                Box(
                        modifier = Modifier
                            .height(60.dp)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.CenterStart
                ) {
                    Box(
                            modifier = Modifier/*.sharedBounds(
                                        rememberSharedContentState(
                                                key = SharedElementKey(
                                                        id = ,
                                                        origin = collectionId.toString(),
                                                        type = SharedElementType.Background
                                                )
                                        ),
                                        animatedVisibilityScope = animatedVisibilityScope,
                                        boundsTransform = detailBoundsTransform,
                                        enter = fadeIn(nonSpatialExpressiveSpring()),
                                        exit = fadeOut(nonSpatialExpressiveSpring()),
                                        resizeMode = SharedTransitionScope.ResizeMode.ScaleToBounds()
                                )*/.height(100.dp)
                                .fillMaxWidth()
                                .offsetGradientBackground(
                                        colors = gradient,
                                        width = { // The Cards show a gradient which spans 6 cards and
                                            // scrolls with parallax.
                                            6 * cardWidthWithPaddingPx2
                                        },
                                        offset = {
                                            val left = index * cardWidthWithPaddingPx2
                                            val gradientOffset = left - (scrollProvider() / 3f)
                                            gradientOffset
                                        })
                    )
                    Row(modifier = Modifier.fillMaxSize()) {
                        ApHealthImage(
                                imageRes = R.drawable.ap_health_icon_new,
                                contentDescription = null,
                                modifier = Modifier/*.sharedBounds(
                                        rememberSharedContentState(
                                                key = SharedElementKey(
                                                        id = ,
                                                        origin = collectionId.toString(),
                                                        type = SharedElementType.Image
                                                )
                                        ),
                                        animatedVisibilityScope = animatedVisibilityScope,
                                        exit = fadeOut(nonSpatialExpressiveSpring()),
                                        enter = fadeIn(nonSpatialExpressiveSpring()),
                                        boundsTransform = detailBoundsTransform
                                )*/.size(50.dp)
                                    .padding(start = 5.dp)
                                    .align(Alignment.CenterVertically)
                        )
                        Spacer(modifier = Modifier.width(50.dp))
                        Text(
                                text = name,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.titleLarge,
                                color = Neutral0,
                                modifier = Modifier
                                    .align(Alignment.CenterVertically)
                                    .padding(horizontal = 16.dp)/*.sharedBounds(
                                        rememberSharedContentState(
                                                key = SharedElementKey(
                                                        id = ,
                                                        origin = collectionId.toString(),
                                                        type = SharedElementType.Title
                                                )
                                        ),
                                        animatedVisibilityScope = animatedVisibilityScope,
                                        enter = fadeIn(nonSpatialExpressiveSpring()),
                                        exit = fadeOut(nonSpatialExpressiveSpring()),
                                        boundsTransform = detailBoundsTransform,
                                        resizeMode = SharedTransitionScope.ResizeMode.ScaleToBounds()
                                )*/
                                    .wrapContentWidth()
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun HighlightItem3(
        name: String,
        collectionId: Long,
        onClick: (Long, String) -> Unit,
        index: Int,
        gradient: List<Color>,
        scrollProvider: () -> Float,
        modifier: Modifier = Modifier
) {
    val sharedTransitionScope = LocalSharedTransitionScope.current ?: throw IllegalStateException("No Scope found")
    val animatedVisibilityScope = LocalNavAnimatedVisibilityScope.current ?: throw IllegalStateException("No Scope found")
    with(sharedTransitionScope) {
        val roundedCornerAnimation by animatedVisibilityScope.transition.animateDp(label = "rounded corner") { enterExit: EnterExitState ->
            when (enterExit) {
                EnterExitState.PreEnter -> 0.dp
                EnterExitState.Visible -> 20.dp
                EnterExitState.PostExit -> 20.dp
            }
        }
        ApHealthCard(
                elevation = 0.dp,
                shape = RoundedCornerShape(roundedCornerAnimation),
                modifier = modifier
                    .padding(bottom = 16.dp)/*.sharedBounds(
                            sharedContentState = rememberSharedContentState(
                                    key = SharedElementKey(
                                            id = ,
                                            origin = collectionId.toString(),
                                            type = SharedElementType.Bounds
                                    )
                            ),
                            animatedVisibilityScope = animatedVisibilityScope,
                            boundsTransform = detailBoundsTransform,
                            clipInOverlayDuringTransition = OverlayClip(
                                    RoundedCornerShape(
                                            roundedCornerAnimation
                                    )
                            ),
                            enter = fadeIn(),
                            exit = fadeOut()
                    )*/
                    .size(
                            width = HighlightCardWidth2,
                            height = 60.dp
                    )
                    .border(
                            1.dp,
                            APHealthJetpackComposeTheme.colors.uiBorder.copy(alpha = 0.12f),
                            RoundedCornerShape(roundedCornerAnimation)
                    )

        ) {
            Row(
                    modifier = Modifier
                        .clickable(onClick = {
                            onClick(
                                    1,
                                    collectionId.toString()
                            )
                        })
                        .fillMaxSize()

            ) {
                Box(
                        modifier = Modifier
                            .height(60.dp)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.CenterStart
                ) {
                    Box(
                            modifier = Modifier.height(100.dp)
                                .fillMaxWidth()
                                .offsetGradientBackground(
                                        colors = gradient,
                                        width = { // The Cards show a gradient which spans 6 cards and
                                            // scrolls with parallax.
                                            6 * cardWidthWithPaddingPx2
                                        },
                                        offset = {
                                            val left = index * cardWidthWithPaddingPx2
                                            val gradientOffset = left - (scrollProvider() / 3f)
                                            gradientOffset
                                        })
                    )
                    Row(
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.End
                    ) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                                text = name,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.titleLarge,
                                color = Neutral0,
                                modifier = Modifier
                                    .align(Alignment.CenterVertically)
                                    .padding(horizontal = 16.dp)
                                    .wrapContentWidth()
                        )
                        Spacer(modifier = Modifier.width(50.dp))
                        ApHealthImage(
                                imageRes = R.drawable.ap_health_icon_new,
                                contentDescription = null,
                                modifier = Modifier.size(50.dp)
                                    .padding(end = 5.dp)
                                    .align(Alignment.CenterVertically)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun HighlightItem4(
        sharedScope: SharedTransitionScope,
        animatedScope: AnimatedContentScope,
        name: String,
        imageRes: Int?,
        collectionId: Long,
        onClick: (Long, String) -> Unit,
        index: Int,
        gradient: List<Color>,
        scrollProvider: () -> Float,
        modifier: Modifier = Modifier
) {
    val roundedCornerAnimation by animatedScope.transition.animateDp(label = "rounded corner") { enterExit: EnterExitState ->
        when (enterExit) {
            EnterExitState.PreEnter -> 0.dp
            EnterExitState.Visible -> 20.dp
            EnterExitState.PostExit -> 20.dp
        }
    }
    with(sharedScope) {
        ApHealthCard(
                elevation = 2.dp,
                shape = RoundedCornerShape(roundedCornerAnimation),
                modifier = modifier
                    .size(
                            width = HighlightCardWidth,
                            height = 150.dp
                    )
                    .border(
                            1.dp,
                            APHealthJetpackComposeTheme.colors.uiBorder.copy(alpha = 0.12f),
                            RoundedCornerShape(roundedCornerAnimation)
                    )

        ) {
            Column(
                    modifier = Modifier
                        .clickable(onClick = {
                            onClick(
                                    1,
                                    collectionId.toString()
                            )
                        })
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally

            ) {
                Box(
                        modifier = Modifier
                            .height(80.dp)
                            .fillMaxWidth()
                ) {
                    Box(
                            modifier = Modifier.height(60.dp)
                                .fillMaxWidth()
                                .offsetGradientBackground(
                                        colors = gradient,
                                        width = { // The Cards show a gradient which spans 6 cards and
                                            // scrolls with parallax.
                                            6 * cardWidthWithPaddingPx
                                        },
                                        offset = {
                                            val left = index * cardWidthWithPaddingPx
                                            val gradientOffset = left - (scrollProvider() / 3f)
                                            gradientOffset
                                        })
                    )

                    ApHealthImage(
                            imageRes = imageRes?:R.drawable.ap_health_icon_new,
                            contentDescription = null,
                            modifier = Modifier.align(Alignment.BottomCenter)
                                .size(50.dp)
                        ,
                            colorFilter = ColorFilter.tint(Lavender10)
                    )
                }

//                Spacer(modifier = Modifier.height(8.dp))
                Text(
                        text = name,
                        maxLines = 2,
                        style = MaterialTheme.typography.titleLarge,
                        color = APHealthJetpackComposeTheme.colors.textSecondary,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.fillMaxWidth()
                            .padding(horizontal = 5.dp)
                            .wrapContentWidth()
                )
//                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}