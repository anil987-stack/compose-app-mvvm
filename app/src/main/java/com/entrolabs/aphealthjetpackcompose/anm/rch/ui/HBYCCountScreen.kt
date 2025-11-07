package com.entrolabs.aphealthjetpackcompose.anm.rch.ui

import androidx.compose.animation.EnterExitState
import androidx.compose.animation.core.animateDp
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender6
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lime700
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Ocean9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose4
import com.entrolabs.aphealthjetpackcompose.ui.theme.Rose8
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow0
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.limeGradient

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HBYCCountScreen(
    navController: NavHostController,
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
                    Text(text = "HBYC", style = TextStyle(fontSize = 16.sp))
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
        HBYCCountScreenContent(modifier = Modifier, innerPadding, navController)
    }
}

data class VisitData(
    val visitNumber: String,
    val period: String,
    val total: Int,
    val completed: Int,
    val pending: Int,
    val accentColor: Color,
    val gradient: List<Color>
)

@Composable
fun HBYCCountScreenContent(
    modifier: Modifier.Companion,
    x1: PaddingValues,
    navController: NavHostController
) {

    val visits = listOf(
        VisitData("1st Visit", "3 to 6 Months", 7, 4, 3, Lavender6, gradient3_1),
        VisitData("2nd Visit", "6 to 9 Months", 5, 2, 3, Rose4, gradient3_2),
        VisitData("3rd Visit", "9 to 12 Months", 11, 7, 4, Rose8, gradient6_2),
        VisitData("4th Visit", "12 to 15 Months", 13, 7, 6, Ocean9, gradient6_1),
        VisitData("5th Visit", "15 Months", 1, 7, 6, Lime700, limeGradient)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(x1)
            .background(Neutral0)
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        visits.forEach { visit ->
            VisitCard(visitData = visit, navController)
        }
    }


}

@Composable
fun VisitCard(visitData: VisitData, navController: NavHostController) {

    val animatedVisibilityScope =
        LocalNavAnimatedVisibilityScope.current ?: throw IllegalStateException("No Scope found")
    val roundedCornerAnimation by animatedVisibilityScope.transition.animateDp(label = "rounded corner") { enterExit: EnterExitState ->
        when (enterExit) {
            EnterExitState.PreEnter -> 0.dp
            EnterExitState.Visible -> 20.dp
            EnterExitState.PostExit -> 20.dp
        }
    }
    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        item {
            VisitCard(
                visitNumber = "2nd Visit",
                ageRange = "6 to 9 Months",
                total = 5,
                completed = 2,
                pending = 3,
                backgroundColor = Color(0xFF52796F), // Emerald green
                textColor = Color.White,
                navController
            )
        }

        item {
            VisitCard(
                visitNumber = "3rd Visit",
                ageRange = "9 to 12 Months",
                total = 11,
                completed = 7,
                pending = 4,
                backgroundColor = Color(0xFF457B9D), // Blue
                textColor = Color.White,
                navController
            )
        }

        item {
            VisitCard(
                visitNumber = "4th Visit",
                ageRange = "12 to 15 Months",
                total = 13,
                completed = 7,
                pending = 6,
                backgroundColor = Color(0xFFA8DADC),
                textColor = Color(0xFF2D3748),
                navController
            )
        }
    }
}


@Composable
fun VisitCard(
    visitNumber: String,
    ageRange: String,
    total: Int,
    completed: Int,
    pending: Int,
    backgroundColor: Color,
    textColor: Color,
    navController: NavHostController
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = visitNumber,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Color.White.copy(alpha = 0.2f)
                ) {
                    Text(
                        text = ageRange,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = textColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))


            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatItem(
                    value = total.toString(),
                    label = "TOTAL",
                    textColor = textColor,
                    navController
                    )

                StatItem(
                    value = completed.toString(),
                    label = "COMPLETED",
                    textColor = textColor,
                    navController
                )

                StatItem(
                    value = pending.toString(),
                    label = "PENDING",
                    textColor = textColor,
                    navController
                )
            }
        }
    }
}

@Composable
fun StatItem(
    value: String,
    label: String,
    textColor: Color,
    navController: NavHostController
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color.White.copy(alpha = 0.15f),
        modifier = Modifier
            .width(80.dp)
            .height(80.dp)
            .clickable {
                navController.navigate(
                    AnmNavRoutes.HBYC_LIST.route
                )
            }
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = value,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )

            Text(
                text = label,
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                color = textColor.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )
        }
    }
}