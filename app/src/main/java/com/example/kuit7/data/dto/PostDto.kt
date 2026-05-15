package com.example.kuit7.data.dto

import com.example.kuit7.domain.repository.model.Post
import kotlinx.serialization.Serializable

@Serializable
data class PostDto(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)

fun PostDto.toDomain(): Post = Post(//서버의 응답인 PostDto를 앱 내부의 객체인 Post로 바꿈
    id = id,
    userId = userId,
    title = title,
    body = body
)
