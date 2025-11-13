package com.example.exameplat.data.local.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val OFFLINE_PREFS_NAME = "offline_prefs"

private val Context.dataStore by preferencesDataStore(
    name = OFFLINE_PREFS_NAME
)

class OfflinePrefs(
    private val context: Context
) {

    private val lastSyncKey = longPreferencesKey("last_sync_millis")

    val lastSyncMillis: Flow<Long?> = context.dataStore.data.map { prefs ->
        prefs[lastSyncKey]
    }

    suspend fun updateLastSyncMillis(millis: Long) {
        context.dataStore.edit { prefs ->
            prefs[lastSyncKey] = millis
        }
    }
}
