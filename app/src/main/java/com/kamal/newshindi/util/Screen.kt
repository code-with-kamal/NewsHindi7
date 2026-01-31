package com.kamal.newshindi.util

import android.net.Uri

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object Live : Screen("live")
    object Contact: Screen("contact")
    object WebView : Screen("webview/{url}") {
        fun create(url: String) = "webview/${Uri.encode(url)}"
    }
}
