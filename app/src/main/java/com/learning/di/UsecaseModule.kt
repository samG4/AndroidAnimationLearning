package com.learning.di

import com.learning.usecases.GalleryUsecase
import com.learning.usecases.GalleryUsecaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class UsecaseModule {
    @Binds
    @Singleton
    abstract fun bindGalleryUsecase(
        usecase: GalleryUsecaseImpl
    ): GalleryUsecase
}