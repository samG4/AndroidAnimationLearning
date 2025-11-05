package com.learning.ui.screens.gallery.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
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
            Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is GalleryUiState.Success -> {

            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Adaptive(minSize = 140.dp),
                modifier = modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.surface),
                contentPadding = PaddingValues(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalItemSpacing = 8.dp
            ) {
                items(
                    count = state.images.size,
                    key = { index -> state.images[index].id }
                ) { index ->
                    GalleryImageItem(
                        image = state.images[index],
                        modifier = Modifier
                            .fillMaxWidth(),
                        onClick = { }
                    )
                }
            }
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