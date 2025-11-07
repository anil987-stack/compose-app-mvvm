package com.entrolabs.aphealthjetpackcompose.anm.rch.ui

import android.R.attr.onClick
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.core.animateDp
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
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
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow0
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite2
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthButton
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard
import com.entrolabs.aphealthjetpackcompose.uiComponents.InfoRow
import com.entrolabs.aphealthjetpackcompose.uiComponents.cardWidthWithPaddingPx
import com.entrolabs.aphealthjetpackcompose.uiComponents.offsetGradientBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HBYCDetailsScreen(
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
        HBYCDetailsScreenContent(modifier = Modifier, innerPadding, navController)
    }
}

@Composable
fun HBYCDetailsScreenContent(
    modifier: Modifier,
    innerPadding: PaddingValues,
    navController: NavHostController,
) {
    val items = listOf(
        "బిడ్డను వెచ్చగా ఉంచండి",
        "బిడ్డ పుట్టిన గంటలోపే తల్లిపాలు ఇవ్వాలి",
        "బిడ్డకు కేవలం తల్లిపాలు మాత్రమే ఇవ్వాలి",
        "మొదటి 48 గంటలలోపు బిడ్డను స్నానం చేయించరాదు",
        "బొడ్డు  ప్రాంతం పొడిగా ఉండాలి",
        "బిడ్డను అనారోగ్యంగా ఉన్న వారికి దూరంగా ఉంచాలి",
        "పుట్టినపుడు బిడ్డ బరువు 2.5 కిలోల కంటే తక్కువగా ఉంటె ప్రత్యేక సంరక్షణ తీసుకోవాలి"
    )
    val items2 = listOf(
        "బిడ్డ పాలు తాగలేకపోతే",
        "మూర్ఛ కనిపిస్తే",
        "నిమిషానికి 60 సార్లు కంటే ఎక్కువగా శ్వాస తీసుకుంటూ ఉంటే",
        "ఛాతి ఎక్కువగా లోపలికి వెళుతుంటే",
        "చంకలో ఉష్ణోగ్రత 37.5 డిగ్రీల సెలిసియస్  కంటే ఎక్కువగా  ఉంటే (బిడ్డను తాకినప్పుడు వేడిగా  అనిపిస్తే )",
        "చంకలో ఉష్ణోగ్రత 37.5 డిగ్రీల సెలిసియస్  కంటే తక్కువగా ఉంటే (బిడ్డను తాకినప్పుడు చల్లగా అనిపిస్తే )",
        " ప్రేరేపించినప్పుడు మాత్రమే బిడ్డలో  కదలిక ఉంటే లేదా అసలు కదలిక లేకపోతే"
    )
    val checkedStates = remember { mutableStateListOf(*Array(items.size) { false }) }
    var selectedOption by remember { mutableStateOf("Yes") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(innerPadding)
            .background(Brush.verticalGradient(colors = gradientLite2))
            .verticalScroll(rememberScrollState())
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        val animatedVisibilityScope =
            LocalNavAnimatedVisibilityScope.current ?: throw IllegalStateException("No Scope found")
        val roundedCornerAnimation by animatedVisibilityScope.transition.animateDp(label = "rounded corner") { enterExit: EnterExitState ->
            when (enterExit) {
                EnterExitState.PreEnter -> 0.dp
                EnterExitState.Visible -> 20.dp
                EnterExitState.PostExit -> 20.dp
            }
        }

        ApHealthCard(
            elevation = 8.dp,
            shape = RoundedCornerShape(roundedCornerAnimation),
            modifier = Modifier
                .border(
                    1.dp,
                    APHealthJetpackComposeTheme.colors.uiBorder.copy(alpha = 0.12f),
                    RoundedCornerShape(roundedCornerAnimation)
                )

        ) {
            Column(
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
                        .padding(7.dp)
                        .padding(vertical = 5.dp)
                ) {
                    InfoRow("చైల్డ్ ID", "16")
                    InfoRow("ప్రస్తుత సందర్శనలు", "1")
                    InfoRow("తల్లి పేరు", "Ambati mounsari")
                    InfoRow("శిశువు పేరు", "M")
                    InfoRow("శిశువు యొక్క లింగం", "9390876776")
                    InfoRow("ఫోన్ నెంబర్", "2.5")
                    InfoRow("బరువు(కి.గ్రా.)", "14")
                    InfoRow("పుట్టిన తేది", "01-09-1999")
                }

            }
        }

        Text(
            text = "నవజాత శిశువు కొరకు తల్లి తీసుకోవాల్సిన జాగ్రత్తలు",
            color = Color.Black,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Text(
            text = "దయచేసి గుర్తుపెట్టుకోండి చేయవలసినవి",
            color = Color.Black,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Column() {
            items.forEachIndexed { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            checkedStates[index] = !checkedStates[index]
                        },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = checkedStates[index],
                        onCheckedChange = { checkedStates[index] = it }
                    )
                    Text(
                        text = item,
                        modifier = Modifier.padding(start = 3.dp),
                        color = Color.Black,
                        fontSize = 13.sp
                    )
                }
            }
        }
        Text(
            text = "దయచేసి గుర్తుపెట్టుకోండి- ప్రమాద సూచికలు",
            color = Color.Black,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Column() {
            items2.forEachIndexed { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            checkedStates[index] = !checkedStates[index]
                        },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = checkedStates[index],
                        onCheckedChange = { checkedStates[index] = it }
                    )
                    Text(
                        text = item,
                        modifier = Modifier.padding(start = 3.dp),
                        color = Color.Black,
                        fontSize = 13.sp
                    )
                }
            }
        }

        Column() {
            Text(
                text = "* బిడ్డ అనారోగ్యంతో ఉందా ?",
                modifier = Modifier.padding(start = 3.dp),
                color = Color.Black,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedOption == "ఉంది",
                    onClick = { selectedOption = "ఉంది" }
                )
                Text(
                    text = "ఉంది",
                    modifier = Modifier
                        .padding(end = 16.dp)
                        .clickable { selectedOption = "ఉంది" },
                    color = Color.Black
                )

                RadioButton(
                    selected = selectedOption == "లేదు",
                    onClick = { selectedOption = "లేదు" }
                )
                Text(
                    text = "లేదు",
                    modifier = Modifier
                        .clickable { selectedOption = "లేదు" },
                    color = Color.Black
                )
            }

            Text(
                text = "* తల్లిపాలు కొనసాగిస్తున్నారా ?",
                modifier = Modifier.padding(start = 3.dp),
                color = Color.Black,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedOption == "కొనసాగిస్తున్నాము",
                    onClick = { selectedOption = "కొనసాగిస్తున్నాము" }
                )
                Text(
                    text = "కొనసాగిస్తున్నాము",
                    modifier = Modifier
                        .padding(end = 16.dp)
                        .clickable { selectedOption = "కొనసాగిస్తున్నాము" },
                    color = Color.Black
                )

                RadioButton(
                    selected = selectedOption == "కొనసాగించడం లేదు",
                    onClick = { selectedOption = "కొనసాగించడం లేదు" }
                )
                Text(
                    text = "కొనసాగించడం లేదు",
                    modifier = Modifier
                        .clickable { selectedOption = "కొనసాగించడం లేదు" },
                    color = Color.Black
                )
            }

            Text(
                text = "* ఎదుగుదల నెమ్మదిగా ఉందేమో చెక్ చేయండి ?",
                modifier = Modifier.padding(start = 3.dp),
                color = Color.Black,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedOption == "ఉంది",
                    onClick = { selectedOption = "ఉంది" }
                )
                Text(
                    text = "ఉంది",
                    modifier = Modifier
                        .padding(end = 16.dp)
                        .clickable { selectedOption = "ఉంది" },
                    color = Color.Black
                )

                RadioButton(
                    selected = selectedOption == "లేదు",
                    onClick = { selectedOption = "లేదు" }
                )
                Text(
                    text = "లేదు",
                    modifier = Modifier
                        .clickable { selectedOption = "లేదు" },
                    color = Color.Black
                )
            }

            Text(
                text = "Capture Image",
                color = Color.Black,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = modifier
                    .clip(RoundedCornerShape(28.dp))
                    .offsetGradientBackground(
                        colors = gradient6_1,
                        width = {
                            6 * cardWidthWithPaddingPx
                        },
                        offset = {
                            val left = 0 * cardWidthWithPaddingPx
                            val gradientOffset = left - (0f / 3f)
                            gradientOffset
                        })
                    .padding(horizontal = 20.dp, vertical = 12.dp)
                    .align(Alignment.CenterHorizontally)
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "Camera",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = "Capture Image",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
            Spacer(modifier = Modifier.height(15.dp))
            Button(
                onClick = {},
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),


            ) {
                Text(
                    text = "సమర్పించు",
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(vertical = 5.dp),
                    fontSize = 16.sp,
                    color = Color.White

                )
            }
        }


    }
}

