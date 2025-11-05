package com.learning.data.repository

import com.learning.data.datasource.remote.image.MangaImage
import com.learning.data.datasource.remote.image.MangaImageRemoteDataSource
import jakarta.inject.Inject

interface ImageRepository {
    suspend fun getImages(): List<MangaImage>
}

class ImageRepositoryImpl @Inject constructor(
    private val remoteDataSource: MangaImageRemoteDataSource
) : ImageRepository {
    override suspend fun getImages(): List<MangaImage> {
        val data = remoteDataSource.getRemoteData()
        if (data.isSuccess) {
            return data.getOrThrow()
        }
        return emptyList()
    }
}