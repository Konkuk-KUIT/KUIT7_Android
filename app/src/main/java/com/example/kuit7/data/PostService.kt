package com.example.kuit7.data

import retrofit2.Response
import retrofit2.http.*

interface PostService {
    @GET("/posts/{id}")
    suspend fun getPostById(@Path("id") id: Int): Response<Post>

    @GET("/posts")
    suspend fun getPosts(@Query("userId") userId: Int? = null): Response<List<Post>>

    @POST("/posts")
    suspend fun createPost(@Body post: PostCreateRequest): Response<Post>

    @PATCH("/posts/{id}")
    suspend fun updatePost(
        @Path("id") id: Int,
        @Body post: PostUpdateRequest
    ): Response<Post>

    @DELETE("/posts/{id}")
    suspend fun deletePost(@Path("id") id: Int): Response<Unit>
}
