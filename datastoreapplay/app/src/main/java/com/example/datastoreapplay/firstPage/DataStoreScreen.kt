package com.example.datastoreapplay.firstPage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
 import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun DataStoreScreen() {
    val view: DataStoreModelView = viewModel()
val state by view.dataStoreState.collectAsState()
    Column(modifier = Modifier.fillMaxSize()
        .background(Color.White))
    {
        Box(modifier = Modifier.fillMaxWidth()) {
            TextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                value = state.newText,
                onValueChange = {
                   it -> view.onTextChange(it)
                }
            )
            Button(
                onClick = {view.savedTextClicked(state.newText)},
                modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(12.dp))  {}
        }
        Text(state.newText)
    }
}
