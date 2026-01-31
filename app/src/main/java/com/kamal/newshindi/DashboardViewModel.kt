package com.kamal.newshindi

import androidx.lifecycle.ViewModel
import com.kamal.newshindi.util.DashboardNavEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class DashboardViewModel : ViewModel() {

    private val _navEvent = MutableStateFlow<DashboardNavEvent?>(null)
    val navEvent: StateFlow<DashboardNavEvent?> = _navEvent

    fun onLiveClick() {
        _navEvent.value = DashboardNavEvent.Live
    }

    fun onYoutubeClick() {
        _navEvent.value = DashboardNavEvent.Youtube
    }

    fun onWebsiteClick() {
        _navEvent.value = DashboardNavEvent.Website
    }

    fun onContactClick() {
        _navEvent.value = DashboardNavEvent.Contact
    }

    fun onLiveYoutube() {
        _navEvent.value = DashboardNavEvent.YoutubeLive
    }


    fun resetNavEvent() {
        _navEvent.value = null
    }
}



