package com.kamal.newshindi.component


import android.app.Activity
import android.content.Context
import android.content.pm.ActivityInfo
import android.media.AudioManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView


@androidx.annotation.OptIn(UnstableApi::class)
@OptIn(UnstableApi::class)
@Composable
fun LiveNewsPlayer(
    streamUrl: String
) {
    val context = LocalContext.current
    val activity = context as Activity

    var isLoading by remember { mutableStateOf(true) }

    // 🔒 Force landscape + fullscreen ONCE
    LaunchedEffect(Unit) {
        setLandscapeFullscreen(activity)
    }

    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(streamUrl))
            prepare()
            playWhenReady = true
            addListener(object : Player.Listener {
                override fun onPlaybackStateChanged(state: Int) {
                    isLoading = state == Player.STATE_BUFFERING
                }
            })
        }
    }

    // ♻️ Release player
    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.release()
            restoreSystemUI(activity)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = {
                PlayerView(it).apply {
                    player = exoPlayer
                    useController = true
                    resizeMode = AspectRatioFrameLayout.RESIZE_MODE_FIT
                    setBackgroundColor(android.graphics.Color.BLACK)
                }
            }
        )

        if (isLoading) {
            CircularProgressIndicator(
                color = Color.Red,
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

fun setFullscreen(activity: Activity, fullscreen: Boolean) {
    val window = activity.window
    val controller = WindowCompat.getInsetsController(window, window.decorView)

    if (fullscreen) {
        activity.requestedOrientation =
            ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE

        controller.hide(WindowInsetsCompat.Type.systemBars())
        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE

    } else {
        activity.requestedOrientation =
            ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

        controller.show(WindowInsetsCompat.Type.systemBars())
    }
}

fun adjustVolume(context: Context, delta: Float) {
    val audioManager =
        context.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    val max = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
    val current = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC)

    val change = (delta / 100).toInt()
    val newVolume = (current + change).coerceIn(0, max)

    audioManager.setStreamVolume(
        AudioManager.STREAM_MUSIC,
        newVolume,
        AudioManager.FLAG_SHOW_UI
    )
}

fun adjustBrightness(activity: Activity, delta: Float) {
    val params = activity.window.attributes
    val current =
        if (params.screenBrightness < 0) 0.5f
        else params.screenBrightness

    val change = delta / 3000f
    params.screenBrightness = (current + change).coerceIn(0.1f, 1f)
    activity.window.attributes = params
}

fun setLandscapeFullscreen(activity: Activity) {
    val window = activity.window
    val controller = WindowCompat.getInsetsController(window, window.decorView)

    // 🔒 Force landscape only
    activity.requestedOrientation =
        ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE

    // 📺 Hide status + nav bars
    controller.hide(WindowInsetsCompat.Type.systemBars())
    controller.systemBarsBehavior =
        WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
}
fun restoreSystemUI(activity: Activity) {
    val window = activity.window
    val controller = WindowCompat.getInsetsController(window, window.decorView)

    activity.requestedOrientation =
        ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED

    controller.show(WindowInsetsCompat.Type.systemBars())
}



