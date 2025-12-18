package com.iranman.lumos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.iranman.lumos.ui.theme.ProjectLumosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectLumosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PlexAuthScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PlexAuthScreen(modifier: Modifier = Modifier) {
    val vm: PlexStatusViewModel = viewModel()
    val uiState = vm.uiState.collectAsState()

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        when (uiState.value) {
            is PlexAuthUiState.Idle -> {
                Button(onClick = { vm.startAuthentication() }) {
                    Text("Start Plex Authentication")
                }
            }

            is PlexAuthUiState.WaitingForApproval -> {
                val state = uiState.value as PlexAuthUiState.WaitingForApproval
                Text("Go to plex.tv/link")
                Text("Code: ${state.code}")
            }

            is PlexAuthUiState.Authenticated -> {
                Text("Successfully authenticated!")
            }

            is PlexAuthUiState.Error -> {
                val state = uiState.value as PlexAuthUiState.Error
                Text("An error occurred:")
                Text(state.message)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProjectLumosTheme {
        PlexAuthScreen()
    }
}
