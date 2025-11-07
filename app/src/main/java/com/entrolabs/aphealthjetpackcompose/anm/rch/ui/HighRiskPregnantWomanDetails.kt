package com.entrolabs.aphealthjetpackcompose.anm.rch.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite2

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HighRiskPregnantWomanDetails(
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
                    Text(text = "High Risk Pregnant Woman", style = TextStyle(fontSize = 16.sp))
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
        HighRiskPregnantWomanDetailsContent(modifier = Modifier, innerPadding)
    }
}

@Composable
fun HighRiskPregnantWomanDetailsContent(
    modifier: Modifier,
    innerPadding: PaddingValues
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(innerPadding)
            .background(Brush.verticalGradient(colors = gradientLite2))
            .padding(10.dp)
            .verticalScroll(rememberScrollState()),

        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) { }

}