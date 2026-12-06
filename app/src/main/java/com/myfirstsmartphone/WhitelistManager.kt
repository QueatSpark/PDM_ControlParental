package com.myfirstsmartphone

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "parental_settings")

class WhitelistManager(private val context: Context) {
    private val WHITELIST_KEY = stringSetPreferencesKey("whitelist")

    suspend fun saveWhitelist(packageNames: Set<String>) {
        context.dataStore.edit { settings ->
            settings[WHITELIST_KEY] = packageNames
        }
    }

    suspend fun getWhitelist(): Set<String> {
        return context.dataStore.data.map { settings ->
            settings[WHITELIST_KEY] ?: emptySet()
        }.first()
    }

    suspend fun isAllowed(packageName: String): Boolean {
        return getWhitelist().contains(packageName)
    }
}