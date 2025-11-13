package com.example.exameplat.data.repository

import com.example.exameplat.data.local.datastore.OfflinePrefs
import com.example.exameplat.data.local.room.AssetDao
import com.example.exameplat.data.local.room.AssetEntity
import com.example.exameplat.data.model.Asset
import com.example.exameplat.data.model.AssetDetail
import com.example.exameplat.data.remote.AssetApiService
import com.example.exameplat.data.remote.dto.toAsset
import com.example.exameplat.data.remote.dto.toAssetDetail
import com.example.exameplat.data.remote.dto.toEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class AssetRepositoryImpl(
    private val api: AssetApiService,
    private val assetDao: AssetDao,
    private val offlinePrefs: OfflinePrefs
) : AssetRepository {

    override val lastSyncMillis: Flow<Long?> = offlinePrefs.lastSyncMillis



    override suspend fun getAssetsOnline(): Result<List<Asset>> {
        return runCatching {
            val dtos = api.getAssets()
            dtos.map { it.toAsset() }
        }
    }

    override suspend fun getAssetOnline(id: String): Result<AssetDetail> {
        return runCatching {
            val dto = api.getAsset(id)
            dto.toAssetDetail(lastUpdatedMillis = null)
        }
    }

    // -----------------------
    // OFFLINE (Room + DataStore)
    // -----------------------

    override fun getOfflineAssets(): Flow<List<Asset>> {
        return assetDao.getAllAssets().map { entities ->
            entities.map { it.toAsset() }
        }
    }

    override fun getOfflineAsset(id: String): Flow<AssetDetail?> {
        return assetDao.getAssetById(id).map { entity ->
            entity?.toAssetDetail()
        }
    }

    override suspend fun persistAssetsOffline(): Result<Unit> {
        return runCatching {
            withContext(Dispatchers.IO) {
                val now = System.currentTimeMillis()
                val dtos = api.getAssets()
                val entities: List<AssetEntity> = dtos.map { it.toEntity(lastUpdatedMillis = now) }

                assetDao.clearAll()
                assetDao.upsertAssets(entities)
                offlinePrefs.updateLastSyncMillis(now)
            }
        }
    }
}
