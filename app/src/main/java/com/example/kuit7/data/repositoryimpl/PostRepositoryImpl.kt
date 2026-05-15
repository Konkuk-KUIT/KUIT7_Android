package com.example.kuit7.data.repositoryimpl

import com.example.kuit7.data.api.PostApiService
import com.example.kuit7.data.dto.CreatePostDto
import com.example.kuit7.data.dto.UpdatePostDto
import com.example.kuit7.data.dto.toDomain
import com.example.kuit7.domain.repository.model.Post
import com.example.kuit7.domain.repository.PostRepository
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val postService: PostApiService
) : PostRepository {
    override suspend fun getPost(userId: Int?): List<Post> {
        val dto = postService.getPosts(userId)

        return dto.map { it.toDomain() }
    }

    override suspend fun getPostById(id: Int): Post {
        val dto = postService.getPostById(id)

        return dto.toDomain()
    }

    override suspend fun createPost(title: String, body: String, userId: Int): Post {
        val requestDto = CreatePostDto(title, body, userId)
        val responseDto = postService.createPost(requestDto)

        return responseDto.toDomain()
    }

    override suspend fun updatePost(id: Int, title: String?, body: String?): Post {
        val requestDto = UpdatePostDto(title, body)
        val responseDto = postService.updatePost(id, requestDto)

        return responseDto.toDomain()
    }

    override suspend fun deletePost(id: Int) {
        postService.deletePost(id)
    }
}