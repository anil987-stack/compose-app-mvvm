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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.navigation.NavHostController
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalSharedTransitionScope
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose2
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose3
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow0
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite3
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite6
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite7
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard
import com.entrolabs.aphealthjetpackcompose.uiComponents.cardWidthWithPaddingPx
import com.entrolabs.aphealthjetpackcompose.uiComponents.offsetGradientBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChildDeathScreen(
    navController: NavHostController,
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
                    Text(text = "Child Death", fontSize = 16.sp)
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
        ChildDeathScreenContent(modifier = Modifier, innerPadding, navController)
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun ChildDeathScreenContent(
    modifier: Modifier,
    innerPadding: PaddingValues,
    navController: NavHostController,
) {
    var animationProgress by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        animationProgress = 1f
    }

    val animatedProgress by animateFloatAsState(
        targetValue = animationProgress,
        animationSpec = tween(durationMillis = 1500),
        label = "number_animation"
    )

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
                    elevation = 2.dp,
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
                    )
                    {

                        Column(
                            modifier = Modifier
                                .weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally
                        )
                        {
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
                                    painter = painterResource(id = R.drawable.child_deaths_ic),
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
                                text = "Child Death Status",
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
) {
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