package com.entrolabs.aphealthjetpackcompose.anm.rch.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow0

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LactatingWomanScreen(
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
                    Text(text = "Lactating Woman", style = TextStyle(fontSize = 16.sp))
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
        LactatingWomanScreenContent(modifier = Modifier, innerPadding)
    }
}

data class StatItem(
    val title: String,
    val value: Int,
    val icon: ImageVector,
    val color: Color,
    val colors: List<Color>,
    val borderColor: Color,
    val progressPercentage: Float
)

@Composable
fun LactatingWomanScreenContent(
    modifier: Modifier,
    innerPadding: PaddingValues,
) {
    val stats = listOf(
        StatItem(
            title = "Total Delivered Woman",
            value = 100,
            icon = Icons.Default.People,
            color = Color(0xFF4CAF50),
            colors = listOf(Color(0xFFECFDF5), Color(0xFFD1FAE5)),
            borderColor = Color(0xFF10b981),
            progressPercentage = 1.0f
        ),
        StatItem(
            title = "Delivered Woman Tested For HB Current Month",
            value = 100,
            icon = Icons.Default.Biotech,
            color = Color(0xFF2196F3),
            colors = listOf(Color(0xFFeff6ff), Color(0xFFdbeafe)),
            borderColor = Color(0xFF3b82f6),
            progressPercentage = 1.0f
        ),
        StatItem(
            title = "Delivered Woman Pending for HB Test",
            value = 150,
            icon = Icons.Default.Schedule,
            color = Color(0xFFFF9800),
            colors = listOf(Color(0xFFfef3c7), Color(0xFFfef3c7)),
            borderColor = Color(0xFFf59e0b),
            progressPercentage = 0.67f
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .background(
                Neutral0
            )
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(stats.size) { index ->
                    AnimatedStatCard(
                        stat = stats[index],
                        animationDelay = index * 150
                    )
                }
            }
        }
    }
}


@Composable
fun AnimatedStatCard(
    stat: StatItem,
    animationDelay: Int
) {
    var isVisible by remember { mutableStateOf(false) }

    LaunchedEffect(key1 = true) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        isVisible = true
    }

    AnimatedVisibility(
        visible = isVisible,
        enter = slideInVertically(
            initialOffsetY = { it },
            animationSpec = tween(
                durationMillis = 600,
                easing = FastOutSlowInEasing
            )
        ) + fadeIn(
            animationSpec = tween(
                durationMillis = 600,
                easing = FastOutSlowInEasing
            )
        )
    ) {
        StatCard(stat = stat)
    }
}

@Composable
fun StatCard(stat: StatItem) {
    var isPressed by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                isPressed = !isPressed
            }
            .animateContentSize()
            .padding(4.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        stat.colors,
                        start = Offset(0f, 0f),
                        end = Offset(1000f, 1000f)
                    ),
                    shape = RoundedCornerShape(20.dp)
                )
                .border(
                    width = 1.dp,
                    color = stat.borderColor,
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    stat.color,
                                    stat.color.copy(alpha = 0.8f)
                                )
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = stat.icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    AnimatedCounter(
                        targetValue = stat.value,
                        textStyle = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                            color = Color(0xFF1e293b)
                        )
                    )

                    Text(
                        text = "Total",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color(0xFF64748b),
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stat.title,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF475569),
                    lineHeight = 20.sp
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            AnimatedProgressBar(
                progress = stat.progressPercentage,
                color = stat.color,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun AnimatedCounter(
    targetValue: Int,
    textStyle: TextStyle,
    animationDuration: Int = 1000
) {
    var currentValue by remember { mutableStateOf(0) }

    val animatedValue by animateIntAsState(
        targetValue = currentValue,
        animationSpec = tween(
            durationMillis = animationDuration,
            easing = FastOutSlowInEasing
        ),
        label = "counter_animation"
    )

    LaunchedEffect(targetValue) {
        currentValue = targetValue
    }

    Text(
        text = animatedValue.toString(),
        style = textStyle
    )
}

@Composable
fun AnimatedProgressBar(
    progress: Float,
    color: Color,
    modifier: Modifier = Modifier,
    height: Float = 8f
) {
    var animatedProgress by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(progress) {
        animatedProgress = progress
    }

    val animatedValue by animateFloatAsState(
        targetValue = animatedProgress,
        animationSpec = tween(
            durationMillis = 1200,
            easing = FastOutSlowInEasing
        ),
        label = "progress_animation"
    )

    val density = LocalDensity.current
    val heightPx = with(density) { height.dp.toPx() }

    Canvas(
        modifier = modifier.height(height.dp)
    ) {
        drawProgressBar(
            progress = animatedValue,
            color = color,
            height = heightPx
        )
    }
}

private fun DrawScope.drawProgressBar(
    progress: Float,
    color: Color,
    height: Float
) {
    val width = size.width
    val progressWidth = width * progress.coerceIn(0f, 1f)


    drawRoundRect(
        color = Color(0xFFE2E8F0),
        size = androidx.compose.ui.geometry.Size(width, height),
        cornerRadius = androidx.compose.ui.geometry.CornerRadius(height / 2)
    )

    if (progressWidth > 0) {
        drawRoundRect(
            brush = Brush.linearGradient(
                colors = listOf(
                    color,
                    color.copy(alpha = 0.8f)
                ),
                start = Offset(0f, 0f),
                end = Offset(progressWidth, 0f)
            ),
            size = androidx.compose.ui.geometry.Size(progressWidth, height),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(height / 2)
        )
    }
}

@Preview(showBackground = true,showSystemUi = true)
@Composable
fun LactatingWomanScreenPreview() {
    MaterialTheme {
        LactatingWomanScreenContent(
            modifier = Modifier,
            innerPadding = PaddingValues()
        )
    }
}