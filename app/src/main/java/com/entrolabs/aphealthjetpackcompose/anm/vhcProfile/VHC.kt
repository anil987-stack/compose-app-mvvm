package com.entrolabs.aphealthjetpackcompose.anm.vhcProfile

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabPosition
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.anm.vhcProfile.viewPager.NcdCdVhc
import com.entrolabs.aphealthjetpackcompose.anm.vhcProfile.viewPager.RbskVch
import com.entrolabs.aphealthjetpackcompose.anm.vhcProfile.viewPager.RchVhc
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender2
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender6
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Teal2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite6
import com.entrolabs.aphealthjetpackcompose.uiComponents.FancyAnimatedIndicator
import kotlinx.coroutines.launch

/**
 * Created by Chakri on 03,July,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

@OptIn(ExperimentalSharedTransitionApi::class,
       ExperimentalMaterial3Api::class
)
@Composable
fun VHC(sharedScope: SharedTransitionScope,
        animatedScope: AnimatedContentScope,
        onNavigateClick: (AnmNavRoutes) -> Unit,
        onBackClick: () -> Unit
) {
    Scaffold(modifier = Modifier,
                 topBar = {
                     CenterAlignedTopAppBar(
                             colors = TopAppBarDefaults.topAppBarColors(
                                     containerColor = Teal2,
                                     titleContentColor = Lavender11,
                             ),
                             title = {
                                 Text(stringResource(R.string.vhc_profile))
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
            VHCProfile(sharedScope,animatedScope,innerPadding)
        }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun VHCProfile(sharedScope: SharedTransitionScope,
               animatedScope: AnimatedContentScope,paddings: PaddingValues
){
    with(sharedScope){
        Box(modifier = Modifier.fillMaxSize().padding(paddings)
            .background(
                    brush = Brush.verticalGradient(
                            colors = gradientLite6
                    )
            ).sharedElement(
                sharedScope.rememberSharedContentState(key = "element-9"),
                animatedVisibilityScope = animatedScope
        )){
            FancyIndicatorContainerTabs(sharedScope,animatedScope)
        }
    }
}


@OptIn(
        ExperimentalFoundationApi::class,
        ExperimentalMaterial3Api::class,
        ExperimentalSharedTransitionApi::class
)
@Composable
fun FancyIndicatorContainerTabs(sharedScope: SharedTransitionScope,
                                animatedScope: AnimatedContentScope,) {
    val scope = rememberCoroutineScope()
    val pagerState = rememberPagerState(pageCount = {
        3
    })

    var ncdcdPosition by remember { mutableIntStateOf(0) }

    val titles = listOf(
            "NCDCD",
            "RCH",
            "RBSK"
    )

    val indicator = @Composable { tabPositions: List<TabPosition> ->
        FancyAnimatedIndicator(
                tabPositions = tabPositions,
                selectedTabIndex = ncdcdPosition,
                Lavender9
        )
    }

    val scrollState = rememberScrollState()
    val scaffoldState = rememberBottomSheetScaffoldState()


    Column{
        TabRow(
                containerColor = Teal2,
                selectedTabIndex = ncdcdPosition,
                indicator = indicator
        ) {
            titles.forEachIndexed { index, title ->
                Tab(
                        selected = ncdcdPosition == index,
                        onClick = {
                            ncdcdPosition = index
                            scope.launch {
                                pagerState.scrollToPage(index)
                            }
                        },
                        text = {
                            Text(
                                    title,
                                    style = TextStyle(
                                            color = Color.White,
                                            fontWeight = FontWeight.SemiBold,
                                            textAlign = TextAlign.Center,
                                    )
                            )
                        })
            }
        }

        when (ncdcdPosition) {
            0->NcdCdVhc(sharedScope,animatedScope)
            1-> RchVhc()
            2-> RbskVch()
        }
    }
}
