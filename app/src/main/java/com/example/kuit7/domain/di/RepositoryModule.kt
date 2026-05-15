package com.example.kuit7.domain.di

import com.example.kuit7.data.repositoryimpl.PostRepositoryimpl
import com.example.kuit7.domain.repository.PostRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule{
    @Binds
    @Singleton
    abstract fun bindPostRepository(impl: PostRepositoryimpl): PostRepository
}