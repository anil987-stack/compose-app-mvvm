@file:OptIn(ExperimentalMaterial3Api::class)

package com.entrolabs.aphealthjetpackcompose.anm.rch.ui

import androidx.compose.animation.EnterExitState
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalSharedTransitionScope
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import com.entrolabs.aphealthjetpackcompose.ui.theme.*
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard
import com.entrolabs.aphealthjetpackcompose.uiComponents.cardWidthWithPaddingPx
import com.entrolabs.aphealthjetpackcompose.uiComponents.offsetGradientBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HighRiskPregnantWomanScreen(
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Shadow0,
                    titleContentColor = Lavender11,
                ),
                title = {
                    Text(
                        text = "High Risk Pregnant Woman",
                        style = TextStyle(fontSize = 16.sp)
                    )
                },
                navigationIcon = {
                    Icon(
                        modifier = Modifier.clickable {
                            onBackClick()
                        },
                        imageVector = Icons.Outlined.ArrowBackIosNew,
                        contentDescription = stringResource(R.string.back_click_icon),
                        tint = Lavender11
                    )
                }
            )
        }
    ) { innerPadding ->
        HighRiskPregnantWomanScreenContent(modifier = Modifier, innerPadding)
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun HighRiskPregnantWomanScreenContent(modifier: Modifier, innerpadding: PaddingValues) {


    var animationProgress by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        animationProgress = 1f
    }

    val animatedProgress by animateFloatAsState(
        targetValue = animationProgress,
        animationSpec = tween(durationMillis = 1500),
        label = "number_animation"
    )

    Column(
        modifier = Modifier
            .padding(innerpadding)
            .fillMaxSize()
            .background(Neutral0)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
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

            ApHealthCard(
                elevation = 12.dp,
                shape = RoundedCornerShape(roundedCornerAnimation),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        APHealthJetpackComposeTheme.colors.uiBorder.copy(alpha = 0.12f),
                        RoundedCornerShape(roundedCornerAnimation)
                    )
            )
            {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .offsetGradientBackground(
                            colors = gradient3_1,
                            width = { 6 * cardWidthWithPaddingPx },
                            offset = { 0f }
                        )
                        .padding(20.dp)
                ) {

                    Column(
                        modifier = Modifier
                            .weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                       Spacer(Modifier.height(25.dp))
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .background(
                                    brush = Brush.radialGradient(
                                        colors = listOf(
                                            Lavender9.copy(alpha = 0.2f),
                                            Lavender9.copy(alpha = 0.1f)
                                        )
                                    ),
                                    shape = RoundedCornerShape(40.dp)
                                )
                                .padding(12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.pw_high_risk),
                                contentDescription = "Pregnant Woman Icon",
                                modifier = Modifier.size(30.dp),
                                colorFilter = ColorFilter.tint(Lavender9)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))


                        Text(
                            text = "${(1248 * animatedProgress).toInt()}",
                            color = Lavender9,
                            fontWeight = FontWeight.Bold,
                            fontSize = 26.sp
                        )

                        Text(
                            text = "High Risk Pregnant Women",
                            color = Lavender9,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 16.sp,
                            style = TextStyle(textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                        )
                    }


                    Column(
                        modifier = Modifier
                            .weight(0.7f)
                            .padding(start = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        StatusItem(
                            label = "Total",
                            value = "${(1248 * animatedProgress).toInt()}",
                            color = Neutral7,
                            isHighlighted = true
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        StatusItem(
                            label = "Pending",
                            value = "${(1248 * animatedProgress).toInt()}",
                            color = Color(0xFFFF6B6B),
                            isHighlighted = false
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        StatusItem(
                            label = "Completed",
                            value = "${(1248 * animatedProgress).toInt()}",
                            color = Color(0xFF4CAF50),
                            isHighlighted = false
                        )
                    }
                }
            }


            ApHealthCard(
                elevation = 8.dp,
                shape = RoundedCornerShape(roundedCornerAnimation),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        Color(0xFFFFB74D),
                        RoundedCornerShape(roundedCornerAnimation)
                    )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFFFFF8E1),
                                    Color(0xFFFFF3C4)
                                )
                            )
                        )
                        .padding(20.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = "Info",
                            tint = Color(0xFFFF8F00),
                            modifier = Modifier.size(24.dp)
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(
                            text = "Important Notice",
                            color = Color(0xFFE65100),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))


                    Text(
                        text = "If any high-risk pregnant woman is not identified, please update your records in the ANMOL/RCH portal to ensure proper care coordination.",
                        color = Color(0xFF5D4037),
                        fontSize = 14.sp,
                        fontFamily = FontFamily.Default,
                        lineHeight = 20.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))


                    OutlinedButton(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Color(0xFFFF8F00)
                        ),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            Color(0xFFFF8F00)
                        )
                    ) {
                        Text(
                            text = "Open ANMOL/RCH Portal",
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }


        }
    }
}

@Composable
private fun StatusItem(
    label: String,
    value: String,
    color: Color,
    isHighlighted: Boolean
)
{
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(
                color = if (isHighlighted) Color.White.copy(alpha = 0.2f) else Color.Transparent,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(vertical = 8.dp, horizontal = 12.dp)
    ) {
        Text(
            text = label,
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp,
            color = color
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = value,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = color
        )

        if (!isHighlighted) {
            Spacer(modifier = Modifier.height(4.dp))
            HorizontalDivider(
                color = Lavender9.copy(alpha = 0.5f),
                thickness = 1.dp,
                modifier = Modifier.width(40.dp)
            )
        }
    }
}

