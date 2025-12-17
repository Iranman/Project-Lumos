package com.iranman.lumos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.iranman.lumos.shared.plex.PlexClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PlexStatusViewModel : ViewModel() {

    private val _status = MutableStateFlow("Connecting to Plex...")
    val status = _status.asStateFlow()

    // WARNING: Replace with your actual Plex server details
    private val plexClient = PlexClient(
        baseUrl = "http://192.168.0.250:32400",
        token = "REDACTED"
    )

    fun connect() {
        viewModelScope.launch {
            _status.value = try {
                plexClient.getServerIdentityRaw()
            } catch (e: Exception) {
                e.message ?: "An unknown error occurred"
            }
        }
    }
}
