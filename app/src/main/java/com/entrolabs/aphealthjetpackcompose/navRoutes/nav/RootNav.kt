package com.entrolabs.aphealthjetpackcompose.navRoutes.nav

import PromotionVideoScreen
import android.content.Context
import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDeepLink
import androidx.navigation.NavDestination
import androidx.navigation.NavGraph
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.anm.main.ui.Home
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.customNavRoutes.SurveyRoute
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.model.SampleDataTransferClass
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.ncdCdMain.NcdCd
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.ui.SearchWithCitizenId
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.ui.Survey
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.ui.SurveyCompletedDetails
import com.entrolabs.aphealthjetpackcompose.anm.rbsk.RbskViewModel
import com.entrolabs.aphealthjetpackcompose.anm.rbsk.ui.AWCStudentDetails
import com.entrolabs.aphealthjetpackcompose.anm.rbsk.ui.AWCStudentForm
import com.entrolabs.aphealthjetpackcompose.anm.rbsk.ui.Rbsk
import com.entrolabs.aphealthjetpackcompose.anm.rch.ui.AdolescentSchoolEduScreen
import com.entrolabs.aphealthjetpackcompose.anm.rch.ui.AdultFemaleScreeningScreen
import com.entrolabs.aphealthjetpackcompose.anm.rch.ui.ChildDeathScreen
import com.entrolabs.aphealthjetpackcompose.anm.rch.ui.FCMFollowUpTestScreen
import com.entrolabs.aphealthjetpackcompose.anm.rch.ui.GrowthMonitoringScreen
import com.entrolabs.aphealthjetpackcompose.anm.rch.ui.HBYCCountScreen
import com.entrolabs.aphealthjetpackcompose.anm.rch.ui.HBYCDetailsScreen
import com.entrolabs.aphealthjetpackcompose.anm.rch.ui.HBYCListScreen
import com.entrolabs.aphealthjetpackcompose.anm.rch.ui.HighRiskPregnantWomanScreen
import com.entrolabs.aphealthjetpackcompose.anm.rch.ui.LactatingWomanScreen
import com.entrolabs.aphealthjetpackcompose.anm.rch.ui.PWChildrenMissedTrackingScreen
import com.entrolabs.aphealthjetpackcompose.anm.rch.ui.PregnantWomanScreen
import com.entrolabs.aphealthjetpackcompose.anm.vhcProfile.VHC
import com.entrolabs.aphealthjetpackcompose.backup.CHO
import com.entrolabs.aphealthjetpackcompose.backup.EAsha
import com.entrolabs.aphealthjetpackcompose.backup.FDP
import com.entrolabs.aphealthjetpackcompose.backup.MO
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.login.ui.nonSpatialExpressiveSpring
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.navRoutes.CustomNavType
import com.entrolabs.aphealthjetpackcompose.network.ApiConstants
import com.entrolabs.aphealthjetpackcompose.underDevelopment.UnderDevelopment
import kotlin.reflect.typeOf

/**
 * Created by Chakri on 21,May,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */
/**
 * Remembers and creates an instance of [ApHealthNavController]
 */
@Composable
fun rememberApHealthNavController(
        navController: NavHostController = rememberNavController()
): ApHealthNavController = remember(navController) {
    ApHealthNavController(navController)
}

/**
 * Responsible for holding UI Navigation logic.
 */
@Stable
class ApHealthNavController(
        val navController: NavHostController,
) {

    // ----------------------------------------------------------
    // Navigation state source of truth
    // ----------------------------------------------------------

    fun upPress() {
        navController.navigateUp()
    }

    fun navigateToBottomBarRoute(route: String) {
        if (route != navController.currentDestination?.route) {
            navController.navigate(route) {
                launchSingleTop = true
                restoreState = true // Pop up backstack to the first destination and save state. This makes going back
                // to the start destination when pressing back in any other bottom tab.
                popUpTo(findStartDestination(navController.graph).id) {
                    saveState = true
                }
            }
        }
    }

    fun navigateToSnackDetail(
            snackId: Long,
            origin: String,
            from: NavBackStackEntry
    ) { // In order to discard duplicated navigation events, we check the Lifecycle
        if (from.lifecycleIsResumed()) {
            navController.navigate("${"MainDestinations.SNACK_DETAIL_ROUTE"}/$snackId?origin=$origin")
        }
    }
}

/**
 * If the lifecycle is not resumed it means this NavBackStackEntry already processed a nav event.
 *
 * This is used to de-duplicate navigation events.
 */
private fun NavBackStackEntry.lifecycleIsResumed() = this.lifecycle.currentState == Lifecycle.State.RESUMED

private val NavGraph.startDestination: NavDestination?
    get() = findNode(startDestinationId)

/**
 * Copied from similar function in NavigationUI.kt
 *
 * https://cs.android.com/androidx/platform/frameworks/support/+/androidx-main:navigation/navigation-ui/src/main/java/androidx/navigation/ui/NavigationUI.kt
 */
private tailrec fun findStartDestination(graph: NavDestination): NavDestination {
    return if (graph is NavGraph) findStartDestination(graph.startDestination!!) else graph
}


fun NavGraphBuilder.composableWithCompositionLocal(
        route: String,
        arguments: List<NamedNavArgument> = emptyList(),
        deepLinks: List<NavDeepLink> = emptyList(),
        enterTransition: (@JvmSuppressWildcards AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition?)? = {
            fadeIn(nonSpatialExpressiveSpring())
        },
        exitTransition: (@JvmSuppressWildcards AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition?)? = {
            fadeOut(nonSpatialExpressiveSpring())
        },
        popEnterTransition: (@JvmSuppressWildcards AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition?)? = enterTransition,
        popExitTransition: (@JvmSuppressWildcards AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition?)? = exitTransition,
        content: @Composable AnimatedContentScope.(NavBackStackEntry) -> Unit
) {
    composable(
            route,
            arguments,
            deepLinks,
            enterTransition,
            exitTransition,
            popEnterTransition,
            popExitTransition
    ) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            content(it)
        }
    }
}


@OptIn(ExperimentalSharedTransitionApi::class)
fun NavGraphBuilder.addHomeGraph(
        navController: NavHostController,
        modifier: Modifier = Modifier,
        onDrawerClicked: () -> Unit,
        sharedScope: SharedTransitionScope,
        context: Context
) {
    composable(AnmNavRoutes.HOME.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            if (ApiConstants.appName == context.getString(R.string.e_asha)) {
                EAsha(
                        modifier,
                        sharedScope,
                        this@composable,
                        onItemClick = { item ->

                        }) { onDrawerClicked.invoke() }
            } else if (ApiConstants.appName == context.getString(R.string.anm)) {
                Home(
                        modifier,
                        sharedScope,
                        this@composable,
                        onItemClick = { item ->
                            navController.navigate(item.navRoot.route)
                        }) {
                    onDrawerClicked.invoke()
                }
            } else if (ApiConstants.appName == context.getString(R.string.cho)) {
                CHO(
                        modifier,
                        sharedScope,
                        this@composable,
                        onItemClick = { item ->

                        }) { onDrawerClicked.invoke() }
            } else if (ApiConstants.appName == context.getString(R.string.mo)) {
                MO(
                        modifier,
                        sharedScope,
                        this@composable,
                        onItemClick = { item ->

                        }) { onDrawerClicked.invoke() }
            } else if (ApiConstants.appName == context.getString(R.string.fdp)) {
                FDP(
                        modifier,
                        sharedScope,
                        this@composable,
                        onItemClick = { item ->

                        }) { onDrawerClicked.invoke() }
            }
        }
    }
    composable(AnmNavRoutes.ABHA_GENERATION.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            UnderDevelopment {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.NOTICES.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            UnderDevelopment {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.NLEP_AP.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            UnderDevelopment {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.RCH.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            UnderDevelopment {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.SANITATION.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            UnderDevelopment {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.HBA_1C_SAMPLE_COLLECTION.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            UnderDevelopment {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.DR_NTR_VAIDYA_SEVA.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            UnderDevelopment {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.VHC_PROFILE.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            VHC(sharedScope,this@composable, onNavigateClick = {

            }) {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.PROFILE.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            UnderDevelopment {
                navController.popBackStack()
            }
        }
    }


    addNcdCdGraph(
            navController,
            modifier,
            onDrawerClicked,
            sharedScope
    )

    addRbskGraph(
            navController,
            modifier,
            onDrawerClicked,
            sharedScope
    )

    addRchGraph(
            navController,
            modifier,
            onDrawerClicked,
            sharedScope
    )
}

@OptIn(ExperimentalSharedTransitionApi::class)
fun NavGraphBuilder.addRchGraph(
        navController: NavHostController,
        modifier: Modifier = Modifier,
        onDrawerClicked: () -> Unit,
        sharedScope: SharedTransitionScope
) {
    composable(AnmNavRoutes.PREGNANT_WOMAN.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            PregnantWomanScreen {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.LACTATING_WOMAN.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            LactatingWomanScreen {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.PW_CHILDREN_MISSED_TRACKING.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            PWChildrenMissedTrackingScreen {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.HIGH_RISK_PREGNANT_WOMAN.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            HighRiskPregnantWomanScreen {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.PROMOTION_VIDEO.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            PromotionVideoScreen {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.FCM_FOLLOW_UP_TEST.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            FCMFollowUpTestScreen {
                navController.popBackStack()
            }
        }
    }

    composable(AnmNavRoutes.HBYC.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            HBYCCountScreen(navController) {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.HBYC_LIST.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            HBYCListScreen(navController) {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.HBYC_DETAILS.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            HBYCDetailsScreen(navController) {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.CHILD_DEATH.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            ChildDeathScreen(navController) {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.ADOLOSCENT_FDP.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            AdolescentSchoolEduScreen(navController) {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.ADULT_FEMALE_SCREENING.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {

            AdultFemaleScreeningScreen {
                navController.popBackStack()
            }

        }
    }
    composable(AnmNavRoutes.GROWTH_MONITORING.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {

            GrowthMonitoringScreen {
                navController.popBackStack()
            }
        }
    }

}


@OptIn(ExperimentalSharedTransitionApi::class)
fun NavGraphBuilder.addRbskGraph(
        navController: NavHostController,
        modifier: Modifier = Modifier,
        onDrawerClicked: () -> Unit,
        sharedScope: SharedTransitionScope
) {
    composable(AnmNavRoutes.AWC_STUDENT_DETAILS.route) {
        var sharedViewModel: RbskViewModel = viewModel()
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            AWCStudentDetails(onNavigationClick = {
                navController.navigate(it.route)
                sharedViewModel = sharedViewModel

            }) {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.AWC_SCREENING.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            Rbsk(    sharedScope,
                     modifier,
                     this@composable,
                    onNavigationClick = {
                        navController.navigate(it.route)
                    },
                    onBackrbskClick = {
                        navController.popBackStack()

                    })
        }
    }
    composable(AnmNavRoutes.AWC_STUDENT_Form.route) {
        var sharedViewModel: RbskViewModel = viewModel()
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            AWCStudentForm(
                    onNavigationClick = {
                        navController.navigate(it.route)
                        sharedViewModel = sharedViewModel

                    },
                    sharedViewModel = sharedViewModel,
                    modifier = Modifier,
                    onBackrbskClick = {
                        navController.popBackStack()

                    })
        }
    }

    composable(AnmNavRoutes.SCHOOL_SCREENING.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            Rbsk(   sharedScope,
                    modifier,
                   this@composable,
                    onNavigationClick = {

                    },
                    onBackrbskClick = {
                        navController.popBackStack()

                    })
        }
    }
}


@OptIn(ExperimentalSharedTransitionApi::class)
fun NavGraphBuilder.addNcdCdGraph(
        navController: NavHostController,
        modifier: Modifier = Modifier,
        onDrawerClicked: () -> Unit,
        sharedScope: SharedTransitionScope
) {
    composable(AnmNavRoutes.NCD_CD.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            NcdCd(
                    sharedScope,
                    this@composable,
                    onNavigateClick = {
                        navController.navigate(
                                it.route
                        )
                    },
                    onNcdSurveyClick = {
                        val data = SampleDataTransferClass(
                                id = "1",
                                name = "Survey"
                        )
                        val route = SurveyRoute(data)
                        navController.navigate(
                                route
                        )
                    }) {
                navController.popBackStack()
            }
        }
    }

    composable(AnmNavRoutes.SEARCH_WITH_CITIZEN_ID.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            SearchWithCitizenId(
                    sharedScope,
                    this
            ) {
                navController.popBackStack()
            }
        }
    }
    composable(AnmNavRoutes.SURVEY_COMPLETED_DETAILS.route) {
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            SurveyCompletedDetails(
                    sharedScope,
                    this,
                    onNavigateClick = {

                    }) {
                navController.popBackStack()
            }
        }
    }

    composable<SurveyRoute>(typeMap = mapOf(typeOf<SampleDataTransferClass>() to CustomNavType.SampleDataType)) {
        val arguments = it.toRoute<SurveyRoute>()
        arguments.sampleDataTransferClass.id
        arguments.sampleDataTransferClass.name
        CompositionLocalProvider(
                LocalNavAnimatedVisibilityScope provides this@composable
        ) {
            Survey(
                    sharedScope,
                    this,

                    onNavigateClick = {

                    }) {
                navController.popBackStack()
            }
        }
    }
}


