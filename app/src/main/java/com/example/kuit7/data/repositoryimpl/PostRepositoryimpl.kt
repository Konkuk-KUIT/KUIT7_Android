package com.example.kuit7.data.repositoryimpl

import com.example.kuit7.data.api.PostApiService
import com.example.kuit7.data.dto.toDomain
import com.example.kuit7.domain.repository.PostRepository
import com.example.kuit7.domain.repository.model.Post
import jakarta.inject.Inject
import kotlin.collections.map

class PostRepositoryimpl @Inject constructor(
    private val postService: PostApiService
) : PostRepository {
    override suspend fun getPost(userId: Int?): List<Post> {
        val dto=postService.getPosts(userId)

    return dto.map{it.toDomain()}
    }


}