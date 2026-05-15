package com.example.kuit7.domain.di

import com.example.kuit7.data.repositoryImpl.PostRepositoryImpl
import com.example.kuit7.domain.repository.PostRepository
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
    abstract fun bindPostRepository(        //postrepostory필요하면 postrepository주입
        impl: PostRepositoryImpl
    ): PostRepository
}