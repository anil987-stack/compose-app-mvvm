package com.entrolabs.aphealthjetpackcompose.anm.ncdCd.ui

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.animateDp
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FamilyRestroom
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalSharedTransitionScope
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Teal2
import com.entrolabs.aphealthjetpackcompose.ui.theme.Teal3
import com.entrolabs.aphealthjetpackcompose.ui.theme.TealA2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite6
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard

/**
 * Created by Chakri on 24,June,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */


@OptIn(ExperimentalMaterial3Api::class,
       ExperimentalSharedTransitionApi::class
)
@Composable
fun SurveyCompletedDetails(
        sharedScope: SharedTransitionScope,
        animatedScope: AnimatedContentScope,
        onNavigateClick: (AnmNavRoutes) -> Unit,
        onBackClick: () -> Unit
) {
    with(sharedScope){
        Scaffold(modifier = Modifier.sharedElement(
                sharedScope.rememberSharedContentState(key = "18+Count"),
                animatedVisibilityScope = animatedScope
        ),
                topBar = {
                    CenterAlignedTopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = Teal2,
                                    titleContentColor = Lavender11,
                            ),
                            title = {
                                Text(stringResource(R.string.survey_completed_details))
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
            SurveyDetailsCards(innerPadding)
        }
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SurveyDetailsCards(innerPadding: PaddingValues) {
    Box(
            Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(
                        brush = Brush.verticalGradient(
                                colors = gradientLite6
                        )
                )
    ) {
        val sharedTransitionScope = LocalSharedTransitionScope.current ?: throw IllegalStateException("No Scope found")
        val animatedVisibilityScope = LocalNavAnimatedVisibilityScope.current ?: throw IllegalStateException("No Scope found")
        with(sharedTransitionScope) {
            val roundedCornerAnimation by animatedVisibilityScope.transition.animateDp(label = "rounded corner") { enterExit: EnterExitState ->
                when (enterExit) {
                    EnterExitState.PreEnter -> 0.dp
                    EnterExitState.Visible -> 20.dp
                    EnterExitState.PostExit -> 20.dp
                }
            }

            Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
            ) {
                ApHealthCard(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(roundedCornerAnimation),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 10.dp, end = 10.dp, top = 10.dp)
                            .border(
                                    1.dp,
                                    TealA2,
                                    RoundedCornerShape(roundedCornerAnimation)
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
                                imageVector = Icons.Outlined.FamilyRestroom,
                                contentDescription = stringResource(R.string.survey_completed_details),
                                tint = Teal3
                        )
                        Text(
                                modifier = Modifier.weight(0.5f),
                                text = stringResource(R.string.death_count),
                                color = Neutral7
                        )
                        Text(
                                modifier = Modifier.weight(0.1f),
                                text = "187",
                                fontWeight = FontWeight.ExtraBold
                        )

                        IconButton(onClick = {}) {
                            Icon(
                                    modifier = Modifier
                                        .size(25.dp)
                                        .weight(0.1f),
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = stringResource(R.string.survey_completed_details)
                            )
                        }
                    }
                }

                ApHealthCard(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(roundedCornerAnimation),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 10.dp, end = 10.dp, top = 10.dp)
                            .border(
                                    1.dp,
                                    TealA2,
                                    RoundedCornerShape(roundedCornerAnimation)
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
                                imageVector = Icons.Outlined.FamilyRestroom,
                                contentDescription = stringResource(R.string.survey_completed_details),
                                tint = Teal3
                        )
                        Text(
                                modifier = Modifier.weight(0.5f),
                                text = stringResource(R.string.permanent_migrate_people),
                                color = Neutral7
                        )
                        Text(
                                modifier = Modifier.weight(0.1f),
                                text = "389",
                                fontWeight = FontWeight.ExtraBold
                        )

                        IconButton(onClick = {}) {
                            Icon(
                                    modifier = Modifier
                                        .size(25.dp)
                                        .weight(0.1f),
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = stringResource(R.string.survey_completed_details)
                            )
                        }
                    }
                }

                ApHealthCard(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(roundedCornerAnimation),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 10.dp, end = 10.dp, top = 10.dp)
                            .border(
                                    1.dp,
                                    TealA2,
                                    RoundedCornerShape(roundedCornerAnimation)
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
                                imageVector = Icons.Outlined.FamilyRestroom,
                                contentDescription = stringResource(R.string.survey_completed_details),
                                tint = Teal3
                        )
                        Text(
                                modifier = Modifier.weight(0.5f),
                                text = stringResource(R.string.temporary_migrate_people),
                                color = Neutral7
                        )
                        Text(
                                modifier = Modifier.weight(0.1f),
                                text = "250",
                                fontWeight = FontWeight.ExtraBold
                        )

                        IconButton(onClick = {}) {
                            Icon(
                                    modifier = Modifier
                                        .size(25.dp)
                                        .weight(0.1f),
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = stringResource(R.string.survey_completed_details)
                            )
                        }
                    }
                }

                ApHealthCard(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(roundedCornerAnimation),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 10.dp, end = 10.dp, top = 10.dp)
                            .border(
                                    1.dp,
                                    TealA2,
                                    RoundedCornerShape(roundedCornerAnimation)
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
                                imageVector = Icons.Outlined.FamilyRestroom,
                                contentDescription = stringResource(R.string.survey_completed_details),
                                tint = Teal3
                        )
                        Text(
                                modifier = Modifier.weight(0.5f),
                                text = stringResource(R.string.c_back_survey_completed_count),
                                color = Neutral7
                        )
                        Text(
                                modifier = Modifier.weight(0.1f),
                                text = "1000",
                                fontWeight = FontWeight.ExtraBold
                        )

                        IconButton(onClick = {}) {
                            Icon(
                                    modifier = Modifier
                                        .size(25.dp)
                                        .weight(0.1f),
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = stringResource(R.string.survey_completed_details)
                            )
                        }
                    }
                }
            }
        }
    }
}