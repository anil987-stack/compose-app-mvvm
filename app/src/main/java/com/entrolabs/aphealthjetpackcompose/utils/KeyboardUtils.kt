package com.entrolabs.aphealthjetpackcompose.utils

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.ime
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalDensity

/**
 * Created by Chakri on 21,May,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */



@Composable
fun isKeyboardOpen(): Boolean {
    val imeInsets = WindowInsets.ime
    val density = LocalDensity.current
    val isOpen by remember {
        derivedStateOf {
            imeInsets.getBottom(density) > 0
        }
    }
    return isOpen
}