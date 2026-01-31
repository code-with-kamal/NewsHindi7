package com.kamal.newshindi

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.kamal.newshindi.component.LiveNewsPlayer
import com.kamal.newshindi.component.WebViewScreen
import com.kamal.newshindi.util.DashboardNavEvent
import com.kamal.newshindi.util.Screen

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val newsUrl = "http://mistserver.in:8080/hls/news7hindi/index.m3u8"
        setContent {

            val dashboardViewModel: DashboardViewModel = viewModel()
            val context = LocalContext.current
            AppNavGraph(dashboardViewModel, context)


        }
    }
}

@Composable
fun AppNavGraph(viewModel: DashboardViewModel, context: Context) {

    val navController = rememberNavController()
    val navEvent by viewModel.navEvent.collectAsState()

    LaunchedEffect(navEvent) {
        when (navEvent) {
            DashboardNavEvent.Live -> {
                navController.navigate("live")
                viewModel.resetNavEvent()
            }

            DashboardNavEvent.YoutubeLive -> {
                openExternal(
                    context = context,
                    webUrl = "https://www.youtube.com/@news07hindi/live",
                    appUrl = "vnd.youtube://www.youtube.com/@news07hindi/live"
                )

            }

            DashboardNavEvent.Youtube -> {
                // youtub channel

                navController.navigate(
                    Screen.WebView.create("https://www.youtube.com/@news07hindi")
                )

//                openExternal(
//                    context = context,
//                    webUrl = "https://www.youtube.com/@news07hindi",
//                    appUrl = "vnd.youtube://www.youtube.com/@news07hindi"
//                )

                viewModel.resetNavEvent()
            }

            DashboardNavEvent.Website -> {
                // open website
                navController.navigate(
                    Screen.WebView.create("https://news7hindi.com")
                )
//                openExternal(
//                    context = context,
//                    webUrl = "https://news7hindi.com"
//                )

                viewModel.resetNavEvent()
            }

            DashboardNavEvent.Contact -> {


                navController.navigate(Screen.Contact.route)

                // open contact
                viewModel.resetNavEvent()
            }

            null -> Unit
        }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route
    ) {
        composable(Screen.Dashboard.route) {
            DashBoard(
                onLiveClick = viewModel::onLiveClick,
                onLiveYoutube = viewModel::onLiveYoutube,
                onYoutubeClick = viewModel::onYoutubeClick,
                onWebsiteClick = viewModel::onWebsiteClick,
                onContactClick = viewModel::onContactClick
            )
        }

        composable(Screen.Live.route) {
            val newsUrl = "http://mistserver.in:8080/hls/news7hindi/index.m3u8"
//        val newsUrl = "https://aajtakhdlive-amd.akamaized.net/hls/live/2014415/aajtakhd/aajtakhdlive/playlist.m3u8"

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                LiveNewsPlayer(
                    streamUrl = newsUrl,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                )
            }

        }
        composable(Screen.Contact.route) {
            ContactUsScreen(
                onBackClick = { navController.popBackStack() },
                onInstagramClick = {
                    openExternal(
                        context,
                        webUrl = "https://www.instagram.com/news07hindi"
                    )
                },
                onFacebookClick = {
                    openExternal(
                        context,
                        webUrl = "https://www.facebook.com/news07hindi"
                    )
                },
                onTwitterClick = {
                    openExternal(
                        context,
                        webUrl = "https://twitter.com/news07hindi"
                    )
                },
                onThreadsClick = {
                    openExternal(
                        context,
                        webUrl = "https://www.threads.com/@news07hindi"
                    )
                })
        }

        composable(
            route = "webview/{url}",
            arguments = listOf(navArgument("url") { type = NavType.StringType })
        ) {
            val url = Uri.decode(it.arguments?.getString("url")!!)
            WebViewScreen(
                url = url,
                onBack = { navController.popBackStack() }
            )
        }


    }
}

//fun openYoutubeChannel(context: Context) {
//
//    val channelUrl = "https://www.youtube.com/@news07hindi"
//
//    // Try opening YouTube app
//    val appIntent = Intent(
//        Intent.ACTION_VIEW,
//        Uri.parse("vnd.youtube://www.youtube.com/@news07hindi")
//    )
//
//    // Fallback to browser
//    val webIntent = Intent(
//        Intent.ACTION_VIEW,
//        Uri.parse(channelUrl)
//    )
//
//    try {
//        context.startActivity(appIntent)
//    } catch (e: ActivityNotFoundException) {
//        context.startActivity(webIntent)
//    }
//}


fun openExternal(
    context: Context,
    webUrl: String,
    appUrl: String? = null
) {
    try {
        if (appUrl != null) {
            context.startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse(appUrl))
            )
        } else {
            context.startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse(webUrl))
            )
        }
    } catch (e: ActivityNotFoundException) {
        context.startActivity(
            Intent(Intent.ACTION_VIEW, Uri.parse(webUrl))
        )
    }
}







