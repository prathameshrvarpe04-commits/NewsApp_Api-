package com.example.newsapp_api_mvvm.Repository

import com.example.newsapp_api_mvvm.Retrofit.ApiServices
import com.example.newsapp_api_mvvm.Retrofit.Post
import com.example.newsapp_api_mvvm.Retrofit.RetroFitInstance
import retrofit2.Retrofit

class PostRepository {
//mediator between network api and ViewModal
  private val apiServices = RetroFitInstance.api

    suspend fun getPost() : List<Post>{
        return apiServices.getPosts()
    }


}