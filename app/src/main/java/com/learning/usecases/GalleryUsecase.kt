package com.learning.usecases

import com.learning.data.datasource.remote.image.MangaImage
import com.learning.data.repository.ImageRepository
import javax.inject.Inject

interface GalleryUsecase {
    suspend fun getImages(): List<MangaImage>
}

class GalleryUsecaseImpl @Inject constructor(
    private val repository: ImageRepository
) : GalleryUsecase {
    override suspend fun getImages(): List<MangaImage> {
        return repository.getImages().map {
            it.aspectRatio = listOf(0.7f, 0.8f, 1f, 1.2f, 1.4f).random()
            it
        }
    }

}