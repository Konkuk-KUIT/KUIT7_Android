package com.example.kuit7.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kuit7.data.Post

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostScreen(viewModel: PostViewModel) {
    val posts by viewModel.posts.collectAsState()
    val error by viewModel.error.collectAsState()
    val currentPost by viewModel.currentPost.collectAsState()

    var showCreateDialog by remember { mutableStateOf(false) }
    var postToEdit by remember { mutableStateOf<Post?>(null) }

    LaunchedEffect(Unit) {
        viewModel.fetchPosts()
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("JSONPlaceholder Posts") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showCreateDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Post")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            error?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(8.dp)
                )
                Button(onClick = { viewModel.clearError() }, modifier = Modifier.padding(horizontal = 8.dp)) {
                    Text("Clear Error")
                }
            }

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(posts) { post ->
                    PostItem(
                        post = post,
                        onClick = { viewModel.fetchPostById(post.id) },
                        onEdit = { postToEdit = post },
                        onDelete = { viewModel.deletePost(post.id) }
                    )
                    HorizontalDivider()
                }
            }
        }

        if (showCreateDialog) {
            PostDialog(
                onDismiss = { showCreateDialog = false },
                onConfirm = { title, body ->
                    viewModel.createPost(title, body, 1)
                    showCreateDialog = false
                }
            )
        }

        postToEdit?.let { post ->
            PostDialog(
                titleInitial = post.title,
                bodyInitial = post.body,
                onDismiss = { postToEdit = null },
                onConfirm = { title, body ->
                    viewModel.updatePost(post.id, title, body)
                    postToEdit = null
                }
            )
        }

        currentPost?.let { post ->
            AlertDialog(
                onDismissRequest = { viewModel.clearCurrentPost() },
                title = { Text(post.title) },
                text = {
                    Column {
                        Text(
                            text = "User ID: ${post.userId}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = post.body)
                    }
                },
                confirmButton = {
                    Button(onClick = { viewModel.clearCurrentPost() }) {
                        Text("닫기")
                    }
                }
            )
        }
    }
}

@Composable
fun PostItem(
    post: Post,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = "ID: ${post.id}", style = MaterialTheme.typography.labelSmall)
            Text(text = post.title, style = MaterialTheme.typography.titleMedium)
        }
        IconButton(onClick = onEdit) {
            Icon(Icons.Default.Edit, contentDescription = "Edit")
        }
        IconButton(onClick = onDelete) {
            Icon(Icons.Default.Delete, contentDescription = "Delete")
        }
    }
}

@Composable
fun PostDialog(
    titleInitial: String = "",
    bodyInitial: String = "",
    onDismiss: () -> Unit,
    onConfirm: (String, String) -> Unit
) {
    var title by remember { mutableStateOf(titleInitial) }
    var body by remember { mutableStateOf(bodyInitial) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (titleInitial.isEmpty()) "게시글 작성" else "게시글 수정") },
        text = {
            Column {
                TextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("제목") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                TextField(
                    value = body,
                    onValueChange = { body = it },
                    label = { Text("내용") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(title, body) }) {
                Text("확인")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("취소")
            }
        }
    )
}
