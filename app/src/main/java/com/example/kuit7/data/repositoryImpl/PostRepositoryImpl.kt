package com.example.kuit7.data.repositoryImpl

import com.example.kuit7.data.api.PostApiService
import com.example.kuit7.data.dto.toDomain
import com.example.kuit7.domain.repository.PostRepository
import com.example.kuit7.domain.repository.model.Post
import com.example.kuit7.domain.repository.model.PostCreateRequest
import com.example.kuit7.domain.repository.model.PostPatchRequest
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val postService: PostApiService
) : PostRepository {
    override suspend fun getPosts(userId: Int?): List<Post> { //명세서2
        val dto = postService.getPosts(userId)

        return dto.map { it.toDomain() }
    }

    override suspend fun get1Post(id: Int): Post {      //명세서1
        val dto = postService.get1Post(id)
        return dto.toDomain()
    }

    override suspend fun postPost(request: PostCreateRequest): Post {   //명세서3
        val dto = postService.postPost(request)
        return dto.toDomain()
    }

    override suspend fun patchPost(id: Int, request: PostPatchRequest): Post {  //명세서4
        val dto = postService.patchPost(id, request)
        return dto.toDomain()
    }

    override suspend fun deletePost(id: Int): Boolean {     //명세서5
        val dto = postService.deletePost(id)
        return dto.isSuccessful//성공/실패 여부를 boolean으로 반환
    }
}