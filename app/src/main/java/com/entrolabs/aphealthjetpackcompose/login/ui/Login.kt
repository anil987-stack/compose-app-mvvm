@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.entrolabs.aphealthjetpackcompose.login.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.BoundsTransform
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.safeGesturesPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicSecureTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material.icons.outlined.WifiOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.login.LoginViewModel
import com.entrolabs.aphealthjetpackcompose.network.ApiState
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import com.entrolabs.aphealthjetpackcompose.ui.theme.FunctionalRed
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral6
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral8
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite1
import com.entrolabs.aphealthjetpackcompose.uiComponents.AppAlertDialog
import com.entrolabs.aphealthjetpackcompose.uiComponents.TripleOrbitLoadingAnimation
import kotlinx.coroutines.delay

/**
 * Created by Chakri on 30,April,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

val LocalNavAnimatedVisibilityScope = compositionLocalOf<AnimatedVisibilityScope?> { null }
val LocalSharedTransitionScope = compositionLocalOf<SharedTransitionScope?> { null }

fun <T> spatialExpressiveSpring() = spring<T>(
        dampingRatio = 0.8f,
        stiffness = 380f
)

fun <T> nonSpatialExpressiveSpring() = spring<T>(
        dampingRatio = 1f,
        stiffness = 1600f
)

val apHealthBoundsTransform = BoundsTransform { _, _ ->
    spatialExpressiveSpring()
}

@Composable
fun Login(
        viewModel: LoginViewModel = hiltViewModel(),
        loginCLick: () -> Unit
) {
    var userName by rememberSaveable { mutableStateOf("") }
    val passwordState = remember { TextFieldState() }
    var isUiVisible by remember { mutableStateOf(false) }
    var visible by remember { mutableStateOf(false) }
    var showBottomSheet by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()
    val keyboardController = LocalSoftwareKeyboardController.current

    /**Validation**/
    var isUserNameError by remember { mutableStateOf(false) }

    /**ViewModel Properties**/
    val showLoading by viewModel.loading.collectAsStateWithLifecycle()
    val isLoginSuccess by viewModel.isLoginSuccess.collectAsStateWithLifecycle()

    visible = passwordState.text.isNotBlank()


    LaunchedEffect(true) {
        delay(500L)
        isUiVisible = true
        viewModel.getUserData()
    }


    Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                        brush = Brush.verticalGradient(
                                colors = gradientLite1
                        )
                )
                .verticalScroll(scrollState)
    ) {
        Column(
                modifier = Modifier
                    .wrapContentSize()
                    .align(Alignment.Center)
                    .padding(bottom = 300.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedVisibility(
                    modifier = Modifier
                        .wrapContentSize()
                        .statusBarsPadding(),
                    visible = isUiVisible,
                    enter = fadeIn(),
                    exit = fadeOut(
                            animationSpec = tween(durationMillis = 250)
                    )
            ) {
                Image(
                        contentScale = ContentScale.Crop,
                        painter = painterResource(id = R.drawable.ap_health_icon_new),
                        contentDescription = "App ICon"
                )
            }

            if (viewModel.isAutoLoginFailed.value.not()) {
                AnimatedVisibility(
                        visible = isUiVisible,
                                   enter = slideInHorizontally(animationSpec = tween(durationMillis = 1000)) { fullWidth ->
                                       -fullWidth / 1
                                   } + fadeIn(animationSpec = tween(durationMillis = 200)),
                                   exit = slideOutHorizontally(animationSpec = spring(stiffness = Spring.StiffnessMediumLow)) {
                                       200
                                   } + fadeOut()) {
                    val brush = remember {
                        Brush.linearGradient(
                                colors = gradient3
                        )
                    }

                    OutlinedTextField(
                            textStyle = TextStyle(brush = brush),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                        start = 20.dp,
                                        end = 20.dp
                                ),
                            isError = isUserNameError,
                            value = userName,
                            label = { Text("UserName") },
                            onValueChange = {
                                userName = it
                                isUserNameError = false
                            },
                            singleLine = true,
                            maxLines = 1,
                            shape = RoundedCornerShape(20.dp),
                            keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Text,
                                    imeAction = ImeAction.Next
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedBorderColor = Lavender11,
                                    focusedBorderColor = Lavender11,
                                    unfocusedTextColor = Neutral8,
                                    focusedTextColor = Neutral8,
                                    cursorColor = Lavender9,
                                    unfocusedLabelColor = Neutral6,
                                    focusedLabelColor = Lavender11,
                                    errorBorderColor = FunctionalRed,
                                    errorLabelColor = FunctionalRed,
                                    errorCursorColor = FunctionalRed,
                            )
                    )
                }


                AnimatedVisibility(
                        visible = isUiVisible,
                                   enter = slideInHorizontally(animationSpec = tween(durationMillis = 1000)) { fullWidth ->
                                       fullWidth / 1
                                   } + fadeIn(animationSpec = tween(durationMillis = 200)),
                                   exit = slideOutHorizontally(animationSpec = spring(stiffness = Spring.StiffnessMediumLow)) {
                                       200
                                   } + fadeOut()) {
                    Column {
                        Text(
                                "Password",
                                modifier = Modifier.padding(
                                        start = 30.dp,
                                        top = 5.dp
                                )
                        )
                        PasswordTextField(passwordState)

                        TextButton(
                                modifier = Modifier
                                    .align(Alignment.End)
                                    .padding(end = 20.dp),
                                onClick = {
                                    showBottomSheet = true
                                }) {
                            Text(
                                    "Forgot Password?",
                                    color = Color.Black
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(
                    visible = visible,
                               enter = slideInHorizontally(animationSpec = tween(durationMillis = 1000)) { fullWidth ->
                                   -fullWidth / 1
                               } + fadeIn(animationSpec = tween(durationMillis = 200)),
                               exit = slideOutHorizontally(animationSpec = spring(stiffness = Spring.StiffnessMediumLow)) {
                                   200
                               } + fadeOut()) {
                OutlinedIconButton(
                        modifier = Modifier.padding(top = 10.dp),
                        onClick = {
                            keyboardController?.hide()
                            viewModel.validateLoginDetails(
                                    userName,
                                    passwordState.text.toString()
                            ) { userName, password ->
                                isUserNameError = userName
                            }
                        },
                        colors = IconButtonDefaults.outlinedIconButtonColors(contentColor = Lavender9),
                        border = BorderStroke(
                                1.dp,
                                Color.Black
                        )
                ) {
                    Icon(
                            Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Localized description"
                    )
                }
            }
        }
        AnimatedVisibility(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .safeGesturesPadding(),
                visible = isUiVisible,
                enter = fadeIn(
                        initialAlpha = 0.4f
                ),
                exit = fadeOut(
                        animationSpec = tween(durationMillis = 250)
                )
        ) {
            Column {
                Lottie(Modifier)
                Row(
                        modifier = Modifier.padding(
                                10.dp
                        )
                ) {
                    Image(
                            modifier = Modifier
                                .width(60.dp)
                                .height(60.dp)
                                .weight(1f),
                            painter = painterResource(id = R.mipmap.ic_aplogo),
                            contentDescription = "App ICon"
                    )
                    Column(
                            modifier = Modifier
                                .weight(4f)
                                .padding(end = 5.dp)
                                .wrapContentSize()
                                .align(Alignment.CenterVertically),
                            verticalArrangement = Arrangement.Bottom
                    ) {
                        Text(
                                text = stringResource(R.string.medical),
                                style = TextStyle(
                                        fontSize = 14.sp,
                                        color = Neutral7
                                )
                        )
                        Text(
                                text = stringResource(R.string.gov),
                                style = TextStyle(
                                        fontSize = 12.sp,
                                        color = Neutral7
                                )
                        )
                    }
                }
            }
        }
    }


    if (showBottomSheet) {
        ForgotPasswordBottomSheet(
                true,
                getOtp = {

                },
                submitOtp = { otp, password, confirmPassword ->

                },
                onDismiss = {
                    showBottomSheet = false
                })
    }

    isLoginSuccess.let { state ->
        when (state) {
            is ApiState.Success<*> -> {
                loginCLick.invoke()
            }
            is ApiState.Failure -> {
                AppAlertDialog(
                        onDismissRequest = {
                            viewModel.setEmptyToStates()
                        },
                        onConfirmation = {
                            viewModel.setEmptyToStates()
                        },
                        dialogTitle = "Login Failed",
                        dialogText = state.errorMessage,
                        icon = Icons.Outlined.WarningAmber,
                        true
                )
            }
            else -> {

            }
        }
    }

    if (viewModel.isNetworkAvailable.value) {
        Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White),
                contentAlignment = Alignment.Center
        ) {
            Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                        text = "No Internet Connection",
                        textAlign = TextAlign.Center
                )

                Image(
                        modifier = Modifier
                            .width(100.dp)
                            .height(100.dp),
                        contentScale = ContentScale.Crop,
                        imageVector = Icons.Outlined.WifiOff,
                        contentDescription = "No Internet"
                )


                Text(
                        text = "Please turn on Wi-Fi or mobile data.",
                        textAlign = TextAlign.Center
                )
            }
        }
    }

    if (showLoading is ApiState.Loading) {
        Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.6f))
                    .pointerInput(Unit) { // Consume all touch events to block interaction
                        awaitPointerEventScope {
                            while (true) {
                                awaitPointerEvent()
                            }
                        }
                    },
                contentAlignment = Alignment.Center
        ) {
            TripleOrbitLoadingAnimation()
        }
    }

}

@Composable
fun Lottie(modifier: Modifier) {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.ap_health))
    val progress by animateLottieCompositionAsState(
            composition,
            iterations = LottieConstants.IterateForever
    )
    LottieAnimation(
            modifier = modifier
                .height(300.dp)
                .fillMaxWidth(),
            composition = composition,
            progress = { progress },
    )
}

@Composable
fun PasswordTextField(passwordState: TextFieldState) {
    var showPassword by remember { mutableStateOf(false) }
    BasicSecureTextField(
            state = passwordState,
            textObfuscationMode = if (showPassword) {
                TextObfuscationMode.Visible
            } else {
                TextObfuscationMode.Hidden
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(
                        top = 6.dp,
                        start = 20.dp,
                        end = 20.dp
                )
                .border(
                        1.dp,
                        Lavender11,
                        RoundedCornerShape(20.dp)
                ),
            decorator = { innerTextField ->
                Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                ) {
                    Box(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(
                                        start = 16.dp,
                                        end = 48.dp
                                )
                    ) {
                        innerTextField()
                    }
                    Icon(
                            if (showPassword) {
                                Icons.Outlined.Visibility
                            } else {
                                Icons.Filled.VisibilityOff
                            },
                            contentDescription = "Toggle password visibility",
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .requiredSize(50.dp)
                                .padding(16.dp)
                                .clickable { showPassword = !showPassword })
                }
            })
}


@Composable
fun ApHealthPreviewWrapper(content: @Composable () -> Unit) {
    APHealthJetpackComposeTheme {
        SharedTransitionLayout {
            AnimatedVisibility(visible = true) {
                CompositionLocalProvider(
                        LocalSharedTransitionScope provides this@SharedTransitionLayout,
                        LocalNavAnimatedVisibilityScope provides this
                ) {
                    content()
                }
            }
        }
    }
}