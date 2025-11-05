package com.learning.ui.screens.gallery.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.learning.data.repository.ImageRepository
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
    private val _uiState = MutableStateFlow(GalleryUiState.Loading)
    val uiState: StateFlow<GalleryUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            galleryUsecase.getImages()
        }
    }
}