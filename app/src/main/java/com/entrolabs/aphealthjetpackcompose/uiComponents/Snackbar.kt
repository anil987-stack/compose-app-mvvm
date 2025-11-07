package com.entrolabs.aphealthjetpackcompose.uiComponents

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarData
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme

/**
 * An alternative to [Snackbar] utilizing
 * [com.entrolabs.aphealthjetpackcompose.ui.theme.ApHealthColors]
 */
@Composable
fun ApHealthSnackbar(
    snackbarData: SnackbarData,
    modifier: Modifier = Modifier,
    actionOnNewLine: Boolean = false,
    shape: Shape = MaterialTheme.shapes.small,
    backgroundColor: Color = APHealthJetpackComposeTheme.colors.uiBackground,
    contentColor: Color = APHealthJetpackComposeTheme.colors.textSecondary,
    actionColor: Color = APHealthJetpackComposeTheme.colors.brand
) {
    Snackbar(
        snackbarData = snackbarData,
        modifier = modifier,
        actionOnNewLine = actionOnNewLine,
        shape = shape,
        containerColor = backgroundColor,
        contentColor = contentColor,
        actionColor = actionColor
    )
}
