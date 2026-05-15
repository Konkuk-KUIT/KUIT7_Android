package com.example.kuit7.domain.repository

import com.example.kuit7.domain.repository.model.Post
import com.example.kuit7.domain.repository.model.PostCreateRequest
import com.example.kuit7.domain.repository.model.PostPatchRequest

interface PostRepository {
    suspend fun getPosts(       //명세서2
        userId: Int? = null
    ): List<Post>

    suspend fun get1Post(id: Int): Post       //명세서1

    suspend fun postPost(request: PostCreateRequest): Post   //명세서3

    suspend fun patchPost(id: Int, request: PostPatchRequest): Post   //명세서4

    suspend fun deletePost(id: Int): Boolean      //명세서5
}