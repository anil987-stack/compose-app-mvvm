package com.entrolabs.aphealthjetpackcompose.anm.main.ui

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.entrolabs.aphealthjetpackcompose.anm.ListData
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.TransparentGray

/**
 * Created by Chakri on 10,June,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */


@OptIn(ExperimentalMaterial3Api::class,
       ExperimentalSharedTransitionApi::class
)
@Composable
fun HomeScreenBottomSheet(
        sharedScope: SharedTransitionScope,
        animatedScope: AnimatedContentScope,
        itemList: List<ListData>?,
        showBottomSheet: Boolean,
        onDismiss: () -> Unit,
        onItemClick: @Composable ((ListData) -> Unit)
) {
    val sheetState = rememberModalBottomSheetState()
    var showBottomSheet by remember { mutableStateOf(showBottomSheet) }


    if (showBottomSheet) {
        ModalBottomSheet(
                onDismissRequest = {
                    onDismiss.invoke()
                    showBottomSheet = false
                },
                sheetState = sheetState,
                containerColor = Neutral0,
                contentColor = Neutral7,
                scrimColor = TransparentGray
        ) {
            HomeItems(sharedScope,animatedScope,itemList?:listOf(), onItemClick)
        }
    }
}