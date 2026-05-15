package com.example.kuit7.ui.viewmodel

import android.util.Log.e
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kuit7.domain.repository.PostRepository
import com.example.kuit7.domain.repository.model.PostCreateRequest
import com.example.kuit7.domain.repository.model.PostPatchRequest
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
    private val _uiState = MutableStateFlow<PostUiState>(PostUiState.Idle)//뷰모델 내부에서 화면 상태를 수정하는 변수
    val uiState: StateFlow<PostUiState> = _uiState.asStateFlow()//_uiState를 읽기 전용 상태로 바꿈

    fun fetchPosts(userId: Int? = null) {       //명세서2
        _uiState.value = PostUiState.Loading
        viewModelScope.launch {
            try {
                val posts = postRepository.getPosts(userId)
                _uiState.value = PostUiState.Success(posts)
            } catch (e: Exception) {
                _uiState.value = PostUiState.Error(e.message ?: "알수 없는 오류")
            }
        }
    }

    fun fetch1Post(id: Int) {     //명세서1
        _uiState.value = PostUiState.Loading
        viewModelScope.launch {
            try {
                val post = postRepository.get1Post(id)
                _uiState.value = PostUiState.onlySuccess(post)
            } catch (e: Exception) {
                _uiState.value = PostUiState.Error(e.message ?: "알수 없는 오류")
            }
        }
    }

    fun postPost(       //명세서3
        title: String,
        body: String,
        userId: Int
    ) {
        _uiState.value = PostUiState.Loading
        viewModelScope.launch {
            try {
                val post = postRepository.postPost(
                    PostCreateRequest(title, body, userId)
                )
                _uiState.value = PostUiState.onlySuccess(post)
            } catch (e: Exception) {
                _uiState.value = PostUiState.Error(e.message ?: "알수 없는 오류")
            }
        }
    }

    fun patchPost(      //명세서4
        id: Int,
        title: String?,
        body: String?
    ) {
        _uiState.value = PostUiState.Loading
        viewModelScope.launch {
            try {
                val post = postRepository.patchPost(
                    id = id,
                    request = PostPatchRequest(
                        title = title,
                        body = body
                    )
                )
                _uiState.value = PostUiState.onlySuccess(post)
            } catch (e: Exception) {
                _uiState.value = PostUiState.Error(e.message ?: "알수 없는 오류")
            }
        }
    }

    fun deletePost(     //명세서5
        id: Int
    ) {
        _uiState.value = PostUiState.Loading
        viewModelScope.launch {
            try {
                val isSuccess = postRepository.deletePost(id)
                if (isSuccess) {
                    _uiState.value = PostUiState.deleteSuccess(id)
                } else
                    PostUiState.Error("삭제 실패")
            } catch (e: Exception) {
                _uiState.value = PostUiState.Error(e.message ?: "알수 없는 오류")
            }
        }
    }
}