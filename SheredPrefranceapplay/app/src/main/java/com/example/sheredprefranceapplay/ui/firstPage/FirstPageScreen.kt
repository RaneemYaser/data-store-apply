package com.example.sheredprefranceapplay.ui.firstPage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
 import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
 import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.getValue

@Composable
fun FirstPageScreen(viewModel: FirstPageViewModel = viewModel()) {
    val context = LocalContext.current
    viewModel.initSharedPre(context)

    val state by viewModel.firstState.collectAsState()

    Column (modifier = Modifier.fillMaxSize().
    background( MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        TextField(
            value = state.username,
            onValueChange = {viewModel.onTextChange(it)},
            label = { Text(text="user name")}
        )
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = {viewModel.onSavedClicked()}
        ) {
            Text(text="save")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(text=state.savedName)
    }
}
