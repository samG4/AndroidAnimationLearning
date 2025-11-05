package com.learning.data.network.service

import io.ktor.client.HttpClient

interface TempApiService {
    suspend fun getRemoteData(): Result<*>
}

class TempApiServiceImpl(httpClient: HttpClient) : TempApiService {
    companion object {
        private const val BASE_URL = ""
    }
    override suspend fun getRemoteData(): Result<*> {
        return Result.success("")
    }

}