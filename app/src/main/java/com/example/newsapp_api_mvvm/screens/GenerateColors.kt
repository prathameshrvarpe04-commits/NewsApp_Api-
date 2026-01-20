package com.example.newsapp_api_mvvm.screens

import androidx.compose.ui.graphics.Color
import kotlin.random.Random

class GenerateColors {

    fun getRandomColor() : Color{

        val red = Random.nextInt(256)
        val blue = Random.nextInt(256)
        val green = Random.nextInt(256)

        return Color(red, green , blue)

    }

}