package com.example.kuit7.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kuit7.domain.repository.PostRepository
import com.example.kuit7.ui.state.PostUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostViewmodel @Inject constructor(
    private val postRepository: PostRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<PostUiState>(PostUiState.Idle)
    val uiState: StateFlow<PostUiState> = _uiState.asStateFlow()

    fun fetchPosts(userId: Int? = null) {
        _uiState.value = PostUiState.Loading

        viewModelScope.launch {
            try {
                val posts = postRepository.getPost(userId)
                _uiState.value = PostUiState.Success(posts)
            } catch (e: Exception) {
                _uiState.value = PostUiState.Error(e.message ?: "알 수 없는 오류")
            }
        }
    }

    fun fetchPostById(id: Int) {
        _uiState.value = PostUiState.Loading

        viewModelScope.launch {
            try {
                val post = postRepository.getPostById(id)
                _uiState.value = PostUiState.Success(listOf(post))
            } catch (e: Exception) {
                _uiState.value = PostUiState.Error(e.message ?: "알 수 없는 오류")
            }
        }
    }

    fun registerPost(title: String, body: String, userId: Int) {
        _uiState.value = PostUiState.Loading

        viewModelScope.launch {
            try {
                val post = postRepository.createPost(title, body, userId)
                _uiState.value = PostUiState.Success(listOf(post))
            } catch (e: Exception) {
                _uiState.value = PostUiState.Error(e.message ?: "등록 실패")
            }
        }
    }

    fun updatePost(id: Int, title: String?, body: String?) {
        _uiState.value = PostUiState.Loading

        viewModelScope.launch {
            try {
                val post = postRepository.updatePost(id, title, body)
                _uiState.value = PostUiState.Success(listOf(post))
            } catch (e: Exception) {
                _uiState.value = PostUiState.Error(e.message ?: "수정 실패")
            }
        }
    }

    fun deletePost(id: Int) {
        _uiState.value = PostUiState.Loading

        viewModelScope.launch {
            try {
                postRepository.deletePost(id)
                // 삭제 성공 시 빈 목록을 보여주거나 성공 메시지를 보여줌.
                // 여기서는 Success(emptyList())로 처리하여 목록을 비움.
                _uiState.value = PostUiState.Success(emptyList())
            } catch (e: Exception) {
                _uiState.value = PostUiState.Error(e.message ?: "삭제 실패")
            }
        }
    }
}