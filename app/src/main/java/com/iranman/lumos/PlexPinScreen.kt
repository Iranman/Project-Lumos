package com.iranman.lumos

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PlexPinScreen(vm: PlexPinViewModel) {
    val state = vm.state.collectAsState().value

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (state) {
            is PinUiState.Idle -> {
                Text("Sign in to Plex")
                Spacer(Modifier.height(12.dp))
                Button(onClick = { vm.startPinLogin() }) {
                    Text("Start")
                }
            }

            is PinUiState.RequestingCode -> {
                Text("Requesting code…")
            }

            is PinUiState.ShowCode -> {
                Text("Go to plex.tv/link")
                Spacer(Modifier.height(12.dp))
                Text("Code: ${state.code}")
            }

            is PinUiState.WaitingForApproval -> {
                Text("Go to plex.tv/link")
                Spacer(Modifier.height(12.dp))
                Text("Waiting for approval…")
            }

            is PinUiState.Approved -> {
                Text("Signed in ✅")
                Spacer(Modifier.height(12.dp))
                Button(onClick = { vm.signOut() }) {
                    Text("Sign out")
                }
            }

            is PinUiState.Error -> {
                Text("Error ❌")
                Spacer(Modifier.height(8.dp))
                Text(state.message)
                Spacer(Modifier.height(12.dp))
                Button(onClick = { vm.reset() }) {
                    Text("Try again")
                }
            }
        }
    }
}


