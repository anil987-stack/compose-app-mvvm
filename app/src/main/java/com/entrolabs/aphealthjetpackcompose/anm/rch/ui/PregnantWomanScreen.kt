package com.entrolabs.aphealthjetpackcompose.anm.rch.ui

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Pending
import androidx.compose.material.icons.outlined.PregnantWoman
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalNavAnimatedVisibilityScope
import com.entrolabs.aphealthjetpackcompose.login.ui.LocalSharedTransitionScope
import com.entrolabs.aphealthjetpackcompose.ui.theme.APHealthJetpackComposeTheme
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender5
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow2
import com.entrolabs.aphealthjetpackcompose.ui.theme.TealA2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite5
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthCard
import com.entrolabs.aphealthjetpackcompose.uiComponents.InfoRow
import com.entrolabs.aphealthjetpackcompose.uiComponents.cardWidthWithPaddingPx
import com.entrolabs.aphealthjetpackcompose.uiComponents.offsetGradientBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PregnantWomanScreen(
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Shadow2,
                    titleContentColor = Lavender11,
                ),
                title = {
                    Text(text = "Pregnant Woman")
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
        PregnantWomanScreenContent(modifier = Modifier, innerPadding)
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun PregnantWomanScreenContent(
    modifier: Modifier,
    innerPadding: PaddingValues,
) {
    Box(
        Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFF8F4FF),
                        Color(0xFFFDF2F8)
                    )
                )
            )
    ) {
        val sharedTransitionScope = LocalSharedTransitionScope.current
        val animatedVisibilityScope = LocalNavAnimatedVisibilityScope.current

        if (sharedTransitionScope != null && animatedVisibilityScope != null) {
            with(sharedTransitionScope) {
                val roundedCornerAnimation by animatedVisibilityScope.transition.animateDp(
                    label = "rounded corner"
                ) { enterExit: EnterExitState ->
                    when (enterExit) {
                        EnterExitState.PreEnter -> 0.dp
                        EnterExitState.Visible -> 20.dp
                        EnterExitState.PostExit -> 20.dp
                    }
                }

                Column(
                    modifier =  modifier
                        .verticalScroll(rememberScrollState())
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    ApHealthCard(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(roundedCornerAnimation),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                1.dp,
                                Color(0xFFE0E7FF).copy(alpha = 0.5f),
                                RoundedCornerShape(roundedCornerAnimation)
                            )
                    ) {
                        Column(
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
                                .padding(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.CalendarToday,
                                    contentDescription = null,
                                    tint = Lavender9,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = "Current Month",
                                    color = Lavender9,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                )
                            }

                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 12.dp),
                                thickness = 1.dp,
                                color = Lavender9
                            )

                            StatCard(
                                title = "Total Pregnant Women",
                                value = "16",
                                imageVector = Icons.Outlined.PregnantWoman,
                                backgroundColor = Color(0xFFEFF6FF),
                                borderColor = Color(0xFFBFDBFE),
                                iconColor = Color(0xFF2563EB),
                                modifier = Modifier.padding(bottom = 8.dp)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                StatCard(
                                    title = "IFA Issued",
                                    value = "16",
                                    imageVector = Icons.Outlined.CheckCircle,
                                    backgroundColor = Color(0xFFF0FDF4),
                                    borderColor = Color(0xFFBBF7D0),
                                    iconColor = Color(0xFF16A34A),
                                    modifier = Modifier.weight(1f)
                                )
                                StatCard(
                                    title = "IFA Not Issued",
                                    value = "14",
                                    imageVector = Icons.Outlined.Info,
                                    backgroundColor = Color(0xFFFEF2F2),
                                    borderColor = Color(0xFFFECACA),
                                    iconColor = Color(0xFFDC2626),
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }


                    HBTestCard(
                        title = "HB Tested This Month",
                        value = "1500",
                        icon = Icons.Outlined.CalendarToday,
                        backgroundColor = Color(0xFFFAF5FF),
                        borderColor = Color(0xFFE9D5FF),
                        iconColor = Color(0xFF7C3AED),
                        roundedCorner = roundedCornerAnimation
                    )

                    HBTestCard(
                        title = "HB Test Pending",
                        value = "1500",
                        icon = Icons.Outlined.AccessTime,
                        backgroundColor = Color(0xFFFFF7ED),
                        borderColor = Color(0xFFDCDCDC),
                        iconColor = Color(0xFFEA580C),
                        roundedCorner = roundedCornerAnimation
                    )


                    ApHealthCard(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(roundedCornerAnimation),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                1.dp,
                                Lavender5,
                                RoundedCornerShape(roundedCornerAnimation)
                            )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.CalendarToday,
                                    contentDescription = null,
                                    tint = Color(0xFF4F46E5),
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = "Previous Month",
                                    color = Lavender9,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                )
                            }

                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 12.dp),
                                thickness = 1.dp,
                                color = Lavender9
                            )


                            StatCard(
                                title = "Total Pregnant Women",
                                value = "160",
                                imageVector = Icons.Outlined.PregnantWoman,
                                backgroundColor = Color(0xFFF9FAFB),
                                borderColor = Color(0xFFE5E7EB),
                                iconColor = Color(0xFF6B7280),
                                modifier = Modifier.padding(bottom = 12.dp)
                            )


                            Text(
                                text = "Anemia Severity",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF374151),
                                modifier = Modifier.padding(bottom = 8.dp)
                            )

                            Column(
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                SeverityCard("Normal", "160", Color(0xFF10B981))
                                SeverityCard("Mild", "14", Color(0xFFF59E0B))
                                SeverityCard("Moderate", "34", Color(0xFFF97316))
                                SeverityCard("Severe", "4", Color(0xFFEF4444))
                            }

                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 12.dp),
                                thickness = 1.dp,
                                color = Color(0xFFE5E7EB)
                            )

                            StatCard(
                                title = "Referred to Family Doctor",
                                value = "18",
                                imageVector = Icons.Outlined.Info,
                                backgroundColor = Color(0xFFFEF3C7),
                                borderColor = Color(0xFFE8D4A4),
                                iconColor = Color(0xFFD97706),
                                modifier = Modifier.padding(bottom = 8.dp)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                StatCard(
                                    title = "IFA Issued",
                                    value = "14",
                                    imageVector = Icons.Outlined.CheckCircle,
                                    backgroundColor = Color(0xFFF0FDF4),
                                    borderColor = Color(0xFFBBF7D0),
                                    iconColor = Color(0xFF16A34A),
                                    modifier = Modifier.weight(1f)
                                )
                                StatCard(
                                    title = "IFA Not Issued",
                                    value = "18",
                                    imageVector = Icons.Outlined.Info,
                                    backgroundColor = Color(0xFFFEF2F2),
                                    borderColor = Color(0xFFFECACA),
                                    iconColor = Color(0xFFDC2626),
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(
    title: String,
    value: String,
    imageVector: ImageVector,
    backgroundColor: Color,
    borderColor: Color,
    iconColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(2.dp, borderColor, RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp).width(85.dp).padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(25.dp)
                        .background(Color.White, RoundedCornerShape(8.dp))
                        .padding(5.dp)
                ) {
                    Icon(
                        imageVector = imageVector ,
                        contentDescription = null,
                        tint = iconColor,
                        modifier = Modifier.size(15.dp)
                    )
                }
                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF374151)
                )
            }
            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF111827)
            )
        }
    }
}

@Composable
fun HBTestCard(
    title: String,
    value: String,
    icon: ImageVector,
    backgroundColor: Color,
    borderColor: Color,
    iconColor: Color,
    roundedCorner: androidx.compose.ui.unit.Dp
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(2.dp, borderColor, RoundedCornerShape(roundedCorner)),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        shape = RoundedCornerShape(roundedCorner)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White, RoundedCornerShape(8.dp))
                        .padding(8.dp)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconColor,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Text(
                    text = title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF374151)
                )
            }
            Text(
                text = value,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = iconColor
            )
        }
    }
}

@Composable
fun SeverityCard(
    severity: String,
    count: String,
    color: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(color, CircleShape)
                )
                Text(
                    text = severity,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF374151)
                )
            }
            Text(
                text = count,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF111827)
            )
        }
    }
}


