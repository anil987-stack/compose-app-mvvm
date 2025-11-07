package com.entrolabs.aphealthjetpackcompose.backup

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.anm.ListData
import com.entrolabs.aphealthjetpackcompose.backgrounds.solarFlareShaderBackground
import com.entrolabs.aphealthjetpackcompose.login.ui.ApHealthPreviewWrapper
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral6
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral8
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite2
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthHeader
import com.entrolabs.aphealthjetpackcompose.uiComponents.BubbleCard1
//import com.entrolabs.aphealthjetpackcompose.uiComponents.BubbleCard2
import com.entrolabs.aphealthjetpackcompose.uiComponents.HighlightItem
import com.entrolabs.aphealthjetpackcompose.uiComponents.HighlightItem2
import com.entrolabs.aphealthjetpackcompose.uiComponents.HighlightItem3

/**
 * Created by Chakri on 21,May,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */
@Composable
fun MainBackup(
        onDrawerClicked: () -> Unit = {}
) {
    Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                        brush = Brush.verticalGradient(
                                colors = gradientLite2
                        )
                )
                .verticalScroll(rememberScrollState())
    ) {
        Column(
                modifier = Modifier.solarFlareShaderBackground(
                        Shadow2,
                        Neutral0
                )/*movingStripesBackground(
                        stripeColor = Rose2,
                        backgroundColor = Neutral0,
                )*/
        ) {
            ApHealthHeader(
                    modifier = Modifier.fillMaxWidth(),
                    onDrawerClicked = onDrawerClicked
            )
        }

        Row(modifier = Modifier.padding(top = 10.dp)) {
            HighlightItem(
                    collectionId = 1,
                    onClick = { _, _ -> },
                    index = 0,
                    gradient = APHealthJetpackComposeTheme.colors.gradient6_1,
                    scrollProvider = { 0f },
                    Modifier
                        .weight(1f)
                        .padding(
                                start = 20.dp,
                                end = 10.dp
                        )
            )

            HighlightItem(
                    collectionId = 1,
                    onClick = { _, _ -> },
                    index = 0,
                    gradient = APHealthJetpackComposeTheme.colors.gradient3_1,
                    scrollProvider = { 0f },
                    Modifier
                        .weight(1f)
                        .padding(
                                start = 10.dp,
                                end = 20.dp
                        )
            )
        }

        Row(modifier = Modifier.padding(top = 10.dp)) {
            /*BubbleCard1(
                    modifier = Modifier
                        .padding(
                                start = 20.dp,
                                end = 10.dp
                        )
                        .weight(1f)
            )
            BubbleCard2(
                    modifier = Modifier
                        .padding(
                                start = 10.dp,
                                end = 20.dp
                        )
                        .weight(1f)
            )*/
        }

        Row(modifier = Modifier.padding(top = 10.dp)) {
            HighlightItem(
                    collectionId = 1,
                    onClick = { _, _ -> },
                    index = 0,
                    gradient = APHealthJetpackComposeTheme.colors.gradient3_1,
                    scrollProvider = { 0f },
                    Modifier
                        .weight(1f)
                        .padding(
                                start = 20.dp,
                                end = 10.dp
                        )
            )

            HighlightItem(
                    collectionId = 1,
                    onClick = { _, _ -> },
                    index = 0,
                    gradient = APHealthJetpackComposeTheme.colors.gradient6_2,
                    scrollProvider = { 0f },
                    Modifier
                        .weight(1f)
                        .padding(
                                start = 10.dp,
                                end = 20.dp
                        )
            )
        }
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun EAsha(modifier: Modifier,
                sharedScope: SharedTransitionScope,
                animatedScope: AnimatedContentScope,
                onItemClick: @Composable (ListData) -> Unit,
        onDrawerClicked: () -> Unit = {}
) {
    Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                        brush = Brush.verticalGradient(
                                colors = gradientLite2
                        )
                )
                .verticalScroll(rememberScrollState())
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


        HighlightItem3(
                name = "Asha Survey Records",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_1,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )

        HighlightItem2(
                name = "VHSNC",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_1,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )

        HighlightItem3(
                name = "VHSND",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_2,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )

        HighlightItem2(
                name = "Eligible Couple",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_2,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )

        HighlightItem3(
                name = "Children(6 to 59 Months)",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_1,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )
        HighlightItem2(
                name = "HBNC",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_2,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )
        HighlightItem3(
                name = "HBYC",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_1,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )
        HighlightItem2(
                name = "Delivery Safety Measures",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_2,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )
    }
}


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun MO(modifier: Modifier,
                sharedScope: SharedTransitionScope,
                animatedScope: AnimatedContentScope,
                onItemClick: @Composable (ListData) -> Unit,
        onDrawerClicked: () -> Unit = {}
) {
    Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                        brush = Brush.verticalGradient(
                                colors = gradientLite2
                        )
                )
                .verticalScroll(rememberScrollState())
    ) {

        Column(
                modifier = Modifier.solarFlareShaderBackground(
                        Shadow2,
                        Neutral0
                )/*movingStripesBackground(
                        stripeColor = Rose2,
                        backgroundColor = Neutral0,
                )*/
        ) {
            ApHealthHeader(
                    modifier = Modifier.fillMaxWidth(),
                    onDrawerClicked = onDrawerClicked
            )
        }


        HighlightItem3(
                name = "Family Doctor Program",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_1,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )

        HighlightItem2(
                name = "NLEP AP",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_1,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )

        HighlightItem3(
                name = "Anaemia Monitoring Tool Anaemic Data",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_2,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )

        HighlightItem2(
                name = "HBNC Refferals from Asha",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_2,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )

        HighlightItem3(
                name = "SASA",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_1,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun CHO(modifier: Modifier,
                sharedScope: SharedTransitionScope,
                animatedScope: AnimatedContentScope,
                onItemClick: @Composable (ListData) -> Unit,
        onDrawerClicked: () -> Unit = {}
) {
    Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                        brush = Brush.verticalGradient(
                                colors = gradientLite2
                        )
                )
                .verticalScroll(rememberScrollState())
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


        HighlightItem3(
                name = "FDP VHC Profile",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_1,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )

        HighlightItem2(
                name = "Abha Generation",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_1,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )

        Row(
                modifier = Modifier.padding(
                        top = 10.dp,
                        bottom = 10.dp
                )
        ) {
            BubbleCard1(sharedScope, animatedScope,
                        name = "NCDCD",
                        imageRes = R.drawable.outline_groups_3_24,
                        collectionId = 1,
                        onClick = { _, _ ->

                        },
                        index = 0,
                        borderColor = gradient6_1.first(),
                        scrollProvider = { 0f },
                        Modifier
                            .weight(1f)
                            .padding(
                                    start = 10.dp,
                                    end = 10.dp,
                            ))
            BubbleCard1(sharedScope, animatedScope,
                        name = "Water Quality Testing",
                        imageRes = R.drawable.outline_lab_research_24,
                        collectionId = 2,
                        onClick = { _, _ ->

                        },
                        index = 0,
                        borderColor = gradient6_2.first(),
                        scrollProvider = { 0f },
                        Modifier
                            .weight(1f)
                            .padding(
                                    start = 10.dp,
                                    end = 10.dp,
                            ))
        }

        HighlightItem3(
                name = "Notices",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_2,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )

        HighlightItem2(
                name = "Health Clinic Status Verification",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_2,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )

        HighlightItem3(
                name = "High Risk Pregnant Women Counselling",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_1,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )

        HighlightItem2(
                name = "Promotion of Normal Deliveries and reduction of c-Section Deliveries",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_1,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )

        HighlightItem3(
                name = "RBSK",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_2,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )

        HighlightItem2(
                name = "TB Follow-up Cases",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_2,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )

        HighlightItem3(
                name = "Care Companion Program",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_2,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun FDP(modifier: Modifier,
                sharedScope: SharedTransitionScope,
                animatedScope: AnimatedContentScope,
                onItemClick: @Composable (ListData) -> Unit,
        onDrawerClicked: () -> Unit = {}
) {
    Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                        brush = Brush.verticalGradient(
                                colors = gradientLite2
                        )
                )
                .verticalScroll(rememberScrollState())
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


        HighlightItem3(
                name = "FDP VHC Profile",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_1,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )

        HighlightItem2(
                name = "NCD-CD",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_1,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )

        Row(
                modifier = Modifier.padding(
                        top = 10.dp,
                        bottom = 10.dp
                )
        ) {
            BubbleCard1(sharedScope, animatedScope,
                        name = "General OP",
                        imageRes = R.drawable.outline_groups_3_24,
                        collectionId = 1,
                        onClick = { _, _ ->

                        },
                        index = 0,
                        borderColor = gradient6_1.first(),
                        scrollProvider = { 0f },
                        Modifier
                            .weight(1f)
                            .padding(
                                    start = 10.dp,
                                    end = 10.dp,
                            ))
            BubbleCard1(sharedScope, animatedScope,
                        name = "ANC",
                        imageRes = R.drawable.outline_lab_research_24,
                        collectionId = 2,
                        onClick = { _, _ ->

                        },
                        index = 0,
                        borderColor = gradient6_2.first(),
                        scrollProvider = { 0f },
                        Modifier
                            .weight(1f)
                            .padding(
                                    start = 10.dp,
                                    end = 10.dp,
                            ))
        }

        HighlightItem3(
                name = "PNC",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_2,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )

        HighlightItem2(
                name = "Anaemia Cases(Pregnant Women)",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_2,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )

        HighlightItem3(
                name = "Adolescent Girls Anaemia Followup",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_1,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )

        HighlightItem2(
                name = "RBSK Child Screening( as per FY 2024-25)",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_1,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )

        HighlightItem3(
                name = "Bed ridden patient visit",
                collectionId = 1,
                onClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient6_2,
                scrollProvider = { 0f },
                Modifier.padding(
                        start = 50.dp,
                        end = 10.dp
                )
        )

        HighlightItem2(
                name = "TB Cases Follow-up",
                collectionId = 1,
                onkClick = { _, _ -> },
                index = 0,
                gradient = APHealthJetpackComposeTheme.colors.gradient3_2,
                scrollProvider = { 0f },
                Modifier
                    .padding(
                            start = 10.dp,
                            end = 50.dp
                    )
                    .align(Alignment.End)
        )
    }
}


@Composable
fun PasswordTextField(){
    var password by rememberSaveable { mutableStateOf("") }
    OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                        start = 20.dp,
                        end = 20.dp
                ),
            value = password,
            label = { Text("Password") },
            onValueChange = {
                password = it
            },
            singleLine = true,
            maxLines = 1,
            shape = RoundedCornerShape(20.dp),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
            ),
            colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Lavender11,
                    focusedBorderColor = Lavender11,
                    unfocusedTextColor = Neutral8,
                    focusedTextColor = Neutral8,
                    cursorColor = Lavender9,
                    unfocusedLabelColor = Neutral6,
                    focusedLabelColor = Lavender11
            )
    )
}


@Preview
@Composable
fun BackUp1Preview(){
    ApHealthPreviewWrapper {
        MainBackup()
    }
}

@Preview
@Composable
fun BackUp2Preview(){
    ApHealthPreviewWrapper {
//        MainBackup2()
    }
}

@Preview
@Composable
fun BackUp3Preview(){
    ApHealthPreviewWrapper {
//        MainBackup3()
    }
}