package com.example.kuit7.data.api

import com.example.kuit7.data.dto.PostDto
import retrofit2.http.GET
import retrofit2.http.Query

interface PostApiService{
    @GET(value="/posts")
    suspend fun getPosts(@Query(value="userId") userId: Int?): List<PostDto>
}



