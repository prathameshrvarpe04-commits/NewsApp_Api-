package com.example.newsapp_api_mvvm.PostViewModal

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp_api_mvvm.Repository.PostRepository
import com.example.newsapp_api_mvvm.Retrofit.Post
import kotlinx.coroutines.launch

class PostViewModal : ViewModel() {

    val repository = PostRepository()

    var post by mutableStateOf<List<Post>>(emptyList())
        private set

    init {

        viewModelScope.launch {
            val fetechedPosts = repository.getPost()
            post = fetechedPosts }


    }

}
//n the simplest terms, your PostViewModal is the brain for your UI screen.Its job is to:1.Get the Data: It uses the PostRepository to fetch the news posts from the internet.2.Hold the Data: It stores the list of news posts in the post variable.The special mutableStateOf part means that whenever this list of posts is updated (e.g., new articles are loaded), your UI will automatically refresh to show them.So, it's the middleman that prepares and holds the data your screen needs to display.


