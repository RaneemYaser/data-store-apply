package com.example.navigationcomposeapplay.nextPage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun NextPageScreen(username: String?, email: String?) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White),
                verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Text("Hi $username")
        Text("This is your email $email")
    }
}

