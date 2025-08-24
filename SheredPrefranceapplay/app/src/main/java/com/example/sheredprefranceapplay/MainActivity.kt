package com.example.sheredprefranceapplay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.sheredprefranceapplay.ui.firstPage.FirstPageScreen
import com.example.sheredprefranceapplay.ui.theme.SheredPrefranceApplayTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SheredPrefranceApplayTheme {
                FirstPageScreen()
                }

        }
    }
}
