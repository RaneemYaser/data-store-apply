package com.example.datastoreapplay.firstPage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class DataStoreModelView(private val dataStoreManager: DataStoreManager): ViewModel() {
    private val _dataStoreState = MutableStateFlow(DataStoreState())
    val dataStoreState : MutableStateFlow<DataStoreState> = _dataStoreState

    init {
        viewModelScope.launch {
           dataStoreManager.getNotes().collect {
               savedText ->
               dataStoreState.value = dataStoreState.value.copy(
                   newText = savedText
               )
           }
        }}
        fun onTextChange (newText : String ){
            dataStoreState.value = dataStoreState.value.copy(
                newText = newText
            )
        }
        fun savedTextClicked (newText: String){
            viewModelScope.launch{
                dataStoreManager.saveNotes(newText)
            }

        }
    }
