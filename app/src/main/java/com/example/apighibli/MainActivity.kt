package com.example.apighibli

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import dagger.hilt.android.AndroidEntryPoint
import com.example.apighibli.ui.screens.FilmScreen
import com.example.apighibli.ui.theme.ApiGhibliTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ApiGhibliTheme {
                FilmScreen()
            }
        }
    }
}
