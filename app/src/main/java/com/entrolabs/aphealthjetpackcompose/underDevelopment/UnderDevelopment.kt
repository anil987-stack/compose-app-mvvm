package com.entrolabs.aphealthjetpackcompose.underDevelopment

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose11

/**
 * Created by Chakri on 03,July,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

@Composable
fun UnderDevelopment(isShowBackIcon : Boolean = true, navigateBack: () -> Unit) {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.under_development))
    val progress by animateLottieCompositionAsState(
            composition,
            iterations = LottieConstants.IterateForever
    )
    Box {
        if (isShowBackIcon){
            IconButton(
                    modifier = Modifier
                        .statusBarsPadding()
                        .padding(5.dp),
                    onClick = {
                        navigateBack.invoke()
                    }) {
                Icon(
                        modifier = Modifier,
                        painter = painterResource(R.drawable.outline_arrow_left_alt_24),
                        contentDescription = stringResource(R.string.back_click_icon),
                        tint = Lavender11
                )
            }
        }

        LottieAnimation(
                modifier = Modifier.fillMaxSize(),
                composition = composition,
                progress = { progress },
        )

        Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 200.dp),
                color = Rose11,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 28.sp,
                text = "Under Development..!⚠"
        )
    }

}