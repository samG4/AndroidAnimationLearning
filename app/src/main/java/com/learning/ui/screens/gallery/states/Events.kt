package com.learning.ui.screens.gallery.states

import com.learning.data.datasource.remote.image.MangaImage

sealed class GalleryEvent {
    object PullToRefresh : GalleryEvent()
    data class ImageClicked(val image: MangaImage) : GalleryEvent()
}