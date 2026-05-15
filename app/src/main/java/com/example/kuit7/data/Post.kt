package com.example.kuit7.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Post(
    @SerialName("userId") val userId: Int,
    @SerialName("id") val id: Int = 0,
    @SerialName("title") val title: String,
    @SerialName("body") val body: String
)

@Serializable
data class PostCreateRequest(
    @SerialName("title") val title: String,
    @SerialName("body") val body: String,
    @SerialName("userId") val userId: Int
)

@Serializable
data class PostUpdateRequest(
    @SerialName("title") val title: String? = null,
    @SerialName("body") val body: String? = null
)
