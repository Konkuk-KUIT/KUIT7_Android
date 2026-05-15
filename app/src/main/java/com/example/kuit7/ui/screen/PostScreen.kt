package com.example.kuit7.ui.screen

import android.util.Log.i
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kuit7.ui.viewmodel.PostViewmodel
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.kuit7.ui.state.PostUiState

@Composable
fun PostScreen(
    modifier: Modifier = Modifier,
    viewmodel: PostViewmodel = hiltViewModel()
) {        //뷰모델 주입
    val uiState by viewmodel.uiState.collectAsStateWithLifecycle()//uiState값이 바뀌면 화면 다시 그림


    var inputUserId by remember { mutableStateOf("") }

    var inputId by remember { mutableStateOf("") }

    var postTitle by remember { mutableStateOf("") }
    var postBody by remember { mutableStateOf("") }
    var postUserId by remember { mutableStateOf("") }

    var patchId by remember { mutableStateOf("") }
    var patchTitle by remember { mutableStateOf("") }
    var patchBody by remember { mutableStateOf("") }

    var deleteId by remember { mutableStateOf("") }

    LazyColumn(
        modifier = modifier.fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(60.dp))
        }


        item {
            OutlinedTextField(      //명세서2
                value = inputUserId,
                onValueChange = {
                    inputUserId = it//사용자가 입력한 문자열
                },
                label = {
                    Text("userId: ")
                }
            )

            Button(
                onClick = {
                    val userId = inputUserId.toIntOrNull()    //빈칸이면 null
                    viewmodel.fetchPosts(userId)
                }
            ) {
                Text("조회")
            }
        }



        item {
            OutlinedTextField(      //명세서1
                value = inputId,
                onValueChange = {
                    inputId = it//사용자가 입력한 문자열
                },
                label = {
                    Text("id: ")
                }
            )

            Button(
                onClick = {
                    val id = inputId.toIntOrNull()
                    if (id != null)
                        viewmodel.fetch1Post(id)
                }
            ) {
                Text("단일 게시글 조회")
            }
        }




        item {
            OutlinedTextField(      //명세서3
                value = postTitle,
                onValueChange = {
                    postTitle = it//사용자가 입력한 문자열
                },
                label = {
                    Text("postTitle: ")
                }
            )
            OutlinedTextField(
                value = postBody,
                onValueChange = {
                    postBody = it//사용자가 입력한 문자열
                },
                label = {
                    Text("postBody: ")
                }
            )
            OutlinedTextField(
                value = postUserId,
                onValueChange = {
                    postUserId = it//사용자가 입력한 문자열
                },
                label = {
                    Text("postUserId: ")
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    val userId = postUserId.toIntOrNull()

                    if (userId != null) {
                        viewmodel.postPost(
                            title = postTitle,
                            body = postBody,
                            userId = userId
                        )
                    }
                }
            ) {
                Text("등록")
            }
        }




        item {
            OutlinedTextField(      //명세서4
                value = patchId,
                onValueChange = {
                    patchId = it//사용자가 입력한 문자열
                },
                label = {
                    Text("patchId: ")
                }
            )
            OutlinedTextField(
                value = patchTitle,
                onValueChange = {
                    patchTitle = it//사용자가 입력한 문자열
                },
                label = {
                    Text("patchTitle: ")
                }
            )
            OutlinedTextField(
                value = patchBody,
                onValueChange = {
                    patchBody = it//사용자가 입력한 문자열
                },
                label = {
                    Text("patchBody: ")
                }
            )

            Button(
                onClick = {
                    val id = patchId.toIntOrNull()

                    if (id != null) {
                        viewmodel.patchPost(
                            id = id,
                            title = patchTitle.ifBlank { null },//patchTitle이 비어있거나 공백이면 null
                            body = patchBody.ifBlank { null }
                        )
                    }
                }
            ) {
                Text("수정")
            }
        }

        item {
            OutlinedTextField(      //명세서5
                value = deleteId,
                onValueChange = {
                    deleteId = it//사용자가 입력한 문자열
                },
                label = {
                    Text("deleteId: ")
                }
            )

            Button(
                onClick = {
                    val id = deleteId.toIntOrNull()

                    if (id != null) {
                        viewmodel.deletePost(id)
                    }
                }
            ) {
                Text("삭제")
            }
        }



        when (val state = uiState) {
            PostUiState.Idle -> {
                item {
                    Text(
                        text = "버튼을 눌러주세요"
                    )
                }
            }

            PostUiState.Loading -> {
                item {
                    Text(
                        text = "로딩중 입니다"
                    )
                }
            }

            is PostUiState.Success -> {
                item {
                    Text(text = "성공: ${state.posts.size}개")//스마트 캐스트 state=>postUiState.Success처럼 사용
                }

                state.posts.forEach {
                    item {
                        Text(text = "userId: ${it.userId}")
                        Text(text = "id: ${it.id}")
                        Text(text = "title: ${it.title}")
                        Text(text = "body: ${it.body}")
                    }
                }
            }

            is PostUiState.onlySuccess -> {
                item {
                    Text("userid:${state.post.userId}")
                    Text("id:${state.post.id}")
                    Text("title:${state.post.title}")
                    Text("body:${state.post.body}")
                }
            }

            is PostUiState.deleteSuccess -> {
                item {
                    Text("${state.id}번 게시글이 삭제되었습니다.")
                }
            }

            is PostUiState.Error -> {
                item {
                    Text(text = "에러 발생: ${state.message}")
                }
            }
        }
    }
}