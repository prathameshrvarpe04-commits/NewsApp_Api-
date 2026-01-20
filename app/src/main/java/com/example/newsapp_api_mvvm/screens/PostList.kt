package com.example.newsapp_api_mvvm.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.newsapp_api_mvvm.Retrofit.Post

@Composable
fun PostList(posts: List<Post>) {

    LazyColumn{
        items(posts){
            post -> PostItem(post = post)
        }
    }

}
