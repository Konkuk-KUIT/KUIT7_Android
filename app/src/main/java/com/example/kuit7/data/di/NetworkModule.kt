package com.example.kuit7.data.di

import com.example.kuit7.data.api.PostApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import javax.inject.Singleton
import retrofit2.converter.kotlinx.serialization.asConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideJSON(): Json = Json {
        ignoreUnknownKeys = true//서버로부터 JSON받을떄 DTO에 없는 필드는 무시
    }

    @Provides
    @Singleton
    fun provideRetrofit(json: Json): Retrofit =      //retrofit객체 만드는 코드
        Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(
                json.asConverterFactory("application/json".toMediaType())
            ).build()

    @Provides
    @Singleton
    fun providePostService(retrofit: Retrofit): PostApiService =
        retrofit.create(PostApiService::class.java)
}