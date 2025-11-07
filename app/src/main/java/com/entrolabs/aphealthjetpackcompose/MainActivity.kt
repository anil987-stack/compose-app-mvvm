package com.entrolabs.aphealthjetpackcompose

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.os.SystemClock
import androidx.activity.ComponentActivity
import androidx.activity.compose.PredictiveBackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.rememberSplineBasedDecay
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.entrolabs.aphealthjetpackcompose.dataStore.PreferenceStore
import com.entrolabs.aphealthjetpackcompose.login.LoginActivity
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalSharedTransitionScope
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.navRoutes.MainDestinations
import com.entrolabs.aphealthjetpackcompose.navRoutes.nav.addHomeGraph
import com.entrolabs.aphealthjetpackcompose.navRoutes.nav.composableWithCompositionLocal
import com.entrolabs.aphealthjetpackcompose.navRoutes.nav.rememberApHealthNavController
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose11
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite3
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthImage
import com.entrolabs.aphealthjetpackcompose.uiComponents.AppAlertDialog
import com.entrolabs.aphealthjetpackcompose.uiComponents.rememberApHealthScaffoldState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

private val DrawerWidth = 300.dp

private enum class DrawerState {
    Open,
    Closed
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var dataStore: PreferenceStore

    @OptIn(
            ExperimentalSharedTransitionApi::class,
            ExperimentalMaterial3WindowSizeClassApi::class
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val windowSizeClass = calculateWindowSizeClass(this)
            var isHideSystemBars by remember { mutableStateOf(false) }
            APHealthJetpackComposeTheme {
                val lifecycleOwner = LocalLifecycleOwner.current

                DisposableEffect(lifecycleOwner) {
                    val observer = LifecycleEventObserver { _, event ->
                        isHideSystemBars = event == Lifecycle.Event.ON_RESUME
                    }
                    lifecycleOwner.lifecycle.addObserver(observer)

                    onDispose {
                        lifecycleOwner.lifecycle.removeObserver(observer)
                    }
                }

                if (isHideSystemBars) {
                    HideSystemBarsWhenUsing()
                }
                val apHealthNavController = rememberApHealthNavController()

                SharedTransitionLayout {
                    CompositionLocalProvider(
                            LocalSharedTransitionScope provides this
                    ) {
                        NavHost(
                                navController = apHealthNavController.navController,
                                startDestination = MainDestinations.HOME_ROUTE
                        ) {
                            composableWithCompositionLocal(
                                    route = MainDestinations.HOME_ROUTE,
                            ) { backStackEntry ->
                                MainContent(
                                        windowSizeClass,
                                        dataStore
                                ) {
                                    finishAffinity()
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun MainContent(
        windowSizeClass: WindowSizeClass,
        dataStore: PreferenceStore,
        finishActivity: () -> Unit
) {
    HomeScreenDrawer(
            windowSizeClass,
            dataStore,
            finishActivity
    )
}


@Composable
fun HomeScreenDrawer(
        windowSizeClass: WindowSizeClass,
        dataStore: PreferenceStore,
        finishActivity: () -> Unit
) {
    var show by remember { mutableStateOf(false) }
    val context = LocalContext.current
    Surface(
            modifier = Modifier.fillMaxSize()
    ) {
        var drawerState by remember {
            mutableStateOf(DrawerState.Closed)
        }

        val translationX = remember {
            Animatable(0f)
        }

        val drawerWidth = with(LocalDensity.current) {
            DrawerWidth.toPx()
        }
        translationX.updateBounds(
                0f,
                drawerWidth
        )

        val coroutineScope = rememberCoroutineScope()

        suspend fun closeDrawer(velocity: Float = 0f) {
            translationX.animateTo(
                    targetValue = 0f,
                    initialVelocity = velocity
            )
            drawerState = DrawerState.Closed
        }

        suspend fun openDrawer(velocity: Float = 0f) {
            translationX.animateTo(
                    targetValue = drawerWidth,
                    initialVelocity = velocity
            )
            drawerState = DrawerState.Open
        }

        fun toggleDrawerState() {
            coroutineScope.launch {
                if (drawerState == DrawerState.Open) {
                    closeDrawer()
                } else {
                    openDrawer()
                }
            }
        }

        val velocityTracker = remember {
            VelocityTracker()
        }
        PredictiveBackHandler(drawerState == DrawerState.Open) { progress ->
            try {
                progress.collect { backEvent ->
                    val targetSize = (drawerWidth - (drawerWidth * backEvent.progress))
                    translationX.snapTo(targetSize)
                    velocityTracker.addPosition(
                            SystemClock.uptimeMillis(),
                            Offset(
                                    backEvent.touchX,
                                    backEvent.touchY
                            )
                    )
                }
                closeDrawer(velocityTracker.calculateVelocity().x)
            } catch (e: CancellationException) {
                openDrawer(velocityTracker.calculateVelocity().x)
            }
            velocityTracker.resetTracking()
        }

        HomeScreenDrawerContents {
            show = it
        }

        if (show) {
            AppAlertDialog(
                    onDismissRequest = {
                        show = false
                    },
                    onConfirmation = {
                        coroutineScope.launch {
                            dataStore.clear()
                            finishActivity.invoke()
                            context.startActivity(
                                    Intent(
                                            context,
                                            LoginActivity::class.java
                                    )
                            )
                        }
                    },
                    dialogTitle = stringResource(R.string.are_you_sure),
                    dialogText = stringResource(R.string.do_you_want_to_logout),
                    icon = Icons.AutoMirrored.Outlined.Logout,
                    true
            )
        }

        val draggableState = rememberDraggableState(onDelta = { dragAmount ->
            coroutineScope.launch {
                translationX.snapTo(translationX.value + dragAmount)
            }
        })
        val decay = rememberSplineBasedDecay<Float>()
        ScreenContents(
                drawerState,
                       closeDrawer = { coroutineScope.launch { closeDrawer() } },
                       windowWidthSizeClass = windowSizeClass.widthSizeClass,
                       onDrawerClicked = ::toggleDrawerState,
                       modifier = Modifier.graphicsLayer {
                               this.translationX = translationX.value
                               val scale = lerp(
                                       1f,
                                       0.8f,
                                       translationX.value / drawerWidth
                               )
                               this.scaleX = scale
                               this.scaleY = scale
                               val roundedCorners = lerp(
                                       0f,
                                       32.dp.toPx(),
                                       translationX.value / drawerWidth
                               )
                               this.shape = RoundedCornerShape(roundedCorners)
                               this.clip = true
                               this.shadowElevation = 32f
                           } // This example is showing how to use draggable with custom logic on stop to snap to the edges
                // You can also use `anchoredDraggable()` to set up anchors and not need to worry about more calculations.
                       /*.draggable(
                               draggableState,
                               Orientation.Horizontal,
                               onDragStopped = { velocity ->
                                   val targetOffsetX = decay.calculateTargetValue(
                                           translationX.value,
                                           velocity
                                   )
                                   coroutineScope.launch {
                                       val actualTargetX = if (targetOffsetX > drawerWidth * 0.5) {
                                           drawerWidth
                                       } else {
                                           0f
                                       } // checking if the difference between the target and actual is + or -
                                       val targetDifference = (actualTargetX - targetOffsetX)
                                       val canReachTargetWithDecay = (targetOffsetX > actualTargetX && velocity > 0f && targetDifference > 0f) || (targetOffsetX < actualTargetX && velocity < 0 && targetDifference < 0f)
                                       if (canReachTargetWithDecay) {
                                           translationX.animateDecay(
                                                   initialVelocity = velocity,
                                                   animationSpec = decay
                                           )
                                       } else {
                                           translationX.animateTo(
                                                   actualTargetX,
                                                   initialVelocity = velocity
                                           )
                                       }
                                       drawerState = if (actualTargetX == drawerWidth) {
                                           DrawerState.Open
                                       } else {
                                           DrawerState.Closed
                                       }
                                   }
                               })*/)
    }
}


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
private fun ScreenContents(
        drawerState: DrawerState,
        closeDrawer: () -> Unit,
        windowWidthSizeClass: WindowWidthSizeClass,
        onDrawerClicked: () -> Unit,
        modifier: Modifier = Modifier
) {
    Box(modifier) {
        val scope = rememberCoroutineScope()
        val apHealthNavController = rememberApHealthNavController()
        val apHealthScaffoldState = rememberApHealthScaffoldState()
        val navBackStackEntry by apHealthNavController.navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        val sharedTransitionScope = LocalSharedTransitionScope.current ?: throw IllegalStateException("No SharedElementScope found")
        val animatedVisibilityScope = LocalNavAnimatedVisibilityScope.current ?: throw IllegalStateException("No SharedElementScope found")
        val context = LocalContext.current

        /*ApHealthScaffold(
                bottomBar = {
                    with(animatedVisibilityScope) {
                        with(sharedTransitionScope) {
                            ApHealthBottomBar(
                                    tabs = NavRoutes.entries.toTypedArray(),
                                    currentRoute = currentRoute ?: NavRoutes.HOME.route,
                                    navigateToRoute = apHealthNavController::navigateToBottomBarRoute,
                                    modifier = Modifier
                                        .renderInSharedTransitionScopeOverlay(
                                                zIndexInOverlay = 1f,
                                        )
                                        .animateEnterExit(
                                                enter = fadeIn(nonSpatialExpressiveSpring()) + slideInVertically(
                                                        spatialExpressiveSpring()
                                                ) {
                                                    it
                                                },
                                                exit = fadeOut(nonSpatialExpressiveSpring()) + slideOutVertically(
                                                        spatialExpressiveSpring()
                                                ) {
                                                    it
                                                }
                                        )
                            )
                        }
                    }
                }
        ) { padding->*/
        SharedTransitionLayout(
                modifier = if (drawerState == DrawerState.Open) {
            Modifier.clickable {
                scope.launch {
                    closeDrawer.invoke()
                }
            }
        } else {
            Modifier
        }) {
            NavHost(
                    modifier = Modifier.background(Neutral0),
                    navController = apHealthNavController.navController,
                    startDestination = AnmNavRoutes.HOME.route
            ) {
                addHomeGraph(
                        navController = apHealthNavController.navController,
                        modifier = Modifier,
                        onDrawerClicked,
                        this@SharedTransitionLayout,
                        context
                )
            }
        } //    }
    }
}

@Composable
private fun HomeScreenDrawerContents(
        modifier: Modifier = Modifier,
        showAlert: (Boolean) -> Unit
) {
    Column(
            modifier
                .fillMaxSize()
                .background(
                        brush = Brush.verticalGradient(
                                colors = gradientLite3
                        )
                ),
            verticalArrangement = Arrangement.Center
    ) {
        Column(
                modifier.wrapContentSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ApHealthImage(
                    imageRes = R.drawable.rounded_account_circle_24,
                    elevation = 1.dp,
                    contentDescription = null,
                    modifier = Modifier
                        .size(120.dp)
                        .padding(start = 10.dp)
            )
            Text(
                    text = "Name",
                    modifier = Modifier.padding(
                            top = 10.dp,
                            start = 10.dp
                    ),
                    color = Neutral7,
                    fontSize = 20.sp
            )
            Text(
                    text = "Role",
                    modifier = Modifier.padding(
                            top = 6.dp,
                            start = 10.dp
                    ),
                    color = Neutral7,
                    fontSize = 16.sp
            )

            TextButton(
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(end = 20.dp),
                       onClick = {
                           showAlert.invoke(true)
                       },
                       border = BorderStroke(
                               width = 1.dp,
                               color = Rose11
                       )
            ) {
                Text(
                        "Logout",
                        color = Rose11
                )
            }
        }
    }
}


/**
 * Hides Navigation Bars or Gestures when using this app
 **/
@Composable
fun HideSystemBarsWhenUsing() {
    val context = LocalContext.current
    val activity = context as Activity

    LaunchedEffect(Unit) {
        WindowCompat.setDecorFitsSystemWindows(
                activity.window,
                false
        )

        val controller = WindowInsetsControllerCompat(
                activity.window,
                activity.window.decorView
        )

        controller.hide(WindowInsetsCompat.Type.navigationBars())
        controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    }
}