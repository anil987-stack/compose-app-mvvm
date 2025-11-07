package com.entrolabs.aphealthjetpackcompose.anm.rbsk.ui

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.entrolabs.aphealthjetpackcompose.anm.ListData

import com.entrolabs.aphealthjetpackcompose.anm.rbsk.RbskList
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.TransparentGray

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RbskScreenBottomSheet(
    itemList: List<RbskList>?,
    showBottomSheet: Boolean,
    onDismiss: () -> Unit,
    onItemClick: ((RbskList) -> Unit)
) {
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()
    var showBottomSheet by remember { mutableStateOf(showBottomSheet) }

    var selectedItem by remember { mutableStateOf<RbskList?>(null) }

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
//            ListItems(itemList?:listOf(), onItemClick)
            /*itemList
                ?.let {
                    MainScreenRecyclerView(
                            it
                    ){
                        selectedItem = it
                        if (it.isBottomSheet) {
                            showBottomSheet = true
                        } else {
                            selectedItem?.let {
                                onItemClick.invoke(it)
                            }
                        }
                    }
                }*/
        }
    }
}