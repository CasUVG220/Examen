package com.example.exameplat.data.repository

import com.example.exameplat.data.model.Asset
import com.example.exameplat.data.model.AssetDetail
import kotlinx.coroutines.flow.Flow

interface AssetRepository {

    // DataStore: cuándo fue la última vez que el usuario presionó "Ver offline"
    val lastSyncMillis: Flow<Long?>

    // -------- ONLINE --------
    // Llamadas primariamente en línea (API CoinCap)
    suspend fun getAssetsOnline(): Result<List<Asset>>
    suspend fun getAssetOnline(id: String): Result<AssetDetail>

    // -------- OFFLINE --------
    // Datos para modo offline (guardados en Room)
    fun getOfflineAssets(): Flow<List<Asset>>
    fun getOfflineAsset(id: String): Flow<AssetDetail?>

    // Acción "Ver offline": sobreescribe datos locales + actualiza fecha/hora
    suspend fun persistAssetsOffline(): Result<Unit>
}
