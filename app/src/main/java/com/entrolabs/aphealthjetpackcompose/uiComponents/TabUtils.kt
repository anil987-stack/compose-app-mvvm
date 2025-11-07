package com.entrolabs.aphealthjetpackcompose.uiComponents

/**
 * Created by Chakri on 08,July,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */


import androidx.compose.animation.animateColor
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabPosition
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Created by Chakri on 12,August,2023
 * Copyright © 2023 Android Developer. All rights reserved.
 */

@Composable
fun FancyTab(
        title: String,
        onClick: () -> Unit,
        selected: Boolean
) {
    Tab(
            selected,
            onClick
    ) {
        Column(
                Modifier
                    .padding(10.dp)
                    .height(50.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                    Modifier
                        .size(10.dp)
                        .align(Alignment.CenterHorizontally)
                        .background(
                                color = if (selected) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.background
                        )
            )
            Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
fun FancyIndicator(
        color: Color,
        modifier: Modifier = Modifier
) { // Draws a rounded rectangular with border around the Tab, with a 5.dp padding from the edges
    // Color is passed in as a parameter [color]
    Box(
            modifier
                .padding(5.dp)
                .fillMaxSize()
                .border(
                        BorderStroke(
                                2.dp,
                                color
                        ),
                        RoundedCornerShape(30.dp)
                )
    )
}

@Composable
fun FancyAnimatedIndicator(
        tabPositions: List<TabPosition>,
        selectedTabIndex: Int,
        color: Color
) {
    val colors = listOf(
            color,
            color,
            color,
    )
    val transition = updateTransition(
            selectedTabIndex,
            label = ""
    )
    val indicatorStart by transition.animateDp(
            transitionSpec = { // Handle directionality here, if we are moving to the right, we
                // want the right side of the indicator to move faster, if we are
                // moving to the left, we want the left side to move faster.
                if (initialState < targetState) {
                    spring(
                            dampingRatio = 1f,
                            stiffness = 50f
                    )
                } else {
                    spring(
                            dampingRatio = 1f,
                            stiffness = 250f
                    )
                }
            },
            label = ""
    ) {
        tabPositions[it].left
    }

    val indicatorEnd by transition.animateDp(
            transitionSpec = { // Handle directionality here, if we are moving to the right, we
                // want the right side of the indicator to move faster, if we are
                // moving to the left, we want the left side to move faster.
                if (initialState < targetState) {
                    spring(
                            dampingRatio = 1f,
                            stiffness = 250f
                    )
                } else {
                    spring(
                            dampingRatio = 1f,
                            stiffness = 50f
                    )
                }
            },
            label = ""
    ) {
        tabPositions[it].right
    }

    val indicatorColor by transition.animateColor(label = "") {
        colors[it % colors.size]
    }

    FancyIndicator( // Pass the current color to the indicator
            indicatorColor,
            modifier = Modifier // Fill up the entire TabRow, and place the indicator at the start
                .fillMaxSize()
                .wrapContentSize(align = Alignment.BottomStart) // Apply an offset from the start to correctly position the indicator around the tab
                .offset(x = indicatorStart) // Make the width of the indicator follow the animated width as we move between tabs
                .width(indicatorEnd - indicatorStart)
    )
}
