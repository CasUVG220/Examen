package com.example.exameplat.core

import android.content.Context
import com.example.exameplat.data.local.datastore.OfflinePrefs
import com.example.exameplat.data.local.room.AppDatabase
import com.example.exameplat.data.remote.AssetApiService
import com.example.exameplat.data.repository.AssetRepository
import com.example.exameplat.data.repository.AssetRepositoryImpl

object RepositoryProvider {

    fun provideAssetRepository(context: Context): AssetRepository {
        val db = AppDatabase.getInstance(context)
        val assetDao = db.assetDao()
        val offlinePrefs = OfflinePrefs(context)
        val apiService = AssetApiService()

        return AssetRepositoryImpl(
            api = apiService,
            assetDao = assetDao,
            offlinePrefs = offlinePrefs
        )
    }
}
