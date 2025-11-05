package com.learning.di

import com.learning.data.network.imageservice.ImageApiService
import com.learning.data.network.imageservice.ImageApiServiceImpl
import com.learning.data.network.service.TempApiService
import com.learning.data.network.service.TempApiServiceImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideJson(): Json {
        return Json {
            ignoreUnknownKeys = true
            coerceInputValues = true
        }
    }

    @Provides
    @Singleton
    fun provideHttpClient(json: Json): HttpClient {
        return HttpClient(Android) {
            install(ContentNegotiation) {
                json(json, ContentType.Application.Json)
                json(json, ContentType.Text.Plain)
            }
            install(Logging) {
                logger = Logger.ANDROID
                level = LogLevel.BODY
            }
        }
    }

    @Provides
    @Singleton
    fun provideTempApiService(httpClient: HttpClient): TempApiService {
        return TempApiServiceImpl(httpClient)
    }

    @Provides
    @Singleton
    fun provideImageApiService(httpClient: HttpClient): ImageApiService {
        return ImageApiServiceImpl(httpClient)
    }
}