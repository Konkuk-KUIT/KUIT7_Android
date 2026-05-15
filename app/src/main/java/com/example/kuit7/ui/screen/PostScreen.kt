package com.example.kuit7.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.kuit7.ui.state.PostUiState
import com.example.kuit7.ui.viewmodel.PostViewModel

@Composable
fun PostScreen(modifier: Modifier=Modifier, viewmodel: PostViewModel = hiltViewModel()) {
    val uiState by viewmodel.uiState.collectAsStateWithLifecycle()

    Column(modifier=Modifier.fillMaxSize()) {
        Button(onClick={viewmodel.fetchPosts()}) {
            Text("조회")
        }
        Spacer(modifier=Modifier.height(16.dp))
        when(val state=uiState){
            PostUiState.idle->{
                Text("버튼을 눌러주세요")
            }
            PostUiState.Loading->{
                Text("로딩중입니다.")
            }
            is PostUiState.Success->{
                state.posts.forEach{
                    Text(it.title)
                }
            }
            is PostUiState.Error->{
                Text(state.message)
            }
        }
    }

}