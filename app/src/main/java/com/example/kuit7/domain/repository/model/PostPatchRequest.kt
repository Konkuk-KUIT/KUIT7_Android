package com.example.kuit7.domain.repository.model

import kotlinx.serialization.Serializable

@Serializable
data class PostPatchRequest(
    val title: String? = null,
    val body: String? = null
)
