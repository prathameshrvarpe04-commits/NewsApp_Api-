package com.example.newsapp_api_mvvm.Retrofit

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetroFitInstance {

    private const val Base_Url = "https://jsonplaceholder.typicode.com/"

    val api : ApiServices by lazy {

        val retrofit = Retrofit.Builder()
            .baseUrl(Base_Url)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        retrofit.create(ApiServices::class.java)
    }

}