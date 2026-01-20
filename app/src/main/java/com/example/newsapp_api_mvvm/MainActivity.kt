package com.example.newsapp_api_mvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp_api_mvvm.PostViewModal.PostViewModal
import com.example.newsapp_api_mvvm.screens.PostScreen
import com.example.newsapp_api_mvvm.ui.theme.NewsAPP_api_MVVMTheme

class MainActivity : ComponentActivity() {

    private val myViewModal : PostViewModal by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAPP_api_MVVMTheme {

                Column() {
                    HeadersScreen()
                    PostScreen(viewModal = myViewModal )
                }



                }
            }
        }
    }

@Composable
fun HeadersScreen(){

    Column(horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth().padding(12.dp)) {

        Text(text = "TV9 Marathi" ,
            fontSize = 32.sp
            , fontWeight = FontWeight.Bold , color = Color.Blue
        )

        Text(text = "Tajya Batmya News" ,
            fontSize = 16.sp
            , fontWeight = FontWeight.Normal , color = Color.Red
        )

    }

}
