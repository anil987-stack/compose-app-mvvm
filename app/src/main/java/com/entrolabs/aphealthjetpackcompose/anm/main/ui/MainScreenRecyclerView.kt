package com.entrolabs.aphealthjetpackcompose.anm.main.ui

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.entrolabs.aphealthjetpackcompose.anm.ListData
import com.entrolabs.aphealthjetpackcompose.uiComponents.BubbleCard1
import com.entrolabs.aphealthjetpackcompose.uiComponents.HighlightItem4

/**
 * Created by Chakri on 16,June,2025
 * copyright © 2025 Android Developer. All rights reserved.
 *
 */

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun MainScreenRecyclerView(sharedScope: SharedTransitionScope,
                           animatedScope: AnimatedContentScope,
        itemList: List<ListData>,
        onItemClick: @Composable (ListData) -> Unit
) {
    var onClick by remember { mutableStateOf(false) }
    var selectedItem by remember { mutableStateOf<ListData?>(null) }

    if (onClick) {
        selectedItem?.let { onItemClick(it) }
        onClick = false
    }

    Column(Modifier.verticalScroll(rememberScrollState())) {
        itemList.chunked(2)
            .forEach { rowItems ->
                Row(
                        modifier = Modifier
                            .padding(10.dp)
                            .fillMaxWidth()
                            .align(Alignment.CenterHorizontally)
                ) {
                    rowItems.forEach { item ->
                        if (item.isBubbleCard){
                            BubbleCard1(sharedScope,animatedScope,
                                    name = item.itemName,
                                         imageRes = item.imageRes,
                                         collectionId = item.itemId,
                                         onClick = { _, _ ->
                                             selectedItem = item
                                             onClick = true
                                         },
                                         index = 0,
                                         borderColor = item.gradient.first(),
                                         scrollProvider = { 0f },
                                         Modifier
                                             .weight(1f)
                                             .padding(
                                                     start = 10.dp,
                                                     end = 10.dp,
                                             ))
                        }else{
                            HighlightItem4(
                                    sharedScope,animatedScope,
                                    name = item.itemName,
                                    imageRes = item.imageRes,
                                    collectionId = item.itemId,
                                    onClick = { _, _ ->
                                        selectedItem = item
                                        onClick = true
                                    },
                                    index = 0,
                                    gradient = item.gradient,
                                    scrollProvider = { 0f },
                                    Modifier
                                        .weight(1f)
                                        .padding(
                                                start = 10.dp,
                                                end = 10.dp,
                                        )
                            )
                        }

                    }

                    //
                    //
                    // Fill space if items are odd
                    if (rowItems.size < 2) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
    }
}