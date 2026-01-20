package com.example.newsapp_api_mvvm.Retrofit

import retrofit2.http.GET

interface ApiServices {

    @GET("posts")
    suspend fun getPosts(): List<Post>

}