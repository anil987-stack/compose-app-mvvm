package com.entrolabs.aphealthjetpackcompose.anm.rch.ui

import androidx.compose.animation.EnterExitState
import androidx.compose.animation.core.animateDp
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import com.entrolabs.aphealthjetpackcompose.ui.theme.FunctionalRed
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral6
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral8
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose4
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow0
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite3
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite4
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthButton
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard
import com.entrolabs.aphealthjetpackcompose.uiComponents.InfoRow
import com.entrolabs.aphealthjetpackcompose.uiComponents.InfoRowBlackText
import com.entrolabs.aphealthjetpackcompose.uiComponents.cardWidthWithPaddingPx
import com.entrolabs.aphealthjetpackcompose.uiComponents.offsetGradientBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PWChildrenMissedTrackingScreen(
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Neutral0,
                    titleContentColor = Lavender11,
                ),
                title = {
                    Text(text = "PW Missed Tracking", fontSize = 16.sp)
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
        PWChildrenMissedTrackingScreenContent(modifier = Modifier, innerPadding)
    }
}

@Composable
fun PWChildrenMissedTrackingScreenContent(
    modifier: Modifier,
    innerPadding: PaddingValues
) {
    var search by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(innerPadding)
            .background(Brush.verticalGradient(colors = gradientLite4))
            .verticalScroll(rememberScrollState())
            .padding(10.dp)
    ) {
        val animatedVisibilityScope =
            LocalNavAnimatedVisibilityScope.current ?: throw IllegalStateException("No Scope found")
        val roundedCornerAnimation by animatedVisibilityScope.transition.animateDp(label = "rounded corner") { enterExit: EnterExitState ->
            when (enterExit) {
                EnterExitState.PreEnter -> 0.dp
                EnterExitState.Visible -> 20.dp
                EnterExitState.PostExit -> 20.dp
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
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
                    .padding(all = 12.dp)
                    .align(Alignment.CenterHorizontally)
            ) {
                Text(text = stringResource(R.string.search))
            }
        }


        repeat(44) {

            Spacer(modifier = Modifier.height(10.dp))
            ApHealthCard(
                elevation = 4.dp,
                shape = RoundedCornerShape(roundedCornerAnimation),
                modifier = Modifier
                    .border(
                        1.dp,
                        Rose4,
                        RoundedCornerShape(roundedCornerAnimation)
                    )


            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .padding(7.dp)
                            .padding(vertical = 5.dp)
                    ) {

                        InfoRow("RCH ID", "123456789")
                        InfoRow("Name", "Lavanya")
                        InfoRow("Mother Name", "Murala")
                        InfoRow("Date Of Birth", "2023-05-06")
                    }


                }
            }
        }


    }

}