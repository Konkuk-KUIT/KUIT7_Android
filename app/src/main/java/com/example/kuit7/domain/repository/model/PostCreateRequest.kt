package com.example.kuit7.domain.repository.model

import kotlinx.serialization.Serializable

@Serializable
data class PostCreateRequest(//리퀘스트를 위한 형태
    val title: String,
    val body: String,
    val userId: Int
)
