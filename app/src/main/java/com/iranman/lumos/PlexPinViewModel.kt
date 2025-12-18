package com.iranman.lumos

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.iranman.lumos.shared.plex.PlexAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class PinUiState {
    data object Idle : PinUiState()
    data object RequestingCode : PinUiState()
    data class ShowCode(val code: String) : PinUiState()
    data object WaitingForApproval : PinUiState()
    data object Approved : PinUiState()
    data class Error(val message: String) : PinUiState()
}

class PlexPinViewModel(app: Application) : AndroidViewModel(app) {

    private val prefs = PlexPrefs(app.applicationContext)

    private val _state = MutableStateFlow<PinUiState>(PinUiState.Idle)
    val state: StateFlow<PinUiState> = _state

    fun startPinLogin() {
        viewModelScope.launch {
            try {
                _state.value = PinUiState.RequestingCode

                val clientId = prefs.getOrCreateClientId()
                val auth = PlexAuth(product = "Project Lumos", clientId = clientId)

                val pin = auth.requestPin() // returns (id, code)
                _state.value = PinUiState.ShowCode(pin.code)

                _state.value = PinUiState.WaitingForApproval
                val token = auth.pollForToken(pin.id)

                prefs.saveToken(token)
                _state.value = PinUiState.Approved

            } catch (e: Exception) {
                _state.value = PinUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun reset() {
        _state.value = PinUiState.Idle
    }

    fun signOut() {
        prefs.clearToken()
        _state.value = PinUiState.Idle
    }

    fun hasToken(): Boolean = !prefs.loadToken().isNullOrBlank()
}


