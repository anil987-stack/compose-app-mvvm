package com.entrolabs.aphealthjetpackcompose.anm.main.ui

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import com.entrolabs.aphealthjetpackcompose.anm.ListData
import com.entrolabs.aphealthjetpackcompose.anm.mainItems
import com.entrolabs.aphealthjetpackcompose.backgrounds.solarFlareShaderBackground
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite2
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthHeader

/**
 * Created by Chakri on 03,May,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun Home(
        modifier: Modifier,
        sharedScope: SharedTransitionScope,
        animatedScope: AnimatedContentScope,
        onItemClick: @Composable (ListData) -> Unit,
        onDrawerClicked: () -> Unit = {}
) {
    AnmDashboard(
            modifier = modifier,
            sharedScope,
            animatedScope,
            onItemClick,
            onDrawerClicked
    )
}


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun AnmDashboard(
        modifier: Modifier,
        sharedScope: SharedTransitionScope,
        animatedScope: AnimatedContentScope,
        onItemClick: @Composable (ListData) -> Unit,
        onDrawerClicked: () -> Unit = {}
) {
    Column(
            modifier = modifier
                .fillMaxSize()
                .background(
                        brush = Brush.verticalGradient(
                                colors = gradientLite2
                        )
                )
    ) {
        Column(
                modifier = Modifier.solarFlareShaderBackground(
                        Shadow2,
                        Neutral0
                )
        ) {
            ApHealthHeader(
                    modifier = Modifier.fillMaxWidth(),
                    onDrawerClicked = onDrawerClicked
            )
        }
        HomeItems(sharedScope,animatedScope,mainItems,onItemClick)
    }
}


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun HomeItems(sharedScope: SharedTransitionScope,
              animatedScope: AnimatedContentScope,list: List<ListData>, onItemClick:@Composable (ListData) -> Unit){
    var showBottomSheet by remember { mutableStateOf(false) }
    var selectedItem by remember { mutableStateOf<ListData?>(null) }

    MainScreenRecyclerView(sharedScope,animatedScope,
            list
    ) {
        selectedItem = it
        if (it.isBottomSheet) {
            showBottomSheet = true
        } else {
            selectedItem?.let {item->
                onItemClick.invoke(item)
            }
        }
    }


    if (showBottomSheet) {
        HomeScreenBottomSheet(sharedScope,animatedScope,
                selectedItem?.innerList,
                true,
                onDismiss = {
                    showBottomSheet = false
                }) {
            onItemClick.invoke(it)
        }
    }
}