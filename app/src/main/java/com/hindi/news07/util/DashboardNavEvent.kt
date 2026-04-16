package com.hindi.news07.util

sealed class DashboardNavEvent {
    object Live : DashboardNavEvent()
    object Youtube : DashboardNavEvent()
    object YoutubeLive : DashboardNavEvent()
    object Website : DashboardNavEvent()
    object Contact : DashboardNavEvent()
}
