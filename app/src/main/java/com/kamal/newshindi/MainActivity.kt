package com.kamal.newshindi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.kamal.newshindi.component.MainContent
import com.kamal.newshindi.component.NewsWebView
import com.kamal.newshindi.component.Screen
import com.kamal.newshindi.ui.theme.NewsHindiTheme

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            NewsHindiTheme {

                var menuExpanded by remember { mutableStateOf(false) }
                var currentScreen by remember { mutableStateOf(Screen.HOME) }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = {
                                Text("News Hindi", color = Color.White)
                            },
                            navigationIcon = {
                                IconButton(onClick = { }) {
                                    Icon(
                                        painter = painterResource(id = R.drawable.img),
                                        contentDescription = "App Icon",
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape),
                                        tint = Color.Unspecified
                                    )
                                }
                            },
                            actions = {
                                Box {
                                    IconButton(onClick = { menuExpanded = true }) {
                                        Icon(
                                            imageVector = Icons.Default.MoreVert,
                                            contentDescription = "Menu",
                                            tint = Color.White
                                        )
                                    }

                                    DropdownMenu(
                                        expanded = menuExpanded,
                                        onDismissRequest = { menuExpanded = false }
                                    ) {
                                        DropdownMenuItem(
                                            text = { Text("Website Us") },
                                            onClick = {
                                                currentScreen = Screen.NEWS_WEB
                                                menuExpanded = false
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("YouTube") },
                                            onClick = {
                                                currentScreen = Screen.YOUTUBE_WEB
                                                menuExpanded = false
                                            }
                                        )

                                    }
                                }
                            },
                            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                                containerColor = Color(0xFF1E88E5)
                            )
                        )
                    }
                ) { innerPadding ->

                    Box(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        when (currentScreen) {
                            Screen.HOME -> MainContent()

                            Screen.NEWS_WEB -> NewsWebView(
                                url = "https://news7hindi.com",
                                onClose = { currentScreen = Screen.HOME }
                            )

                            Screen.YOUTUBE_WEB -> NewsWebView(
                                url = "https://m.youtube.com/@news07hindi",
                                onClose = { currentScreen = Screen.HOME }
                            )
                        }
                    }
                }
            }
        }
    }
}

