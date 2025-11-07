package com.entrolabs.aphealthjetpackcompose.anm.rbsk.ui

import android.util.Log
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.ExperimentalSharedTransitionApi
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material.icons.outlined.AssignmentTurnedIn
import androidx.compose.material.icons.outlined.ChildCare
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.anm.rbsk.RbskList
import com.entrolabs.aphealthjetpackcompose.anm.rbsk.RbskViewModel
import com.entrolabs.aphealthjetpackcompose.anm.rbsk.rbsk3rdlevelofitems
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalSharedTransitionScope
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender5
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose1
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose2
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose3
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow0
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite3
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite5
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthButton
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard
import com.entrolabs.aphealthjetpackcompose.uiComponents.cardWidthWithPaddingPx
import com.entrolabs.aphealthjetpackcompose.uiComponents.offsetGradientBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AWCStudentForm(
    modifier: Modifier = Modifier,
    onNavigationClick:(AnmNavRoutes)->Unit,
    onBackrbskClick: () -> Unit,
    sharedViewModel: RbskViewModel
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Rose2,
                    titleContentColor = Lavender11,
                ),
                title = {
                    Text(
                        "AWC Student Form",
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

        AWCStudentformContent(innerPadding,onNavigationClick,sharedViewModel)
    }
}
@OptIn(ExperimentalSharedTransitionApi::class, ExperimentalMaterial3Api::class)
@Composable
fun AWCStudentformContent(
    innerPadding: PaddingValues,
    onNavigationClick:(AnmNavRoutes)->Unit,
    sharedViewModel: RbskViewModel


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

    Column(
        Modifier
            .padding(innerPadding)
            .fillMaxSize()

            .background(
                brush = Brush.verticalGradient(
                    colors = gradientLite3
                )
            )
    ) {

        AWCScreeningFormScreen(onNavigationClick = onNavigationClick,sharedViewModel)
    }
}
@Composable
fun AWCStudentCard(onNavigationClick: (AnmNavRoutes) -> Unit,
                   sharedViewModel: RbskViewModel = viewModel()) {
    val student by sharedViewModel.selectedStudent.collectAsState()
    LaunchedEffect(student) {
        student?.let {
            Log.d("AWC_FORM", "Received Student: Name=${it.Name}, Age=${it.Age}, Gender=${it.Gender}")
        } ?: Log.d("AWC_FORM", "No student received!")
    }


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
            .offsetGradientBackground(
                colors = gradient3_1,
                width = { 6 * cardWidthWithPaddingPx },
                offset = { 0f }
            )) {
            Column(modifier = Modifier.padding(10.dp)
            ) {
                student?.let {
                    AWCRow("Name", student!!.Name)
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = Color.Gray.copy(alpha = 0.3f)
                    )
                    AWCRow("Age", student!!.Age.toString())
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = Color.Gray.copy(alpha = 0.3f)
                    )
                    AWCRow("Gender", if (student!!.Gender == 0) "Male" else "Female")
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = Color.Gray.copy(alpha = 0.3f)
                    )
                    AWCRow("Mobile", student!!.MobileNumber.toString())

                    Spacer(modifier = Modifier.height(12.dp))

                    ApHealthButton(
                        onClick = { onNavigationClick(AnmNavRoutes.AWC_STUDENT_Form) },
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text(text = "View", color = Color.White)
                    }

                }
            }
        }
    }
}
@Composable
fun AWCScreeningFormScreen(onNavigationClick: (AnmNavRoutes) -> Unit,
                           sharedViewModel: RbskViewModel = viewModel()) {
    val scrollState = rememberScrollState()
    val visionLeft = remember { mutableStateOf("") }
    val visionRight = remember { mutableStateOf("") }
    val healthStatus = remember { mutableStateOf("Present") }
    val selectedCondition = remember { mutableStateOf("") }

    val selectedCard = remember { mutableStateOf(false) }

    val yesNoOptions = listOf("Yes", "No")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        HeaderSection()

        Spacer(Modifier.height(16.dp))
        ApHealthCard(
            elevation = 8.dp,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 10.dp, end = 10.dp, top = 10.dp)
                .border(
                    1.dp,
                    Lavender9,
                    RoundedCornerShape(16.dp)
                )
        ) {
            Row(
                modifier = Modifier.padding(5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    modifier = Modifier
                        .size(35.dp)
                        .weight(0.3f),
                    imageVector = Icons.Outlined.ChildCare,
                    contentDescription = stringResource(R.string.awc_screening_form),
                    tint = Rose3
                )
                Text(
                    modifier = Modifier.weight(0.5f),
                    text = stringResource(R.string.awc_screening_form),
                    color = Neutral7
                )

                IconButton(onClick = {}) {
                    Icon(
                        modifier = Modifier
                            .size(25.dp)
                            .weight(0.2f),
                        imageVector = Icons.Rounded.KeyboardArrowDown,
                        contentDescription = stringResource(R.string.awc_screening_form)
                    )
                }
            }
        }
    }
}

@Composable
fun mainForm() {
    val scrollState = rememberScrollState()
    val visionLeft = remember { mutableStateOf("") }
    val visionRight = remember { mutableStateOf("") }
    val healthStatus = remember { mutableStateOf("Present") }
    val selectedCondition = remember { mutableStateOf("") }
    Text("Child Status")
    DropdownField(options = listOf("Present", "Absent"), selectedOption = healthStatus)

    CustomTextField("Enter Height (in cm)")
    CustomTextField("Enter Weight (in kg)")
    CustomTextField("BMI")
    CustomTextField("Chest Circumference (in cm)")
    CustomTextField("Enter Inhale (in cm)")
    CustomTextField("Enter Exhale (in cm)")

    SectionWithYesNo("Fever (more than 1 Week)")
    SectionWithYesNo("Cough (more than 2 Weeks)")
    SectionWithYesNo("Frequent Headache")
    SectionWithYesNo("Throat related diseases - frequent")
    SectionWithYesNo("History of Jaundice")
    SectionWithYesNo("Lymph nodes swellings - Lumps at Neck")
    SectionWithYesNo("Swollen foot")

    CustomTextField("Mid Upper Arm Circumference (in cm)")
    CustomTextField("Head Circumference (in cm)")

    Row(verticalAlignment = Alignment.CenterVertically) {
        CustomTextField(modifier = Modifier.weight(1f), label = "Left Eye Vision")
        Spacer(Modifier.width(8.dp))
        CustomTextField(modifier = Modifier.weight(1f), label = "Right Eye Vision")
    }

    SectionWithYesNo("Any Other Health Issues")

    Text("Hearing Questions")
    SectionWithYesNo("Understand differences in meaning (\"Go-stop\")?")
    SectionWithYesNo("Continue to notice sounds (mobile ringing)?")
    SectionWithYesNo("Follow 2 requests (get the ball and put it on table)?")

    Text("Visual Observation")
    SectionWithYesNo("Drink from a cup without spilling")
    SectionWithYesNo("Climb up and down the stairs")
    SectionWithYesNo("Name most familiar things consistently. Identify colours, shapes, etc.")
    SectionWithYesNo("Makes a sentence by joining 3 or more words")

    Spacer(Modifier.height(8.dp))
    Text("Select Child Condition")
    DropdownField(
        options = listOf("Normal", "Needs Attention", "Critical"),
        selectedOption = selectedCondition
    )

    Spacer(Modifier.height(16.dp))
    Button(
        onClick = { /* Submit logic */ },
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
    ) {
        Text("Submit")
    }
}
@Composable
fun CustomTextField(label: String, modifier: Modifier = Modifier) {
    OutlinedTextField(
        value = "",
        onValueChange = {},
        label = { Text(label) },
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        singleLine = true
    )
}

@Composable
fun SectionWithYesNo(title: String) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(title)
        Row {
            listOf("Yes", "No").forEach {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    RadioButton(selected = false, onClick = {})
                    Text(it)
                }
            }
        }
    }
}

@Composable
fun DropdownField(options: List<String>, selectedOption: MutableState<String>) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedTextField(
            value = selectedOption.value,
            onValueChange = {},
            label = { Text("Select") },
            readOnly = true,
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    modifier = Modifier.clickable { expanded = true }
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        )

        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    onClick = {
                        selectedOption.value = option
                        expanded = false
                    },
                    text = TODO(),
                    modifier = TODO(),
                    leadingIcon = TODO(),
                    trailingIcon = TODO(),
                    enabled = TODO(),
                    colors = TODO(),
                    contentPadding = TODO()
                )
                }
            }
        }
    }


@Composable
fun HeaderSection() {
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
                AWCRow("Name", "Testing 123")
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 4.dp),
                    color = Color.Gray.copy(alpha = 0.3f)
                )
                AWCRow("Beneficary Code", "123456789")
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 4.dp),
                    color = Color.Gray.copy(alpha = 0.3f)
                )
                AWCRow("Date of Birth", "20-02-1996")
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 4.dp),
                    color = Color.Gray.copy(alpha = 0.3f)
                )
                AWCRow("Age", "2 Y 2 M 9 D")
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 4.dp),
                    color = Color.Gray.copy(alpha = 0.3f)
                )
                AWCRow("Gender",  "Male")
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 4.dp),
                    color = Color.Gray.copy(alpha = 0.3f)
                )
                AWCRow("Mother Name",  "SK Fathima")
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 4.dp),
                    color = Color.Gray.copy(alpha = 0.3f)
                )
                AWCRow("Mobile", "9003050090")

            //    Spacer(modifier = Modifier.height(12.dp))

            }
        }
    }

}
