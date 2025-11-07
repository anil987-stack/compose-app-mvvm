package com.entrolabs.aphealthjetpackcompose.anm.ncdCd.ncdCdMain

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.FamilyRestroom
import androidx.compose.material.icons.outlined.SupervisedUserCircle
import androidx.compose.material.icons.outlined.WifiOff
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.anm.mainItems
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.model.NcdCdCountsResponse
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.network.ApiState
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender8
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral2
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose8
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite5
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthButton
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard
import com.entrolabs.aphealthjetpackcompose.uiComponents.TripleOrbitLoadingAnimation
import com.entrolabs.aphealthjetpackcompose.uiComponents.cardWidthWithPaddingPx
import com.entrolabs.aphealthjetpackcompose.uiComponents.offsetGradientBackground

/**
 * Created by Chakri on 12,June,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

@OptIn(
        ExperimentalMaterial3Api::class,
        ExperimentalSharedTransitionApi::class
)
@Composable
fun NcdCd(
        sharedScope: SharedTransitionScope,
        animatedScope: AnimatedContentScope,
        viewModel: NcdCdMainViewModel = hiltViewModel(),
        onNavigateClick: (AnmNavRoutes) -> Unit,
        onNcdSurveyClick:()-> Unit,
        onBackClick: () -> Unit
) {
    val showLoading by viewModel.loading.collectAsStateWithLifecycle()

        Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = Shadow2,
                                    titleContentColor = Lavender11,
                            ),
                            title = {
                                Text(stringResource(R.string.ncd_cd))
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
            NcdCdScreenContent(
                    sharedScope,
                    animatedScope,
                    viewModel,
                    innerPadding,
                    onNavigateClick,
                    onNcdSurveyClick
            )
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

@OptIn(
        ExperimentalSharedTransitionApi::class,
        ExperimentalMaterial3Api::class
)
@Composable
fun NcdCdScreenContent(
        sharedScope: SharedTransitionScope,
        animatedScope: AnimatedContentScope,
        viewModel: NcdCdMainViewModel,
        innerPadding: PaddingValues,
        onNavigateClick: (AnmNavRoutes) -> Unit,
        onNcdSurveyClick:()-> Unit
) {
    val countData by viewModel.countsData.collectAsStateWithLifecycle()
    Box(
            Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(
                        brush = Brush.verticalGradient(
                                colors = gradientLite5
                        )
                )
    ) {
        with(sharedScope) {
            Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .sharedElement(
                                sharedScope.rememberSharedContentState(key = "element-1"),
                                animatedVisibilityScope = animatedScope
                        )
            ) {
                ApHealthButton(
                        onClick = { onNavigateClick.invoke(AnmNavRoutes.SEARCH_WITH_CITIZEN_ID) },
                        modifier = Modifier.sharedElement(
                                sharedScope.rememberSharedContentState(key = R.string.search_with_citizen_id),
                                animatedVisibilityScope = animatedScope
                        )
                            .padding(all = 15.dp)
                            .align(Alignment.End)
                ) {
                    Text(text = stringResource(R.string.search_with_citizen_id))
                }
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(modifier = Modifier.padding(top = 10.dp)) {
                        Text(
                                modifier = Modifier.weight(1f),
                                text = stringResource(R.string.district_name),
                                color = Lavender9,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                        )

                        Text(
                                text = "District Name",
                                modifier = Modifier
                                    .padding(end = 10.dp)
                                    .weight(1f)
                                    .wrapContentSize(align = Alignment.CenterEnd),
                                color = Neutral7
                        )
                    }
                    HorizontalDivider(color = Neutral2)

                    Row(modifier = Modifier.padding(top = 10.dp)) {
                        Text(
                                modifier = Modifier.weight(1f),
                                text = stringResource(R.string.phc_name),
                                color = Lavender9,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                        )
                        Text(
                                "Phc Name",
                                modifier = Modifier
                                    .padding(end = 10.dp)
                                    .weight(1f)
                                    .wrapContentSize(align = Alignment.CenterEnd),
                                color = Neutral7
                        )
                    }
                    HorizontalDivider(color = Neutral2)

                    Row(modifier = Modifier.padding(top = 10.dp)) {
                        Text(
                                modifier = Modifier.weight(1f),
                                text = stringResource(R.string.sec_code),
                                color = Lavender9,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                        )
                        Text(
                                "Sec Code",
                                modifier = Modifier
                                    .padding(end = 10.dp)
                                    .weight(1f)
                                    .wrapContentSize(align = Alignment.CenterEnd),
                                color = Neutral7
                        )
                    }

                    HorizontalDivider(color = Neutral2)

                    Row(modifier = Modifier.padding(top = 10.dp)) {
                        Text(
                                modifier = Modifier.weight(1f),
                                text = stringResource(R.string.sec_name),
                                color = Lavender9,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                        )
                        Text(
                                "Sec Name",
                                modifier = Modifier
                                    .padding(end = 10.dp)
                                    .weight(1f)
                                    .wrapContentSize(align = Alignment.CenterEnd),
                                color = Neutral7
                        )
                    }
                    HorizontalDivider(color = Neutral2)
                }

                when(countData){
                    is ApiState.Success<*> -> {
                        val data = (countData as ApiState.Success<*>).data as NcdCdCountsResponse

                        ApHealthCard(
                                elevation = 8.dp,
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier
                                    .padding(bottom = 16.dp)
                                    .fillMaxWidth()
                                    .padding(10.dp)
                                    .border(
                                            1.dp,
                                            APHealthJetpackComposeTheme.colors.uiBorder.copy(alpha = 0.12f),
                                            RoundedCornerShape(20.dp)
                                    )

                        )
                        {
                            Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .offsetGradientBackground(
                                                colors = gradient3_2,
                                                width = {
                                                    6 * cardWidthWithPaddingPx
                                                },
                                                offset = {
                                                    val left = 0 * cardWidthWithPaddingPx
                                                    val gradientOffset = left - (0f / 3f)
                                                    gradientOffset
                                                })
                            ) {
                                Column(
                                        modifier = Modifier
                                            .align(Alignment.CenterVertically)
                                            .weight(1f)
                                            .padding(10.dp)
                                ) {
                                    Icon(
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            imageVector = Icons.Outlined.FamilyRestroom,
                                            contentDescription = stringResource(R.string.family_icon),
                                            tint = Lavender11
                                    )

                                    Text(
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            text = stringResource(R.string.household_total),
                                            color = Lavender9,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp
                                    )

                                    Text(
                                            text = data.total_hh?:"0",
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            color = Neutral7
                                    )
                                }

                                Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .padding(10.dp)
                                ) {
                                    Text(
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            text = stringResource(R.string.completed),
                                            color = Neutral7,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp
                                    )

                                    Text(
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            text = data.completed_hh?:"0",
                                            color = Neutral7
                                    )

                                    HorizontalDivider(color = Lavender9)

                                    Text(
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            text = stringResource(R.string.pending),
                                            color = Neutral7,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp
                                    )

                                    Text(
                                            text = data.pending_hh?:"0",
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            color = Neutral7
                                    )
                                }
                            }
                        }

                        ApHealthCard(
                                elevation = 8.dp,
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier
                                    .padding(bottom = 16.dp)
                                    .fillMaxWidth()
                                    .padding(10.dp)
                                    .border(
                                            1.dp,
                                            APHealthJetpackComposeTheme.colors.uiBorder.copy(alpha = 0.12f),
                                            RoundedCornerShape(20.dp)
                                    )

                        )
                        {
                            Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .offsetGradientBackground(
                                                colors = gradient3_1,
                                                width = {
                                                    6 * cardWidthWithPaddingPx
                                                },
                                                offset = {
                                                    val left = 0 * cardWidthWithPaddingPx
                                                    val gradientOffset = left - (0f / 3f)
                                                    gradientOffset
                                                })
                            ) {
                                Column(
                                        modifier = Modifier
                                            .align(Alignment.CenterVertically)
                                            .weight(1f)
                                            .padding(10.dp)
                                ) {
                                    Icon(
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            imageVector = Icons.Outlined.SupervisedUserCircle,
                                            contentDescription = stringResource(R.string.family_icon),
                                            tint = Lavender11
                                    )

                                    Text(
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            text = stringResource(R.string.major_people),
                                            color = Lavender9,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp
                                    )

                                    TextButton(
                                            modifier = Modifier.align(Alignment.CenterHorizontally).sharedElement(
                                                    sharedScope.rememberSharedContentState(key = "18+Count"),
                                                    animatedVisibilityScope = animatedScope
                                            ),
                                            onClick = { onNavigateClick.invoke(AnmNavRoutes.SURVEY_COMPLETED_DETAILS) },
                                            border = BorderStroke(
                                                    1.dp,
                                                    Rose8
                                            )
                                    ) {
                                        Text(
                                                text = data.total_pop?:"0",
                                                color = Lavender9
                                        )
                                    }
                                }

                                Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .padding(10.dp)
                                ) {
                                    Text(
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            text = stringResource(R.string.completed),
                                            color = Neutral7,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp
                                    )

                                    Text(
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            text = data.completed_pop?:"0",
                                            color = Neutral7
                                    )

                                    HorizontalDivider(color = Lavender9)

                                    Text(
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            text = stringResource(R.string.pending),
                                            color = Neutral7,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp
                                    )

                                    Text(
                                            text = data.pending_pop?:"0",
                                            modifier = Modifier.align(Alignment.CenterHorizontally),
                                            color = Neutral7
                                    )
                                }
                            }
                        }
                    }
                    else -> {

                    }
                }

                DropdownFilterChip()
                DropdownFilterChip()

                ApHealthCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                    start = 10.dp,
                                    end = 10.dp,
                                    top = 10.dp
                            )
                ) {
                    Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                                modifier = Modifier.weight(1f),
                                text = "Card",
                                color = Neutral7
                        )
                        Text(
                                modifier = Modifier.weight(1f),
                                text = "38",
                                color = Neutral7
                        )
                        Text(
                                modifier = Modifier.weight(1f),
                                text = "Survey Completed",
                                color = Lavender8
                        )
                    }
                }

                ApHealthCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                    start = 10.dp,
                                    end = 10.dp,
                                    top = 10.dp
                            )
                ) {
                    Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                                modifier = Modifier.weight(1f),
                                text = "Card",
                                color = Neutral7
                        )
                        Text(
                                modifier = Modifier.weight(1f),
                                text = "38",
                                color = Neutral7
                        )
                        Text(
                                modifier = Modifier.weight(1f),
                                text = "Survey Completed",
                                color = Lavender8
                        )
                    }
                }

                ApHealthCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                    start = 10.dp,
                                    end = 10.dp,
                                    top = 10.dp
                            )
                ) {
                    Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                                modifier = Modifier.weight(1f),
                                text = "Card",
                                color = Neutral7
                        )
                        Text(
                                modifier = Modifier.weight(1f),
                                text = "38",
                                color = Neutral7
                        )
                        Text(
                                modifier = Modifier.weight(1f),
                                text = "Survey Completed",
                                color = Lavender8
                        )
                    }
                }

                ApHealthCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                    start = 10.dp,
                                    end = 10.dp,
                                    top = 10.dp
                            )
                ) {
                    Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                                modifier = Modifier.weight(1f),
                                text = "Card",
                                color = Neutral7
                        )
                        Text(
                                modifier = Modifier.weight(1f),
                                text = "38",
                                color = Neutral7
                        )
                        TextButton(
                                modifier = Modifier.weight(1f).sharedElement(
                                        sharedScope.rememberSharedContentState(key = AnmNavRoutes.NCD_CD_SURVEY.route),
                                        animatedVisibilityScope = animatedScope
                                ),
                                onClick = { onNcdSurveyClick.invoke() },
                                border = BorderStroke(
                                        2.dp,
                                        brush = Brush.horizontalGradient(gradient6_1)
                                )
                        ) {
                            Text(
                                    text = "Pending",
                                    color = Rose8
                            )
                        }

                    }
                }

                ApHealthButton(
                        onClick = {},
                        modifier = Modifier
                            .padding(all = 15.dp)
                            .align(Alignment.CenterHorizontally)
                ) {
                    Text(text = stringResource(R.string.add_member))
                }
            }
        }
    }
}


@Composable
fun DropdownFilterChip(modifier: Modifier = Modifier) {
    var isDropdownExpanded by remember { mutableStateOf(false) }
    var selectedChipText by remember { mutableStateOf<String?>(null) }
    val onDismissRequest = { isDropdownExpanded = !isDropdownExpanded }

    Box(modifier) {
        FilterChip(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                selected = selectedChipText != null,
                onClick = { isDropdownExpanded = !isDropdownExpanded },
                label = {
                    Text(
                            if (selectedChipText == null) "Type" else "$selectedChipText",
                            color = Neutral7,
                            modifier = Modifier.padding(15.dp)
                    )
                },
                leadingIcon = {
                    if (selectedChipText != null) Icon(
                            Icons.Default.Check,
                            null
                    )
                },
                trailingIcon = {
                    Icon(
                            Icons.Default.ArrowDropDown,
                            null,
                            tint = Lavender11
                    )
                },
                border = BorderStroke(
                        1.dp,
                        brush = Brush.verticalGradient(
                                colors = gradient6_1
                        )
                )
        )
        DropdownMenu(
                shape = RoundedCornerShape(20.dp),
                expanded = isDropdownExpanded,
                onDismissRequest = onDismissRequest,
                containerColor = Neutral0,
                shadowElevation = 20.dp
        ) {
            mainItems.forEach {
                DropdownMenuItem(
                        text = {
                            Text(
                                    it.itemName,
                                    color = Neutral7
                            )
                        },
                        leadingIcon = {
                            Icon(
                                    Icons.AutoMirrored.Default.DirectionsRun,
                                    null
                            )
                        },
                        onClick = {
                            selectedChipText = it.itemName
                            onDismissRequest.invoke()
                        })
            }
        }
    }
}