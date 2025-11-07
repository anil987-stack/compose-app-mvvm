package com.entrolabs.aphealthjetpackcompose.anm.ncdCd.ui

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AssignmentTurnedIn
import androidx.compose.material.icons.outlined.AutoFixHigh
import androidx.compose.material.icons.outlined.Bloodtype
import androidx.compose.material.icons.outlined.Coronavirus
import androidx.compose.material.icons.outlined.FoodBank
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral2
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose2
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose3
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite3
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard

/**
 * Created by Chakri on 25,June,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

@OptIn(ExperimentalMaterial3Api::class,
       ExperimentalSharedTransitionApi::class
)
@Composable
fun Survey(sharedScope: SharedTransitionScope,
           animatedScope: AnimatedContentScope,
        onNavigateClick: (AnmNavRoutes) -> Unit,
        onBackClick: () -> Unit
) {
    with(sharedScope){
        Scaffold(modifier = Modifier.sharedElement(
                sharedScope.rememberSharedContentState(key = AnmNavRoutes.NCD_CD_SURVEY.route),
                animatedVisibilityScope = animatedScope
        ),
                topBar = {
                    CenterAlignedTopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = Rose2,
                                    titleContentColor = Rose11,
                            ),
                            title = {
                                Text(stringResource(R.string.ncd_cd_survey))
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
            NCDCDSurvey(innerPadding)
        }
    }
}

@Composable
fun NCDCDSurvey(innerPadding: PaddingValues){
    Box(
            Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(
                        brush = Brush.verticalGradient(
                                colors = gradientLite3
                        )
                )
    ) {
        Column {
            Column(modifier = Modifier.padding(10.dp)) {
                Row(modifier = Modifier.padding(top = 10.dp)) {
                    Text(
                            modifier = Modifier.weight(1f),
                            text = stringResource(R.string.district_name),
                            color = Rose11,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                    )

                    Text(
                            text = "District Name",
                            modifier = Modifier
                                .padding(end = 10.dp)
                                .weight(1f)
                                .wrapContentSize(align = Alignment.CenterEnd),
                            color = Neutral7
                    )
                }
                HorizontalDivider(color = Neutral2)

                Row(modifier = Modifier.padding(top = 10.dp)) {
                    Text(
                            modifier = Modifier.weight(1f),
                            text = stringResource(R.string.phc_name),
                            color = Rose11,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                    )
                    Text(
                            "Phc Name",
                            modifier = Modifier
                                .padding(end = 10.dp)
                                .weight(1f)
                                .wrapContentSize(align = Alignment.CenterEnd),
                            color = Neutral7
                    )
                }
                HorizontalDivider(color = Neutral2)

                Row(modifier = Modifier.padding(top = 10.dp)) {
                    Text(
                            modifier = Modifier.weight(1f),
                            text = stringResource(R.string.sec_code),
                            color = Rose11,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                    )
                    Text(
                            "Sec Code",
                            modifier = Modifier
                                .padding(end = 10.dp)
                                .weight(1f)
                                .wrapContentSize(align = Alignment.CenterEnd),
                            color = Neutral7
                    )
                }

                HorizontalDivider(color = Neutral2)

                Row(modifier = Modifier.padding(top = 10.dp)) {
                    Text(
                            modifier = Modifier.weight(1f),
                            text = stringResource(R.string.sec_name),
                            color = Rose11,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                    )
                    Text(
                            "Sec Name",
                            modifier = Modifier
                                .padding(end = 10.dp)
                                .weight(1f)
                                .wrapContentSize(align = Alignment.CenterEnd),
                            color = Neutral7
                    )
                }
                HorizontalDivider(color = Neutral2)
            }

            ApHealthCard(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 10.dp, end = 10.dp, top = 10.dp)
                        .border(
                                1.dp,
                                Rose11,
                                RoundedCornerShape(16.dp)
                        )
            ) {
                Row(
                        modifier = Modifier.padding(5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                            modifier = Modifier
                                .size(35.dp)
                                .weight(0.3f),
                            imageVector = Icons.Outlined.AssignmentTurnedIn,
                            contentDescription = stringResource(R.string.ncd_cd_survey),
                            tint = Rose3
                    )
                    Text(
                            modifier = Modifier.weight(0.5f),
                            text = stringResource(R.string.c_back_history),
                            color = Neutral7
                    )

                    IconButton(onClick = {}) {
                        Icon(
                                modifier = Modifier
                                    .size(25.dp)
                                    .weight(0.2f),
                                imageVector = Icons.Rounded.KeyboardArrowDown,
                                contentDescription = stringResource(R.string.ncd_cd_survey)
                        )
                    }
                }
            }

            ApHealthCard(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 10.dp, end = 10.dp, top = 10.dp)
                        .border(
                                1.dp,
                                Rose11,
                                RoundedCornerShape(16.dp)
                        )
            ) {
                Row(
                        modifier = Modifier.padding(5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                            modifier = Modifier
                                .size(35.dp)
                                .weight(0.3f),
                            imageVector = Icons.Outlined.FoodBank,
                            contentDescription = stringResource(R.string.ncd_cd_survey),
                            tint = Rose3
                    )
                    Text(
                            modifier = Modifier.weight(0.5f),
                            text = stringResource(R.string.health_habits),
                            color = Neutral7
                    )
                    IconButton(onClick = {}) {
                        Icon(
                                modifier = Modifier
                                    .size(25.dp)
                                    .weight(0.2f),
                                imageVector = Icons.Rounded.KeyboardArrowDown,
                                contentDescription = stringResource(R.string.ncd_cd_survey)
                        )
                    }
                }
            }

            ApHealthCard(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 10.dp, end = 10.dp, top = 10.dp)
                        .border(
                                1.dp,
                                Rose11,
                                RoundedCornerShape(16.dp)
                        )
            ) {
                Row(
                        modifier = Modifier.padding(5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                            modifier = Modifier
                                .size(35.dp)
                                .weight(0.3f),
                            imageVector = Icons.Outlined.Bloodtype,
                            contentDescription = stringResource(R.string.ncd_cd_survey),
                            tint = Rose3
                    )
                    Text(
                            modifier = Modifier.weight(0.5f),
                            text = stringResource(R.string.blood_pressure),
                            color = Neutral7
                    )
                    IconButton(onClick = {}) {
                        Icon(
                                modifier = Modifier
                                    .size(25.dp)
                                    .weight(0.2f),
                                imageVector = Icons.Rounded.KeyboardArrowDown,
                                contentDescription = stringResource(R.string.ncd_cd_survey)
                        )
                    }
                }
            }

            ApHealthCard(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 10.dp, end = 10.dp, top = 10.dp)
                        .border(
                                1.dp,
                                Rose11,
                                RoundedCornerShape(16.dp)
                        )
            ) {
                Row(
                        modifier = Modifier.padding(5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                            modifier = Modifier
                                .size(35.dp)
                                .weight(0.3f),
                            imageVector = Icons.Outlined.HealthAndSafety,
                            contentDescription = stringResource(R.string.ncd_cd_survey),
                            tint = Rose3
                    )
                    Text(
                            modifier = Modifier.weight(0.5f),
                            text = stringResource(R.string.sugar),
                            color = Neutral7
                    )
                    IconButton(onClick = {}) {
                        Icon(
                                modifier = Modifier
                                    .size(25.dp)
                                    .weight(0.2f),
                                imageVector = Icons.Rounded.KeyboardArrowDown,
                                contentDescription = stringResource(R.string.ncd_cd_survey)
                        )
                    }
                }
            }

            ApHealthCard(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 10.dp, end = 10.dp, top = 10.dp)
                        .border(
                                1.dp,
                                Rose11,
                                RoundedCornerShape(16.dp)
                        )
            ) {
                Row(
                        modifier = Modifier.padding(5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                            modifier = Modifier
                                .size(35.dp)
                                .weight(0.3f),
                            imageVector = Icons.Outlined.Coronavirus,
                            contentDescription = stringResource(R.string.ncd_cd_survey),
                            tint = Rose3
                    )
                    Text(
                            modifier = Modifier.weight(0.5f),
                            text = stringResource(R.string.oral_cancer),
                            color = Neutral7
                    )
                    IconButton(onClick = {}) {
                        Icon(
                                modifier = Modifier
                                    .size(25.dp)
                                    .weight(0.2f),
                                imageVector = Icons.Rounded.KeyboardArrowDown,
                                contentDescription = stringResource(R.string.ncd_cd_survey)
                        )
                    }
                }
            }

            ApHealthCard(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 10.dp, end = 10.dp, top = 10.dp)
                        .border(
                                1.dp,
                                Rose11,
                                RoundedCornerShape(16.dp)
                        )
            ) {
                Row(
                        modifier = Modifier.padding(5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                            modifier = Modifier
                                .size(35.dp)
                                .weight(0.3f),
                            imageVector = Icons.Outlined.AutoFixHigh,
                            contentDescription = stringResource(R.string.ncd_cd_survey),
                            tint = Rose3
                    )
                    Text(
                            modifier = Modifier.weight(0.5f),
                            text = stringResource(R.string.abha_number_creation),
                            color = Neutral7
                    )
                    IconButton(onClick = {}) {
                        Icon(
                                modifier = Modifier
                                    .size(25.dp)
                                    .weight(0.2f),
                                imageVector = Icons.Rounded.KeyboardArrowDown,
                                contentDescription = stringResource(R.string.ncd_cd_survey)
                        )
                    }
                }
            }
        }

    }
}