package com.example.crmandroid

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore("auth")
private val KEY = stringPreferencesKey("access")

class TokenStore(private val context: Context) {
    suspend fun save(token: String) {
        context.dataStore.edit { it[KEY] = token }
    }
    suspend fun get(): String? {
        val prefs = context.dataStore.data.first()
        return prefs[KEY]
    }
    suspend fun clear() {
        context.dataStore.edit { it.remove(KEY) }
    }
}
