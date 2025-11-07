package com.entrolabs.aphealthjetpackcompose.anm.rbsk.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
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
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material.icons.outlined.ChildCare
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.anm.rbsk.RbskList
import com.entrolabs.aphealthjetpackcompose.anm.rbsk.RbskViewModel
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
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite3
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite4
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite5
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthButton
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard
import com.entrolabs.aphealthjetpackcompose.uiComponents.cardWidthWithPaddingPx
import com.entrolabs.aphealthjetpackcompose.uiComponents.offsetGradientBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AWCStudentDetails(
    onNavigationClick: (AnmNavRoutes) -> Unit,
    onBackrbskClick: () -> Unit
) {
    var showSearchBar by remember { mutableStateOf(false) }
    var searchText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Shadow2,
                    titleContentColor = Lavender11,
                ),
                title = {
                    Text(
                        "AWC Student Details",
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
                },
                actions = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Lavender11,
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .clickable {
                                showSearchBar = !showSearchBar
                            }
                    )
                }
            )
        }
    ) { innerPadding ->

        Column(modifier = Modifier.padding(innerPadding).background(
            color = Shadow2
        )) {


            AnimatedVisibility(
                visible = showSearchBar,
                enter = slideInHorizontally(initialOffsetX = { it }), // Slide in from right
                exit = slideOutHorizontally(targetOffsetX = { it })   // Optional: slide out to right
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = searchText,
                            onValueChange = { searchText = it },
                            modifier = Modifier
                                .weight(1f)
                                .background(Color.White, shape = RoundedCornerShape(8.dp)),
                            textStyle = TextStyle(color = Lavender9),
                            placeholder = { Text("Search by name"
                                , color = Lavender9) },
                            singleLine = true,
                          /*  colors = TextFieldDefaults.textFieldColors(
                                containerColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent
                            )*/
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        ApHealthButton(
                            onClick = {
                                // Handle search
                            }
                        ) {
                            Text("Search", color = Color.White)
                        }
                    }
                }
            }

            AWCScreenContent(
                innerPadding = PaddingValues(0.dp),
                rbskList = rbsk3rdlevelofitems,
                onNavigationClick = onNavigationClick
            )
        }
    }
}


    @OptIn(ExperimentalSharedTransitionApi::class, ExperimentalMaterial3Api::class)
    @Composable
    fun AWCScreenContent(
        innerPadding: PaddingValues,
        rbskList: List<RbskList>,
        onNavigationClick:(AnmNavRoutes)->Unit,
    ) {
            val sharedTransitionScope = LocalSharedTransitionScope.current ?: return
            val animatedVisibilityScope = LocalNavAnimatedVisibilityScope.current ?: return


            val roundedCornerAnimation by animatedVisibilityScope.transition.animateDp(label = "rounded corner") {
                when (it) {
                    EnterExitState.PreEnter -> 0.dp
                    else -> 20.dp
                }
            }

            Column(
                Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .background(Neutral0)
            ) {

                AWCList(rbskList, onNavigationClick = onNavigationClick)

            }
        }

@Composable
fun AWCList(
    list: List<RbskList>,
    onNavigationClick:(AnmNavRoutes)->Unit
) {
    Box(
        Modifier

            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = gradientLite5
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier
                .wrapContentSize()
                .padding(horizontal = 12.dp)
        ) {
            items(list) { item ->
                AWCCard(item = item, onNavigationClick = onNavigationClick)
            }
        }
    }
}
@Composable
fun AWCCard(item: RbskList, onNavigationClick: (AnmNavRoutes) -> Unit) {
    val sharedViewModel: RbskViewModel = viewModel()


    ApHealthCard(
        shape = RoundedCornerShape(16.dp),
        elevation = 4.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            /*.border(
                1.dp,
                Lavender5,
                RoundedCornerShape(16.dp)
            )*/


    ) {
        Column(modifier = Modifier.padding(0.dp)
            .border(
                1.dp,
                Lavender5,
                RoundedCornerShape(16.dp)
            )) {
            Column(modifier = Modifier.padding(10.dp)
                ) {
                AWCRow("Name", item.Name)
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = Color.Gray.copy(alpha = 0.3f)
                    )
                AWCRow("Age", item.Age.toString())
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 4.dp),
                    color = Color.Gray.copy(alpha = 0.3f)
                )
                AWCRow("Gender", if (item.Gender == 0) "Male" else "Female")
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 4.dp),
                    color = Color.Gray.copy(alpha = 0.3f)
                )
                AWCRow("Mobile", item.MobileNumber.toString())

                Spacer(modifier = Modifier.height(12.dp))

                ApHealthButton(
                    onClick = {  sharedViewModel.setSelectedStudent(item)
                        onNavigationClick(AnmNavRoutes.AWC_STUDENT_Form) },

                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text(text = "View", color = Color.White)
                }

            }
        }
    }
}


@Composable
fun AWCRow(label: String, value: String) {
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SchoolScreeningScreen() {
    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color.White)
    ) {
        TopAppBar(
            title = { Text("School Screening", color = Color.White) },
            navigationIcon = {
                IconButton(onClick = {  }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
            },
            //  colors = TopAppBarDefaults.smallTopAppBarColors(containerColor = Color(0xFFFF9800)) // orange
        )

        Spacer(modifier = Modifier.height(16.dp))

        ApHealthCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(12.dp),
            // elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFF3E0))
                    .padding(16.dp)
            ) {
                Row {
                    Text(
                        text = "School Name",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0D47A1)
                    )
                    Text(text = " : MPPS\nGUDIPALLIPADUHW")
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Select Class",
            modifier = Modifier.padding(horizontal = 16.dp),
            fontWeight = FontWeight.SemiBold
        )

        var expanded by remember { mutableStateOf(false) }
        var selectedClass by remember { mutableStateOf("Select Class") }

        Box(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .fillMaxWidth()
                .border(1.dp, Color.Gray, shape = RoundedCornerShape(8.dp))
                .clickable { expanded = true }
                .padding(12.dp)
        ) {
            Text(text = selectedClass, color = if (selectedClass == "Select Class") Color.Gray else Color.Black)
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                listOf("Class 1", "Class 2", "Class 3").forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            selectedClass = it
                            expanded = false
                        }
                    )
                }
            }
        }

        Text(
            text = "Search By Child id",
            modifier = Modifier.padding(start = 16.dp, top = 16.dp),
            fontWeight = FontWeight.SemiBold
        )

        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Enter Child id") },
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp),
                shape = RoundedCornerShape(8.dp),
                //      colors = TextFieldDefaults.textFieldColors(containerColor = Color.White)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800)) // orange
            ) {
                Text("SEARCH", color = Color.White)
            }
        }
    }
}


