package com.example.newsapp_api_mvvm.screens

import androidx.compose.runtime.Composable
import com.example.newsapp_api_mvvm.PostViewModal.PostViewModal
import com.example.newsapp_api_mvvm.Retrofit.Post

@Composable
fun PostScreen(viewModal: PostViewModal){

    val posts = viewModal.post

    PostList(posts = posts)

}