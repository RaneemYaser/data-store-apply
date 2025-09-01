package com.example.datastoreapplay.firstPage

import android.content.Context
  import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class  DataStoreManager (context: Context){
    private val Context.dataStore :  DataStore<Preferences> by preferencesDataStore("data")
    private val dataStore = context.dataStore

    companion object{
        val KEY_VALUE = stringPreferencesKey("tasks")
    }
    suspend fun saveNotes(note :  String ) {
        dataStore.edit { file -> file[KEY_VALUE] = note
        }
    }
    fun getNotes() : Flow<String> = dataStore.data.map {
        file -> file[KEY_VALUE] ?: ""
    }
}