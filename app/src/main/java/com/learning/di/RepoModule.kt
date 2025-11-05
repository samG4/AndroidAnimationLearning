package com.learning.di

import com.learning.data.repository.TempRepository
import com.learning.data.repository.TempRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindTempRepository(
        repositoryImpl: TempRepositoryImpl
    ): TempRepository
}