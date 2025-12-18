package com.iranman.lumos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.iranman.lumos.shared.plex.PlexAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class PlexAuthUiState {
    data object Idle : PlexAuthUiState()
    data class WaitingForApproval(val code: String, val url: String) : PlexAuthUiState()
    data class Authenticated(val authToken: String) : PlexAuthUiState()
    data class Error(val message: String) : PlexAuthUiState()
}

class PlexStatusViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<PlexAuthUiState>(PlexAuthUiState.Idle)
    val uiState = _uiState.asStateFlow()

    // WARNING: Replace with your actual Plex app details
    private val plexAuth = PlexAuth(
        product = "Project Lumos",
        clientId = "YOUR_CLIENT_ID" // This can be a random string
    )

    fun startAuthentication() {
        viewModelScope.launch {
            try {
                val pinResponse = plexAuth.requestPin()
                val approveUrl = plexAuth.buildApproveUrl(pinResponse.code)
                _uiState.value = PlexAuthUiState.WaitingForApproval(pinResponse.code, approveUrl)

                val token = plexAuth.pollForToken(pinResponse.id)
                _uiState.value = PlexAuthUiState.Authenticated(token)

            } catch (e: Exception) {
                _uiState.value = PlexAuthUiState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }
}
