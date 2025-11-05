package com.learning.ui.screens.gallery.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.learning.ui.screens.gallery.states.GalleryEvent
import com.learning.ui.screens.gallery.states.GalleryUiState
import com.learning.ui.screens.gallery.viewmodel.GalleryViewmodel

@Composable
fun GalleryBaseScreen(modifier: Modifier = Modifier) {
    val viewModel: GalleryViewmodel = hiltViewModel()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    GalleryScreen(state = state, modifier = modifier) { event ->
        viewModel.notifyEvent(event)
    }
}

@Composable
fun GalleryScreen(
    modifier: Modifier = Modifier,
    state: GalleryUiState,
    onEvent: (GalleryEvent) -> Unit
) {
    when (state) {
        GalleryUiState.Loading -> {
            Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is GalleryUiState.Success -> {
            GalleryContentScreen(modifier, state, onEvent)
        }

        is GalleryUiState.Error -> {
            Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = state.message, color = Color.Red)
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = {}) {
                        Text("Retry")
                    }
                }
            }
        }

    }
}