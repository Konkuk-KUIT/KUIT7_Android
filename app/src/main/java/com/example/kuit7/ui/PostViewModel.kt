package com.example.kuit7.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kuit7.data.Post
import com.example.kuit7.data.PostCreateRequest
import com.example.kuit7.data.PostUpdateRequest
import com.example.kuit7.data.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {
    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts

    private val _currentPost = MutableStateFlow<Post?>(null)
    val currentPost: StateFlow<Post?> = _currentPost

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun fetchPosts(userId: Int? = null) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.postService.getPosts(userId)
                if (response.isSuccessful) {
                    _posts.value = response.body() ?: emptyList()
                } else {
                    _error.value = "Failed to fetch posts: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun fetchPostById(id: Int) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.postService.getPostById(id)
                if (response.isSuccessful) {
                    _currentPost.value = response.body()
                } else {
                    _error.value = "Failed to fetch post: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun clearCurrentPost() {
        _currentPost.value = null
    }

    fun createPost(title: String, body: String, userId: Int) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.postService.createPost(PostCreateRequest(title, body, userId))
                if (response.isSuccessful) {
                    // Refresh posts after creation as requested
                    fetchPosts()
                } else {
                    _error.value = "Failed to create post: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun updatePost(id: Int, title: String? = null, body: String? = null) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.postService.updatePost(id, PostUpdateRequest(title, body))
                if (response.isSuccessful) {
                    val updatedPost = response.body()
                    if (updatedPost != null) {
                        _posts.value = _posts.value.map { if (it.id == id) updatedPost else it }
                        if (_currentPost.value?.id == id) {
                            _currentPost.value = updatedPost
                        }
                    }
                } else {
                    _error.value = "Failed to update post: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun deletePost(id: Int) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.postService.deletePost(id)
                if (response.isSuccessful) {
                    // Refresh posts after deletion as requested
                    fetchPosts()
                    if (_currentPost.value?.id == id) {
                        _currentPost.value = null
                    }
                } else {
                    _error.value = "Failed to delete post: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun clearError() {
        _error.value = null
    }
}
