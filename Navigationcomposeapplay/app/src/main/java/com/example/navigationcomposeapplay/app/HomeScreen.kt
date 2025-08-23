package com.example.navigationcomposeapplay.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun HomeScreen(navController: NavHostController, viewModel : HomeScreenViewModel) {
val state by viewModel.homeState.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.homeNav.collect {
            route -> navController.navigate(route)
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White),
        Arrangement.Center
    ) {
        TextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, start = 12.dp, end = 12.dp),
            value = state.name,
            onValueChange = { viewModel.onInterName(it) },
            label = {
                Row() {
                    Icon(imageVector = Icons.Default.Person, contentDescription = "")
                    Text(" Enter your name")
                }
            }

        )
        TextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, start = 12.dp, end = 12.dp),
            value = state.email,
            onValueChange = { viewModel.onInterEmail(it)},
            label = {
                Row() {
                    Icon(imageVector = Icons.Default.Email, contentDescription = "")
                    Text(" Enter your Email")
                }
            }

        )
        TextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, start = 12.dp, end = 12.dp),
            value =state.phone,
            onValueChange = { viewModel.onInterPhone(it) },
            label = {
                Row() {
                    Icon(imageVector = Icons.Default.Phone, contentDescription = "")
                    Text(" Enter your Phone")
                }
            }

        )
        TextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, start = 12.dp, end = 12.dp),
            value = state.home,
            onValueChange = { viewModel.onInterHome(it)},
            label = {
                Row() {
                    Icon(imageVector = Icons.Default.Home, contentDescription = "")
                    Text(" Enter your address")
                }
            }

        )

        Button(
            modifier = Modifier.fillMaxWidth().
            padding(start = 12.dp , end = 12.dp , top= 60.dp),
            onClick = {viewModel.onClicked()}
        ) {
            Text(
                "click to start " +
                        ""
            )
        }
    }
}
