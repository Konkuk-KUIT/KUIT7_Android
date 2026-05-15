package com.example.kuit7.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class CreatePostDto(
    val title: String,
    val body: String,
    val userId: Int
)
