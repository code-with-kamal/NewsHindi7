package com.kamal.newshindi.component






import android.app.Activity
import android.content.pm.ActivityInfo
import android.os.Build
import android.view.View
import android.view.WindowInsets
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WebViewScreen(
    url: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val activity = context as Activity
    var showAppBar by remember { mutableStateOf(true) }
    var isLoading by remember { mutableStateOf(true) } // Track loading state
    var webViewRef by remember { mutableStateOf<WebView?>(null) }

    BackHandler {
        if (webViewRef?.canGoBack() == true) {
            webViewRef?.goBack()
        } else {
            onBack()
        }
    }

    Scaffold(
        containerColor = Color.Black,
        topBar = {
            if (showAppBar) {
                Column {
//                    TopAppBar(
//                        title = { Text("News Hindi7", fontWeight = FontWeight.Bold) },
//                        navigationIcon = {
//                            IconButton(onClick = onBack) {
//                                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
//                            }
//                        }
//                    )
                    if (isLoading) {
                        LinearProgressIndicator(modifier = Modifier.fillMaxWidth(), color = Color.Red)
                    }
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(if (showAppBar) paddingValues else PaddingValues(0.dp))
        ) {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { ctx ->
                    WebView(ctx).apply {
                        webViewRef = this


                        setOnApplyWindowInsetsListener { v, insets ->
                            v.setPadding(0, 0, 0, 0)
                            insets
                        }

                        // Basic setups
//                        settings.javaScriptEnabled = true
//                        settings.domStorageEnabled = true
//                        settings.useWideViewPort = true
//                        settings.loadWithOverviewMode = true
//                        settings.mediaPlaybackRequiresUserGesture = false


                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        settings.mediaPlaybackRequiresUserGesture = false

                        settings.setSupportZoom(false)
                        settings.builtInZoomControls = false
                        settings.displayZoomControls = false

                        // Handle hardware acceleration (critical for video)
                        setLayerType(View.LAYER_TYPE_HARDWARE, null)

                        webViewClient = object : WebViewClient() {
                            override fun onPageStarted(view: WebView?, url: String?, favicon: android.graphics.Bitmap?) {
                                isLoading = true
                            }

                            override fun onPageFinished(view: WebView?, url: String?) {
                                isLoading = false

                                view?.evaluateJavascript(
                                    """
        (function() {
            var meta = document.querySelector('meta[name=viewport]');
            if (!meta) {
                meta = document.createElement('meta');
                meta.name = 'viewport';
                document.head.appendChild(meta);
            }
            meta.content = 'width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no';
            
            document.body.style.margin = '0';
            document.body.style.padding = '0';
            document.body.style.width = '100%';
            document.documentElement.style.width = '100%';
        })();
        """.trimIndent(),
                                    null
                                )
                            }


                            override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                                val clickedUrl = request?.url.toString()
                                if (isYouTubeVideoUrl(clickedUrl)) {
                                    view?.loadUrl(toYouTubeEmbedUrl(clickedUrl))
                                    return true
                                }
                                return false
                            }
                        }

                        webChromeClient = object : WebChromeClient() {
                            @RequiresApi(Build.VERSION_CODES.R)
                            override fun onShowCustomView(view: View?, callback: CustomViewCallback?) {
                                showAppBar = false
                                activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
                                activity.window.insetsController?.hide(WindowInsets.Type.systemBars())
                            }

                            @RequiresApi(Build.VERSION_CODES.R)
                            override fun onHideCustomView() {
                                showAppBar = true
                                activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
                                activity.window.insetsController?.show(WindowInsets.Type.systemBars())
                            }

                        }

                        loadUrl(url)
//                        loadUrl("https://m.youtube.com/@news07hindi")
                    }
                }
            )
        }
    }
}

fun isYouTubeVideoUrl(url: String): Boolean =
    url.contains("watch?v=") || url.contains("youtu.be/") || url.contains("youtube.com/v/")

fun toYouTubeEmbedUrl(url: String): String {
    val videoId = when {
        url.contains("watch?v=") -> url.substringAfter("watch?v=").substringBefore("&")
        url.contains("youtu.be/") -> url.substringAfterLast("/")
        else -> return url
    }
    return "https://www.youtube.com/embed/$videoId?autoplay=1&modestbranding=1&rel=0"
}