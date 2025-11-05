package com.learning.data.network.imageservice

import android.util.Log
import com.learning.data.datasource.remote.image.MangaImage
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess

interface ImageApiService {
    suspend fun getRemoteData(): Result<List<MangaImage>>
}

class ImageApiServiceImpl(
    private val httpClient: HttpClient
) : ImageApiService {
    companion object {
        private const val BASE_URL = "https://jsonkeeper.com/b/KEJO"
    }

    override suspend fun getRemoteData(): Result<List<MangaImage>> {
        val response: HttpResponse = httpClient.get(BASE_URL) {
            headers {
                append("Accept", "application/json")
                append("Content-Type", "application/json")
            }
        }

        if (response.status.isSuccess()) {
            val contentType = response.contentType()
            if (contentType?.match(ContentType.Application.Json) == true ||
                contentType?.match(ContentType.Text.Plain) == true
            ) {
                val data: List<MangaImage> = response.body()
                return Result.success(data)
            } else {
                return Result.failure(IllegalArgumentException("Expected JSON response but got: $contentType"))
            }
        } else {
            return Result.failure(Exception("HTTP ${response.status.value}: ${response.status.description}"))
        }
    }

}