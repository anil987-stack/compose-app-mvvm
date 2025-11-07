package com.entrolabs.aphealthjetpackcompose.anm.rbsk.ui

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.animateDp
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material.icons.outlined.ChildCare
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.anm.ListData

import com.entrolabs.aphealthjetpackcompose.anm.rbsk.RbskList
import com.entrolabs.aphealthjetpackcompose.anm.rbsk.rbsk2ndlevelofitems
import com.entrolabs.aphealthjetpackcompose.anm.rbsk.rbsk3rdlevelofitems
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalSharedTransitionScope
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender5
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose3
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow0
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_1
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthButton
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard
import com.entrolabs.aphealthjetpackcompose.uiComponents.cardWidthWithPaddingPx
import com.entrolabs.aphealthjetpackcompose.uiComponents.offsetGradientBackground


@OptIn(ExperimentalMaterial3Api::class, ExperimentalSharedTransitionApi::class)
@Composable
fun Rbsk(
    sharedScope: SharedTransitionScope,
    modifier: Modifier = Modifier,
    animatedScope: AnimatedContentScope,
    onBackrbskClick: () -> Unit,
    onNavigationClick:(AnmNavRoutes)->Unit,
    onDrawerClicked: () -> Unit = {}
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
                        stringResource(R.string.child_health_screening),
                        style = TextStyle(fontSize = 18.sp)
                    )
                },
                navigationIcon = {
                    Icon(
                        modifier = Modifier.clickable {
                            onBackrbskClick()
                        },
                        imageVector = Icons.Outlined.ArrowBackIosNew,
                        contentDescription = stringResource(R.string.back_click_icon),
                        tint = Lavender11
                    )
                }
            )
        }
    ) { innerPadding ->
        RbskScreen(sharedScope,animatedScope,innerPadding, rbsk2ndlevelofitems,onNavigationClick)
    }
}


@OptIn(ExperimentalSharedTransitionApi::class, ExperimentalMaterial3Api::class)
@Composable
fun RbskScreen(
    sharedScope: SharedTransitionScope,
    animatedScope: AnimatedContentScope,
    innerPadding: PaddingValues,
    rbskList: List<RbskList>,
    onNavigationClick:(AnmNavRoutes)->Unit,
) {
    val selectedItem = remember { mutableStateOf<RbskList?>(null) }
    val selectedChild = remember { mutableStateOf<RbskList?>(null) }
    val showSheet = remember { mutableStateOf(false) }
    var showBottomSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val sharedTransitionScope = LocalSharedTransitionScope.current ?: return
    val animatedVisibilityScope = LocalNavAnimatedVisibilityScope.current ?: return

    val roundedCornerAnimation by animatedVisibilityScope.transition.animateDp(label = "rounded corner") {
        when (it) {
            EnterExitState.PreEnter -> 0.dp
            else -> 20.dp
        }
    }

    with(sharedScope){
        Column(
            Modifier
                .padding(innerPadding).sharedElement(sharedScope.rememberSharedContentState(key = "element-101"),
                    animatedVisibilityScope = animatedScope)
                .fillMaxSize()
                .background(Neutral0)
        ) {
            // Header Card
            ApHealthCard(
                elevation = 8.dp,
                shape = RoundedCornerShape(roundedCornerAnimation),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .border(
                        1.dp,
                        APHealthJetpackComposeTheme.colors.uiBorder.copy(alpha = 0.12f),
                        RoundedCornerShape(roundedCornerAnimation)
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .offsetGradientBackground(
                            colors = gradient3_1,
                            width = { 6 * cardWidthWithPaddingPx },
                            offset = { 0f }
                        )
                ) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.CenterVertically)
                            .weight(1f)
                            .padding(10.dp)
                    ) {
                        Icon(
                            modifier = Modifier.align(Alignment.CenterHorizontally),
                            imageVector = Icons.Outlined.ChildCare,
                            contentDescription = "Family Icon",
                            tint = Lavender11
                        )
                        Text("Total AWC", Modifier.align(Alignment.CenterHorizontally), color = Lavender9, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("1248", Modifier.align(Alignment.CenterHorizontally), color = Neutral7)
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(10.dp)
                    ) {
                        Text("Total", Modifier.align(Alignment.CenterHorizontally), fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Neutral7)
                        Text("1248", Modifier.align(Alignment.CenterHorizontally), color = Neutral7)
                        HorizontalDivider(color = Lavender9)
                        Text("Screened", Modifier.align(Alignment.CenterHorizontally), fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Neutral7)
                        Text("1248", Modifier.align(Alignment.CenterHorizontally), color = Neutral7)
                        HorizontalDivider(color = Lavender9)
                        Text("Pending", Modifier.align(Alignment.CenterHorizontally), fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Neutral7)
                        Text("1248", Modifier.align(Alignment.CenterHorizontally), color = Neutral7)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            /*  ListItems(list = rbskList) { childItem ->
                  selectedChild.value = childItem
                  showSheet.value = true
              }*/

            ListItems(rbskList, onNavigationClick = onNavigationClick) /*{ clickedItem ->
            selectedItem.value = clickedItem
        }*/

            /*selectedItem.value?.innerList?.let { innerList ->

                ListItems(innerList) { childItem ->
                    selectedChild.value = childItem
                    showSheet.value = true
                }
            }*/

            /*if (showSheet.value && selectedChild.value != null) {
                Dialog(
                    onDismissRequest = { showSheet.value = false }
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                            .background(Color.White, shape = RoundedCornerShape(16.dp))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Personal Info",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            RbskCard(item = selectedChild.value!!) {
                                showSheet.value = false
                                onBackrbskClick(it)
                            }
                        }
                    }
                }
            }
    */

        }
    }
}



@Composable
fun ListItems(
    list: List<RbskList>,
    onNavigationClick:(AnmNavRoutes)->Unit
) {
    LazyColumn(
        modifier = Modifier
            .wrapContentSize()
            .padding(horizontal = 12.dp)
    ) {
        items(list) { item ->
            RbskCard(item = item, onNavigationClick = onNavigationClick)
        }
    }
}

@Composable
fun RbskCard(item: RbskList, onNavigationClick: (AnmNavRoutes) -> Unit) {


        ApHealthCard(
        shape = RoundedCornerShape(16.dp),
        elevation = 4.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
            .border(
                1.dp,
                Lavender5,
                RoundedCornerShape(16.dp)
            )

    ) {
        Column {
            Column(modifier = Modifier.padding(10.dp)) {
                if (item.secretraitname.isNotBlank()) {
                    LabelValueRow("Secretariat Name", item.secretraitname)
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = Color.Gray.copy(alpha = 0.3f)
                    )
                    LabelValueRow("Secretariat Code", item.SecCode.toString())
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = Color.Gray.copy(alpha = 0.3f)
                    )
                    LabelValueRow("Anganwadi Name", item.AnganawadiName)
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = Color.Gray.copy(alpha = 0.3f)
                    )
                    LabelValueRow("Anganwadi Code", item.AnganawadiCode.toString())
                } else {

                    LabelValueRow("Name", item.Name)
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = Color.Gray.copy(alpha = 0.3f)
                    )
                    LabelValueRow("Age", item.Age.toString())
                    LabelValueRow("Gender", if (item.Gender == 0) "Male" else "Female")
                    LabelValueRow("Mobile", item.MobileNumber.toString())
                }
                Spacer(modifier = Modifier.height(12.dp))

                ApHealthButton(
                    onClick = { onNavigationClick(AnmNavRoutes.AWC_STUDENT_DETAILS) },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text(text = "View", color = Color.White)
                }

            }
        }
    }
}


@Composable
fun LabelValueRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            modifier = Modifier.weight(1f),
            text = label,
            color = Color(0xFF0D47A1),
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp

        )
        Text(
            modifier = Modifier.weight(1f),
            text = value,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}

