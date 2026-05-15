package com.example.kuit7.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class UpdatePostDto(
    val title: String? = null,
    val body: String? = null
)
