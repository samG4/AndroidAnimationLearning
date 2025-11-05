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
import androidx.compose.material3.pulltorefresh.pullToRefresh
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.learning.ui.screens.gallery.states.GalleryEvent
import com.learning.ui.screens.gallery.states.GalleryUiState
import com.learning.ui.screens.gallery.viewmodel.GalleryViewmodel
import kotlinx.coroutines.delay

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
            var isRefreshing by remember { mutableStateOf(false) }
            val refreshState = rememberPullToRefreshState()
            val pullOffset = refreshState.distanceFraction * 120f
            Box(
                modifier = Modifier
                    .pullToRefresh(
                        isRefreshing = isRefreshing,
                        onRefresh = {
                            isRefreshing = true
                            onEvent(GalleryEvent.PullToRefresh)
                        },
                        state = refreshState
                    )
            ) {
                LazyVerticalStaggeredGrid(
                    columns = StaggeredGridCells.Adaptive(minSize = 140.dp),
                    modifier = modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.surface)
                        .graphicsLayer {
                            translationY = pullOffset
                        },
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
                CustomPullRefreshIndicator(
                    state = refreshState,
                    refreshing = isRefreshing,
                    modifier = Modifier.align(Alignment.TopCenter)
                )
            }

            if (isRefreshing) {
                LaunchedEffect(Unit) {
                    onEvent(GalleryEvent.PullToRefresh)
                    delay(1000)
                    isRefreshing = false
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