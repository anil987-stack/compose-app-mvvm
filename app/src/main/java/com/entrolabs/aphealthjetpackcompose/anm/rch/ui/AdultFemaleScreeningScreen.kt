package com.entrolabs.aphealthjetpackcompose.anm.rch.ui

import androidx.compose.animation.EnterExitState
import androidx.compose.animation.core.animateDp
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.ncdCdMain.DropdownFilterChip
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender5
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow0
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite2
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthButton
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard
import com.entrolabs.aphealthjetpackcompose.uiComponents.InfoRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdultFemaleScreeningScreen(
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
                    Text(text = "Adult Female Screening", style = TextStyle(fontSize = 16.sp))
                },
                navigationIcon = {
                    Icon(
                        modifier = Modifier.clickable(onClick = { onBackClick.invoke() }),
                        painter = painterResource(R.drawable.outline_arrow_left_alt_24),
                        contentDescription = stringResource(R.string.back_click_icon),
                        tint = Lavender11
                    )
                })
        },
    ) { innerPadding ->
        AdultFemaleScreeningScreenContent(modifier = Modifier, innerPadding)
    }
}

@Composable
fun AdultFemaleScreeningScreenContent(modifier: Modifier.Companion, innerPadding: PaddingValues) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(innerPadding)
            .background(Brush.verticalGradient(colors = gradientLite2))
            .verticalScroll(rememberScrollState())
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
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

        Text(
            text = "Select Type",
            color = Lavender9,
            fontSize = 16.sp,
            fontFamily = FontFamily.Default,

            )
        DropdownFilterChip()

        Text(
            text = "Select Institute",
            color = Lavender9,
            fontSize = 16.sp,
            fontFamily = FontFamily.Default,
        )
        DropdownFilterChip()

        ApHealthButton(
            onClick = {},
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
        ) {
            Text(text = "Search")
        }

        repeat(3) {
            ApHealthCard(
                elevation = 8.dp,
                shape = RoundedCornerShape(roundedCornerAnimation),
                modifier = Modifier
                    .border(
                        1.dp,
                        Lavender5,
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
                            .padding(vertical = 10.dp, horizontal = 5.dp)
                    ) {


                        InfoRow("Institute ID", "16")
                        InfoRow("Institute Name", "test")

                    }


                }
            }
        }




    }
}


