import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Shadow0
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradientLite2
import com.entrolabs.aphealthjetpackcompose.uiComponents.cardWidthWithPaddingPx
import com.entrolabs.aphealthjetpackcompose.uiComponents.offsetGradientBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun PromotionVideoScreen(
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Shadow0,
                    titleContentColor = Lavender11,
                ),
                title = { Text(text = "Promotional Video", style = TextStyle(fontSize = 16.sp)) },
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
        PromotionalVideoScreenContent(innerPadding)
    }
}

@Composable
fun PromotionalVideoScreenContent(innerPadding: PaddingValues) {
    val context = LocalContext.current

    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            playWhenReady = false
        }
    }

    var selectedVideoUrl by remember { mutableStateOf<String?>(null) }

    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.release()
        }
    }

    val videos = listOf(
        "http://dashboard.covid19.ap.gov.in:8080/tele_medicine/anm_video/csec1.mp4",
        "http://dashboard.covid19.ap.gov.in:8080/tele_medicine/anm_video/csec2.mp4"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .background(Brush.verticalGradient(colors = gradientLite2))
            .verticalScroll(rememberScrollState())
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        videos.forEachIndexed { index, url ->
            Text(text = "Video ${index + 1}", fontSize = 20.sp, color = Color.Black)

            VideoCard(
                videoUrl = url,
                isPlaying = selectedVideoUrl == url,
                onPlayClick = {
                    selectedVideoUrl = url
                    exoPlayer.setMediaItem(MediaItem.fromUri(url))
                    exoPlayer.prepare()
                    exoPlayer.playWhenReady = true

                },
                exoPlayer = exoPlayer
            )
        }
    }
}

@Composable
fun VideoCard(
    videoUrl: String,
    isPlaying: Boolean,
    onPlayClick: () -> Unit,
    exoPlayer: ExoPlayer
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .clickable { onPlayClick() }
    ) {
        if (isPlaying) {
            AndroidView(
                factory = { context ->
                    PlayerView(context).apply {
                        player = exoPlayer
                        useController = true
                        layoutParams = android.view.ViewGroup.LayoutParams(
                            android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                            android.view.ViewGroup.LayoutParams.MATCH_PARENT
                        )
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .offsetGradientBackground(
                        colors = gradient3_2,
                        width = { 6 * cardWidthWithPaddingPx },
                        offset = {
                            val left = 0 * cardWidthWithPaddingPx
                            val gradientOffset = left - (0f / 3f)
                            gradientOffset
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Tap to Play", color = Color.Black)
            }
        }
    }
}

