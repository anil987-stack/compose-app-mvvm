package com.entrolabs.aphealthjetpackcompose.anm.ncdCd.ui

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.ui.theme.FunctionalRed
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral6
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral8
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite4
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthButton

/**
 * Created by Chakri on 24,June,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

@OptIn(
        ExperimentalMaterial3Api::class,
        ExperimentalSharedTransitionApi::class
)
@Composable
fun SearchWithCitizenId(
        sharedScope: SharedTransitionScope,
        animatedScope: AnimatedContentScope,
        onBackClick: () -> Unit
) {
    with(sharedScope) {
        Scaffold(
                modifier = Modifier.sharedElement(
                        sharedScope.rememberSharedContentState(key = R.string.search_with_citizen_id),
                        animatedVisibilityScope = animatedScope
                ),
                topBar = {
                    CenterAlignedTopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = Neutral0,
                                    titleContentColor = Lavender11,
                            ),
                            title = {
                                Text(stringResource(R.string.search_with_citizen_id))
                            },
                            navigationIcon = {
                                IconButton(
                                        modifier = Modifier.padding(
                                                start = 5.dp,
                                        ),
                                        onClick = {
                                            onBackClick.invoke()
                                        },
                                ) {
                                    Icon(
                                            modifier = Modifier,
                                            painter = painterResource(R.drawable.outline_arrow_left_alt_24),
                                            contentDescription = stringResource(R.string.back_click_icon),
                                            tint = Lavender11
                                    )
                                }

                            })
                },
        ) { innerPadding ->
            SearchScreen(innerPadding)
        }
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SearchScreen(innerPadding: PaddingValues) {
    var search by rememberSaveable { mutableStateOf("") }
    Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(
                        brush = Brush.verticalGradient(
                                colors = gradientLite4
                        )
                )
    ) {
        OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                            start = 20.dp,
                            end = 20.dp
                    ),
                value = search,
                label = { Text(stringResource(R.string.citizen_id_uid)) },
                onValueChange = {
                    search = it
                },
                singleLine = true,
                maxLines = 1,
                shape = RoundedCornerShape(20.dp),
                keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Next
                ),
                colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Lavender11,
                        focusedBorderColor = Lavender11,
                        unfocusedTextColor = Neutral8,
                        focusedTextColor = Neutral8,
                        cursorColor = Lavender9,
                        unfocusedLabelColor = Neutral6,
                        focusedLabelColor = Lavender11,
                        errorBorderColor = FunctionalRed,
                        errorLabelColor = FunctionalRed,
                        errorCursorColor = FunctionalRed,
                )
        )

        ApHealthButton(
                onClick = {},
                modifier = Modifier
                    .padding(all = 15.dp)
                    .align(Alignment.CenterHorizontally)
        ) {
            Text(text = stringResource(R.string.search))
        }
    }
}