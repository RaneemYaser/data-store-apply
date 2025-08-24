package com.example.sheredprefranceapplay.ui.firstPage

import android.content.Context
import android.content.SharedPreferences
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import androidx.core.content.edit

class FirstPageViewModel : ViewModel(){

    private lateinit var sharedPre: SharedPreferences

    private val _firstState = MutableStateFlow(FirstPageState())
    val firstState: MutableStateFlow<FirstPageState> = _firstState

    fun initSharedPre(context: Context) {
        sharedPre = context.getSharedPreferences("my pref", Context.MODE_PRIVATE)
        val saved = sharedPre.getString("user name", "Guest") ?: "Guest"
        firstState.value = firstState.value.copy(savedName = saved)
    }
    fun onTextChange (text : String){
        firstState.value = firstState.value.copy(username = text)
    }
    fun onSavedClicked (){
        val savedClicked = firstState.value.username
        sharedPre.edit { putString("user name", savedClicked) }
        firstState.value = firstState.value.copy(savedName =savedClicked)
    }
}