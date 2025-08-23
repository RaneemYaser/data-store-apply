package com.example.navigationcomposeapplay.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import java.security.PrivateKey

class HomeScreenViewModel : ViewModel() {

    private val _homeState = MutableStateFlow(HomeScreenState())
    val homeState: MutableStateFlow<HomeScreenState> = _homeState

private val _homeNav = MutableSharedFlow<String>()
    val homeNav : MutableSharedFlow<String> = _homeNav

    fun onInterName (newName : String ){
     _homeState.value = _homeState.value.copy(name = newName)
    }
    fun onInterEmail (newEmail : String ){
        _homeState.value = _homeState.value.copy(email = newEmail)
    }
    fun onInterPhone (newPhone : String ){
        _homeState.value = _homeState.value.copy(phone = newPhone)
    }
    fun onInterHome (newHome: String ){
        _homeState.value = _homeState.value.copy(home = newHome)
    }
    fun onClicked (){
        viewModelScope.launch {
            val name = homeState.value.name
            val email =  homeState.value.email

            homeNav.emit("next_page/${name}/${email}")

        }
    }

}

