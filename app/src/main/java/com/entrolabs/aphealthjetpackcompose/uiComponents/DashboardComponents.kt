package com.entrolabs.aphealthjetpackcompose.uiComponents

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Alignment.Companion.CenterStart
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.backgrounds.BubbleBackground
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import com.entrolabs.aphealthjetpackcompose.ui.theme.HeadingStyle
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose7
import com.entrolabs.aphealthjetpackcompose.ui.theme.SmallHeadingStyle

/**
 * Created by Chakri on 21,May,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

@Composable
fun BasicInformationalCard(
        modifier: Modifier = Modifier,
        borderColor: Color,
        content: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(24.dp)
    Card(
            shape = shape,
            colors = CardDefaults.cardColors(
                    containerColor = Neutral0
            ),
            modifier = modifier,
            border = BorderStroke(
                    2.dp,
                    borderColor
            )
    ) {
        Box {
            content()
        }
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun TwoLineInfoCard(
        sharedScope: SharedTransitionScope,
        animatedScope: AnimatedContentScope,
        collectionId: Long,
        onClick: (Long, String) -> Unit,
        borderColor: Color,
        firstLineText: String,
        secondLineText: String,
        icon: Int,
        modifier: Modifier = Modifier
) {
    with(sharedScope) {
        BasicInformationalCard(
                borderColor = borderColor,
                modifier = modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .sharedElement(
                            sharedScope.rememberSharedContentState(key = "element-$collectionId"),
                            animatedVisibilityScope = animatedScope
                    )
        ) {
            BubbleBackground(
                    modifier = Modifier.fillMaxSize(),
                    numberBubbles = 3,
                    bubbleColor = borderColor.copy(0.25f)
            )
            BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable(onClick = {
                            onClick.invoke(
                                    1,
                                    ""
                            )
                        }),
            ) {
                if (maxWidth > 400.dp) {
                    Row(
                            modifier = Modifier
                                .wrapContentSize()
                                .align(CenterStart)
                    ) {
                        Icon(
                                painterResource(id = icon),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(50.dp)
                                    .align(CenterVertically),
                                tint = Neutral7
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(
                                modifier = Modifier
                                    .align(CenterVertically)
                                    .wrapContentSize()
                        ) {
                            Text(
                                    text = firstLineText,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = APHealthJetpackComposeTheme.colors.textSecondary,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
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
                        }
                    }
                } else {
                    Column(
                            modifier = Modifier
                                .wrapContentSize()
                                .align(Center)
                    ) {
                        Icon(
                                painterResource(id = icon),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(50.dp)
                                    .align(CenterHorizontally),
                                tint = Neutral7
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Column(modifier = Modifier.align(CenterHorizontally)) {
                            Text(
                                    text = firstLineText,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = APHealthJetpackComposeTheme.colors.textSecondary,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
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
                        }
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun BubbleCard1(
        sharedScope: SharedTransitionScope,
        animatedScope: AnimatedContentScope,
        name: String,
        imageRes: Int,
        collectionId: Long,
        onClick: (Long, String) -> Unit,
        index: Int,
        borderColor: Color,
        scrollProvider: () -> Float,
        modifier: Modifier = Modifier
) {
    TwoLineInfoCard(
            sharedScope,
            animatedScope,
            collectionId,
            onClick,
            borderColor = borderColor,
            firstLineText = name,
            secondLineText = "",
            icon = imageRes,
            modifier = modifier
                .wrapContentWidth()
                .heightIn(min = 150.dp)
    )
}

/*
@Preview
@Preview(
        widthDp = 500,
        name = "larger screen"
)
@Composable
fun BubbleCard2(modifier: Modifier = Modifier) {
    TwoLineInfoCard(
            borderColor = Rose7,
            firstLineText = "",
            secondLineText = "Name",
            icon = R.drawable.outline_spa_24,
            modifier = modifier.wrapContentWidth()
                .heightIn(min = 156.dp),
            onClick = \
    )
}*/
