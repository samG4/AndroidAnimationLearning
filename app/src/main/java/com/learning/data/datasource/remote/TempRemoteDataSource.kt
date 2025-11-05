package com.learning.data.datasource.remote

import com.learning.data.network.service.TempApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TempRemoteDataSource @Inject constructor(
    private val apiService: TempApiService
) {

    suspend fun getRemoteData(): Result<*> = withContext(Dispatchers.IO) {
        try {
            val questions = apiService.getRemoteData()
            Result.Success(questions)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}