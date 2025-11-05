package com.learning.data.datasource.remote.image

import com.learning.data.network.imageservice.ImageApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MangaImageRemoteDataSource @Inject constructor(
    private val apiService: ImageApiService
) {

    suspend fun getRemoteData(): Result<List<MangaImage>> {
        return withContext(Dispatchers.IO) {
            try {
                val images = apiService.getRemoteData()
                images
            } catch (e: Exception) {
                throw e
            }
        }
    }
}