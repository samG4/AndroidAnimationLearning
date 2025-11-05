package com.learning.ui.screens.gallery.states

import com.learning.data.datasource.remote.image.MangaImage

sealed class GalleryUiState {
    object Loading : GalleryUiState()
    data class Success(val images: List<MangaImage>) : GalleryUiState()
    data class Error(val message: String) : GalleryUiState()
}

sealed class GalleryEvent {
    object PullToRefresh : GalleryEvent()
}