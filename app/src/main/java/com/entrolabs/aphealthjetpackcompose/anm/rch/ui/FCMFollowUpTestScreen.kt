package com.entrolabs.aphealthjetpackcompose.anm.rch.ui

import androidx.compose.animation.EnterExitState
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.core.animateDp
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Schedule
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalSharedTransitionScope
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose2
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose9
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite7
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FCMFollowUpTestScreen(
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Rose2,
                    titleContentColor = Lavender11,
                ),
                title = {
                    Text(text = "FCM Follow Up Test", fontSize = 17.sp)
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
        FCMFollowUpTestScreenContent(modifier = Modifier, innerPadding)
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun FCMFollowUpTestScreenContent(
    modifier: Modifier,
    innerPadding: PaddingValues,
) {

    Box(
        Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = gradientLite7
                )
            )
    ) {
        val sharedTransitionScope =
            LocalSharedTransitionScope.current ?: throw IllegalStateException("No Scope found")
        val animatedVisibilityScope =
            LocalNavAnimatedVisibilityScope.current ?: throw IllegalStateException("No Scope found")
        with(sharedTransitionScope) {
            val roundedCornerAnimation by animatedVisibilityScope.transition.animateDp(label = "rounded corner") { enterExit: EnterExitState ->
                when (enterExit) {
                    EnterExitState.PreEnter -> 0.dp
                    EnterExitState.Visible -> 20.dp
                    EnterExitState.PostExit -> 20.dp
                }
            }
            Column(
                modifier = modifier
                    .verticalScroll(rememberScrollState())
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            )
            {
                ApHealthCard(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(roundedCornerAnimation),
                    modifier = Modifier
                        .border(
                            2.dp,
                            Color(0xFF00E5FF),
                            RoundedCornerShape(roundedCornerAnimation)
                        )
                )
                {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 20.dp, horizontal = 10.dp)
                    ) {

                        Row(

                        ) {

                            Icon(
                                imageVector = Icons.Default.BarChart,
                                contentDescription = "",
                                tint = Color.Black,
                                modifier = Modifier.padding(end = 4.dp)
                            )

                            Text(
                                text = "Total Beneficiaries",
                                modifier = Modifier
                                    .weight(.7f),
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )

                            Text(
                                text = "15",
                                color = Lavender9,
                                fontSize = 20.sp,
                                fontFamily = FontFamily.Default,
                                fontWeight = FontWeight.Bold,
                            )
                        }

                        Spacer(modifier = Modifier.padding(5.dp))
                        Text(
                            text = "To Follow Up",
                            color = Color.Black,
                            fontWeight = FontWeight.Medium,
                            fontSize = 15.sp
                        )
                    }


                }
                ApHealthCard(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(roundedCornerAnimation),
                    modifier = Modifier
                        .border(
                            2.dp,
                            Color(0xFF00FF88),
                            RoundedCornerShape(roundedCornerAnimation)
                        )
                )
                {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 20.dp, horizontal = 10.dp)
                    ) {

                        Row(

                        ) {

                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "",
                                tint = Color.Black,
                                modifier = Modifier.padding(end = 4.dp)
                            )

                            Text(
                                text = "Completed Follow Up",
                                modifier = Modifier
                                    .weight(.7f),
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )

                            Text(
                                text = "20",
                                color = Lavender9,
                                fontSize = 20.sp,
                                fontFamily = FontFamily.Default,
                                fontWeight = FontWeight.Bold,
                            )
                        }

                        Spacer(modifier = Modifier.padding(5.dp))
                        Text(
                            text = "Successfully Processed",
                            color = Color.Black,
                            fontWeight = FontWeight.Medium,
                            fontSize = 15.sp
                        )
                    }


                }
                ApHealthCard(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(roundedCornerAnimation),
                    modifier = Modifier
                        .border(
                            2.dp,
                            Color(0xFFFF0080),
                            RoundedCornerShape(roundedCornerAnimation)
                        )
                )
                {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 20.dp, horizontal = 10.dp)
                    ) {

                        Row(

                        ) {

                            Icon(
                                imageVector = Icons.Default.AccessTime,
                                contentDescription = "",
                                tint = Color.Black,
                                modifier = Modifier.padding(end = 4.dp)
                            )

                            Text(
                                text = "Pending Follow Up",
                                modifier = Modifier
                                    .weight(.7f),
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )

                            Text(
                                text = "10",
                                color = Lavender9,
                                fontSize = 20.sp,
                                fontFamily = FontFamily.Default,
                                fontWeight = FontWeight.Bold,
                            )
                        }

                        Spacer(modifier = Modifier.padding(5.dp))
                        Text(
                            text = "Awaiting Processed",
                            color = Color.Black,
                            fontWeight = FontWeight.Medium,
                            fontSize = 15.sp
                        )
                    }


                }


            }
        }
    }


}