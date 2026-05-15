package com.example.kuit7.data.api

import com.example.kuit7.data.dto.PostDto
import com.example.kuit7.domain.repository.model.Post
import com.example.kuit7.domain.repository.model.PostCreateRequest
import com.example.kuit7.domain.repository.model.PostPatchRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface PostApiService {
    @GET("/posts")      //명세서2
    suspend fun getPosts(
        @Query("userId") userId: Int? = null
    ): List<PostDto>

    @GET("/posts/{id}")     //명세서1
    suspend fun get1Post(@Path("id") id: Int): PostDto

    @POST("/posts")     //명세서3
    suspend fun postPost(
        @Body request: PostCreateRequest
    ): PostDto

    @PATCH("/posts/{id}")       //명세서4
    suspend fun patchPost(
        @Path("id") id: Int,
        @Body request: PostPatchRequest
    ): PostDto

    @DELETE("/posts/{id}")      //명세서5
    suspend fun deletePost(
        @Path("id") id: Int
    ): Response<Unit>//성송/실패 여부만 확인
}