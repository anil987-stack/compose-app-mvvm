package com.entrolabs.aphealthjetpackcompose.anm.vhcProfile.viewPager

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.FollowTheSigns
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.PersonPin
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral8
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient2_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient2_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_2
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard
import com.entrolabs.aphealthjetpackcompose.uiComponents.HighlightItem4

/**
 * Created by Chakri on 09,July,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun NcdCdVhc(sharedScope: SharedTransitionScope,
             animatedScope: AnimatedContentScope,) {
    var isDemographicExpanded by remember { mutableStateOf(false) }
    var isSurveyExpanded by remember { mutableStateOf(false) }
    var isSuspectsExpanded by remember { mutableStateOf(false) }
    var isConfirmedExpanded by remember { mutableStateOf(false) }
    var isFollowupExpanded by remember { mutableStateOf(false) }
    var isPOUExpanded by remember { mutableStateOf(false) }

    Column(
            modifier = Modifier.fillMaxSize()
    ) {
        ApHealthCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                            start = 10.dp,
                            end = 10.dp,
                            top = 20.dp
                    )
                    .clickable { isDemographicExpanded = !isDemographicExpanded }
                    .animateContentSize(
                            animationSpec = tween(
                                    durationMillis = 500,
                                    easing = FastOutSlowInEasing
                            )
                    )) {
            Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                            modifier = Modifier.weight(1f),
                            imageVector = Icons.Rounded.PersonPin,
                            contentDescription = stringResource(R.string.demographic)
                    )
                    Text(
                            modifier = Modifier.weight(4.5f),
                            text = stringResource(R.string.demographic),
                            color = Neutral8
                    )
                    Icon(
                            modifier = Modifier
                                .align(Alignment.CenterVertically)
                                .weight(0.5f),
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = stringResource(R.string.demographic),
                    )
                }

                if (isDemographicExpanded){
                    HighlightItem4(
                            sharedScope, animatedScope,
                            name = "Households\nNo data found",
                            imageRes = R.drawable.outline_groups_3_24,
                            collectionId = 0,
                            onClick = { _, _ ->

                            },
                            index = 0,
                            gradient = gradient2_2,
                            scrollProvider = { 0f },
                            Modifier.fillMaxWidth().wrapContentHeight()
                                .padding(
                                        start = 10.dp,
                                        end = 10.dp,
                                        top = 5.dp
                                )
                    )

                    Text("Population")

                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Male\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Female\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }

                    Text("18+ Population")

                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Female\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Male\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }

                    Text("Abha")

                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Abha Generated\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Abha Pending\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }
                }
            }
        }
        ApHealthCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                            start = 10.dp,
                            end = 10.dp,
                            top = 5.dp
                    )
                    .clickable { isSurveyExpanded = !isSurveyExpanded }
                    .animateContentSize(
                            animationSpec = tween(
                                    durationMillis = 500,
                                    easing = FastOutSlowInEasing
                            )
                    )) {
            Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                            modifier = Modifier.weight(1f),
                            imageVector = Icons.Rounded.EditNote,
                            contentDescription = stringResource(R.string.survey)
                    )
                    Text(
                            modifier = Modifier.weight(4.5f),
                            text = stringResource(R.string.survey),
                            color = Neutral8
                    )
                    Icon(
                            modifier = Modifier
                                .align(Alignment.CenterVertically)
                                .weight(0.5f),
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = stringResource(R.string.survey),
                    )
                }
                if (isSurveyExpanded){

                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Available\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Not Available\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }

                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Death\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Permanent Migration\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }

                    HighlightItem4(
                            sharedScope, animatedScope,
                            name = "Temporary\nNo data found",
                            imageRes = R.drawable.outline_groups_3_24,
                            collectionId = 0,
                            onClick = { _, _ ->

                            },
                            index = 0,
                            gradient = gradient2_2,
                            scrollProvider = { 0f },
                            Modifier.fillMaxWidth().wrapContentHeight()
                                .padding(
                                        start = 10.dp,
                                        end = 10.dp,
                                        top = 5.dp
                                )
                    )
                }
            }
        }
        ApHealthCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                            start = 10.dp,
                            end = 10.dp,
                            top = 5.dp
                    )
                    .clickable { isSuspectsExpanded = !isSuspectsExpanded }
                    .animateContentSize(
                            animationSpec = tween(
                                    durationMillis = 500,
                                    easing = FastOutSlowInEasing
                            )
                    )) {
            Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                            modifier = Modifier.weight(1f),
                            imageVector = Icons.Rounded.Groups,
                            contentDescription = stringResource(R.string.suspects)
                    )
                    Text(
                            modifier = Modifier.weight(4.5f),
                            text = stringResource(R.string.suspects),
                            color = Neutral8
                    )
                    Icon(
                            modifier = Modifier
                                .align(Alignment.CenterVertically)
                                .weight(0.5f),
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = stringResource(R.string.suspects),
                    )
                }
                if (isSuspectsExpanded){
                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Only Hypertension\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Only Diabetes\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }

                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Oral Cancer\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Breast Cancer\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }

                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Cervical Cancer\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "COPD\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }

                    HighlightItem4(
                            sharedScope, animatedScope,
                            name = "Nafld\nNo data found",
                            imageRes = R.drawable.outline_groups_3_24,
                            collectionId = 0,
                            onClick = { _, _ ->

                            },
                            index = 0,
                            gradient = gradient2_2,
                            scrollProvider = { 0f },
                            Modifier.fillMaxWidth().wrapContentHeight()
                                .padding(
                                        start = 10.dp,
                                        end = 10.dp,
                                        top = 5.dp
                                )
                    )
                }
            }
        }
        ApHealthCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                            start = 10.dp,
                            end = 10.dp,
                            top = 5.dp
                    )
                    .clickable { isConfirmedExpanded = !isConfirmedExpanded }
                    .animateContentSize(
                            animationSpec = tween(
                                    durationMillis = 500,
                                    easing = FastOutSlowInEasing
                            )
                    )) {
            Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                            modifier = Modifier.weight(1f),
                            imageVector = Icons.Rounded.TaskAlt,
                            contentDescription = stringResource(R.string.confirmed)
                    )
                    Text(
                            modifier = Modifier.weight(4.5f),
                            text = stringResource(R.string.confirmed),
                            color = Neutral8
                    )
                    Icon(
                            modifier = Modifier
                                .align(Alignment.CenterVertically)
                                .weight(0.5f),
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = stringResource(R.string.confirmed),
                    )
                }
                if (isConfirmedExpanded){
                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Only Hypertension\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Only Diabetes\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Both Hypertension and Diabetes\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Oral Cancer\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Breast Cancer\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Cervical Cancer\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }
                }
            }
        }
        ApHealthCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                            start = 10.dp,
                            end = 10.dp,
                            top = 5.dp
                    )
                    .clickable { isFollowupExpanded = !isFollowupExpanded }
                    .animateContentSize(
                            animationSpec = tween(
                                    durationMillis = 500,
                                    easing = FastOutSlowInEasing
                            )
                    )) {
            Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                            modifier = Modifier.weight(1f),
                            imageVector = Icons.AutoMirrored.Rounded.FollowTheSigns,
                            contentDescription = stringResource(R.string.followup)
                    )
                    Text(
                            modifier = Modifier.weight(4.5f),
                            text = stringResource(R.string.followup),
                            color = Neutral8
                    )
                    Icon(
                            modifier = Modifier
                                .align(Alignment.CenterVertically)
                                .weight(0.5f),
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = stringResource(R.string.followup),
                    )
                }
                if (isFollowupExpanded){
                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Only Hypertension\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Only Diabetes\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }

                    HighlightItem4(
                            sharedScope, animatedScope,
                            name = "Both Hypertension and Diabetes\nNo data found",
                            imageRes = R.drawable.outline_groups_3_24,
                            collectionId = 0,
                            onClick = { _, _ ->

                            },
                            index = 0,
                            gradient = gradient2_2,
                            scrollProvider = { 0f },
                            Modifier.fillMaxWidth().wrapContentHeight()
                                .padding(
                                        start = 10.dp,
                                        end = 10.dp,
                                        top = 5.dp
                                )
                    )

                    Text("Examined")

                    Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 4.dp)) {
                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Only Hypertension\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )

                        HighlightItem4(
                                sharedScope, animatedScope,
                                name = "Only Diabetes\nNo data found",
                                imageRes = R.drawable.outline_groups_3_24,
                                collectionId = 0,
                                onClick = { _, _ ->

                                },
                                index = 0,
                                gradient = gradient2_2,
                                scrollProvider = { 0f },
                                Modifier.weight(1f)
                                    .padding(
                                            start = 10.dp,
                                            end = 10.dp,
                                    )
                        )
                    }

                    HighlightItem4(
                            sharedScope, animatedScope,
                            name = "Both Hypertension and Diabetes\nNo data found",
                            imageRes = R.drawable.outline_groups_3_24,
                            collectionId = 0,
                            onClick = { _, _ ->

                            },
                            index = 0,
                            gradient = gradient2_2,
                            scrollProvider = { 0f },
                            Modifier.fillMaxWidth().wrapContentHeight()
                                .padding(
                                        start = 10.dp,
                                        end = 10.dp,
                                        top = 5.dp
                                )
                    )
                }
            }
        }

//        ApHealthCard(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(
//                            start = 10.dp,
//                            end = 10.dp,
//                            top = 5.dp
//                    )
//                    .clickable { isExpanded = !isExpanded }) {
//            Column(
//                    modifier = Modifier.padding(10.dp),
//                    verticalArrangement = Arrangement.Center,
//                    horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                Row(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .wrapContentHeight(),
//                        horizontalArrangement = Arrangement.Center,
//                        verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Icon(
//                            modifier = Modifier.weight(1f),
//                            imageVector = Icons.Rounded.PersonPin,
//                            contentDescription = stringResource(R.string.pou)
//                    )
//                    Text(
//                            modifier = Modifier.weight(4.5f),
//                            text = stringResource(R.string.pou),
//                            color = Neutral8
//                    )
//                    Icon(
//                            modifier = Modifier
//                                .align(Alignment.CenterVertically)
//                                .weight(0.5f),
//                            imageVector = Icons.Rounded.KeyboardArrowDown,
//                            contentDescription = stringResource(R.string.pou),
//                    )
//                }
//            }
//        }
    }
}