package com.entrolabs.aphealthjetpackcompose.uiComponents

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Red

/**
 * Created by Chakri on 09,June,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

@Composable
fun AppAlertDialog(
        onDismissRequest: () -> Unit,
        onConfirmation: () -> Unit,
        dialogTitle: String,
        dialogText: String,
        icon: ImageVector,
        isDialogVisible: Boolean
) {
    var showDialog by remember { mutableStateOf(isDialogVisible) }
    if (showDialog){
        AlertDialog(
                icon = {
                    Icon(icon, contentDescription = "Example Icon")
                },
                title = {
                    Text(text = dialogTitle)
                },
                text = {
                    Text(text = dialogText, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                },
                onDismissRequest = {
                    showDialog = false
                    onDismissRequest()
                },
                confirmButton = {
                    TextButton(
                            onClick = {
                                showDialog = false
                                onConfirmation()
                            }
                    ) {
                        Text("Ok",color= Lavender9)
                    }
                },
                dismissButton = {
                    TextButton(
                            onClick = {
                                showDialog = false
                                onDismissRequest()
                            }
                    ) {
                        Text("Dismiss", color = Lavender9)
                    }
                },
                containerColor = Neutral0,
                iconContentColor = Red,
                titleContentColor = Red,
                textContentColor = Neutral7
        )
    }
}