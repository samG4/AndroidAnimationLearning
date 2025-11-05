package com.learning.ui.screens.gallery.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.learning.data.repository.ImageRepository
import com.learning.ui.screens.gallery.states.GalleryEvent
import com.learning.ui.screens.gallery.states.GalleryUiState
import com.learning.usecases.GalleryUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GalleryViewmodel @Inject constructor(
    val galleryUsecase: GalleryUsecase
) : ViewModel() {
    private val _uiState: MutableStateFlow<GalleryUiState> =
        MutableStateFlow(GalleryUiState.Loading)
    val uiState: StateFlow<GalleryUiState> = _uiState.asStateFlow()

    init {
        loadImages()
    }

    private fun loadImages() {
        viewModelScope.launch {
            _uiState.value = GalleryUiState.Loading
            val data = galleryUsecase.getImages()
            when {
                data.isEmpty() -> _uiState.value = GalleryUiState.Error("Unknown error")
                else -> _uiState.value = GalleryUiState.Success(data)
            }
        }
    }

    fun notifyEvent(event: GalleryEvent) {
        when (event) {
            GalleryEvent.PullToRefresh -> {
                loadImages()
            }

            is GalleryEvent.ImageClicked -> {

            }
        }
    }
}