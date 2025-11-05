package com.learning.ui.screens.gallery.view

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.learning.ui.screens.gallery.states.GalleryUiState
import com.learning.ui.screens.gallery.viewmodel.GalleryViewmodel

@Composable
fun GalleryBaseScreen(modifier: Modifier = Modifier) {
    val viewModel: GalleryViewmodel = hiltViewModel()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    GalleryScreen(state = state, modifier = modifier)
}

@Composable
fun GalleryScreen(modifier: Modifier = Modifier, state: GalleryUiState) {
    when (state) {
        GalleryUiState.Loading -> {
            Text("Loading")
        }

        is GalleryUiState.Success -> {
            Text("Success")
        }
    }
}