package com.example.kuit7.news

data class Article(
    val image: Int,
    val category: String,
    val description: String,
    val news: News,
    val createdAt: String
)