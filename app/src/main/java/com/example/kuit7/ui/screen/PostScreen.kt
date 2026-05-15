package com.example.kuit7.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.kuit7.ui.state.PostUiState
import com.example.kuit7.ui.viewmodel.PostViewmodel


@Composable
fun PostScreen(modifier: Modifier = Modifier, viewmodel: PostViewmodel = hiltViewModel()) {
    val uiState by viewmodel.uiState.collectAsStateWithLifecycle()
    
    // 조회 및 필터 상태
    var postIdText by remember { mutableStateOf("") }
    var userIdFilterText by remember { mutableStateOf("") }
    
    // 등록 상태
    var newPostTitle by remember { mutableStateOf("") }
    var newPostBody by remember { mutableStateOf("") }
    var newPostUserId by remember { mutableStateOf("") }
    
    // 수정 상태
    var updatePostId by remember { mutableStateOf("") }
    var updatePostTitle by remember { mutableStateOf("") }
    var updatePostBody by remember { mutableStateOf("") }
    
    // 삭제 상태
    var deletePostId by remember { mutableStateOf("") }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        
        Row {
            Button(onClick = { viewmodel.fetchPosts() }) {
                Text("전체 조회")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            TextField(
                value = postIdText,
                onValueChange = { postIdText = it },
                label = { Text("Post ID") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                postIdText.toIntOrNull()?.let { viewmodel.fetchPostById(it) }
            }) {
                Text("단일 조회")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            TextField(
                value = userIdFilterText,
                onValueChange = { userIdFilterText = it },
                label = { Text("User ID 필터") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                userIdFilterText.toIntOrNull()?.let { viewmodel.fetchPosts(it) }
            }) {
                Text("User로 필터")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 등록 UI
        TextField(
            value = newPostTitle,
            onValueChange = { newPostTitle = it },
            label = { Text("등록 제목") },
            modifier = Modifier.padding(bottom = 4.dp)
        )
        TextField(
            value = newPostBody,
            onValueChange = { newPostBody = it },
            label = { Text("등록 내용") },
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Row {
            TextField(
                value = newPostUserId,
                onValueChange = { newPostUserId = it },
                label = { Text("등록 작성자 ID") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                val uid = newPostUserId.toIntOrNull()
                if (uid != null && newPostTitle.isNotBlank() && newPostBody.isNotBlank()) {
                    viewmodel.registerPost(newPostTitle, newPostBody, uid)
                }
            }) {
                Text("게시글 등록")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 수정 UI
        TextField(
            value = updatePostTitle,
            onValueChange = { updatePostTitle = it },
            label = { Text("수정 제목 (선택)") },
            modifier = Modifier.padding(bottom = 4.dp)
        )
        TextField(
            value = updatePostBody,
            onValueChange = { updatePostBody = it },
            label = { Text("수정 내용 (선택)") },
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Row {
            TextField(
                value = updatePostId,
                onValueChange = { updatePostId = it },
                label = { Text("수정할 Post ID") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                val id = updatePostId.toIntOrNull()
                if (id != null) {
                    val title = if (updatePostTitle.isBlank()) null else updatePostTitle
                    val body = if (updatePostBody.isBlank()) null else updatePostBody
                    viewmodel.updatePost(id, title, body)
                }
            }) {
                Text("게시글 수정")
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))

        // 삭제 UI
        Row {
            TextField(
                value = deletePostId,
                onValueChange = { deletePostId = it },
                label = { Text("삭제할 Post ID") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                deletePostId.toIntOrNull()?.let { viewmodel.deletePost(it) }
            }) {
                Text("게시글 삭제")
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Box(modifier = Modifier.weight(1f)) {
            when (val state = uiState) {
                PostUiState.Idle -> {
                    Text("버튼을 눌러주세요")
                }

                PostUiState.Loading -> {
                    Text("로딩중입니다.")
                }

                is PostUiState.Success -> {
                    if (state.posts.isEmpty()) {
                        Text("작업 성공 (목록이 비어있거나 삭제됨)")
                    } else {
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            items(state.posts) { post ->
                                Column(modifier = Modifier.padding(bottom = 12.dp)) {
                                    Text("ID: ${post.id}", color = Color.Gray)
                                    Text("Title: ${post.title}", fontWeight = FontWeight.Bold)
                                    Text("Body: ${post.body}")
                                    Text("User ID: ${post.userId}", color = Color.Blue)
                                    Spacer(modifier = Modifier.height(8.dp))
                                    HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
                                }
                            }
                        }
                    }
                }

                is PostUiState.Error -> {
                    Text("Error: ${state.message}", color = Color.Red)
                }
            }
        }
    }
}