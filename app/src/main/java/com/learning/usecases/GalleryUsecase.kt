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
        return repository.getImages()
    }

}