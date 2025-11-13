package com.example.exameplat.data.remote.dto

import com.example.exameplat.data.local.room.AssetEntity
import com.example.exameplat.data.model.Asset
import com.example.exameplat.data.model.AssetDetail


// DTO →

fun AssetDto.toAsset(): Asset {
    return Asset(
        id = id,
        name = name,
        symbol = symbol,
        priceUsd = priceUsd?.toDoubleOrNull(),
        changePercent24Hr = changePercent24Hr?.toDoubleOrNull()
    )
}

fun AssetDto.toAssetDetail(lastUpdatedMillis: Long?): AssetDetail {
    return AssetDetail(
        id = id,
        name = name,
        symbol = symbol,
        priceUsd = priceUsd?.toDoubleOrNull(),
        changePercent24Hr = changePercent24Hr?.toDoubleOrNull(),
        supply = supply?.toDoubleOrNull(),
        maxSupply = maxSupply?.toDoubleOrNull(),
        marketCapUsd = marketCapUsd?.toDoubleOrNull(),
        lastUpdatedMillis = lastUpdatedMillis
    )
}

// DTO → Entity (para modo offline)

fun AssetDto.toEntity(lastUpdatedMillis: Long): AssetEntity {
    return AssetEntity(
        id = id,
        name = name,
        symbol = symbol,
        priceUsd = priceUsd?.toDoubleOrNull(),
        changePercent24Hr = changePercent24Hr?.toDoubleOrNull(),
        supply = supply?.toDoubleOrNull(),
        maxSupply = maxSupply?.toDoubleOrNull(),
        marketCapUsd = marketCapUsd?.toDoubleOrNull(),
        lastUpdatedMillis = lastUpdatedMillis
    )
}

// Entity

fun AssetEntity.toAsset(): Asset {
    return Asset(
        id = id,
        name = name,
        symbol = symbol,
        priceUsd = priceUsd,
        changePercent24Hr = changePercent24Hr
    )
}

fun AssetEntity.toAssetDetail(): AssetDetail {
    return AssetDetail(
        id = id,
        name = name,
        symbol = symbol,
        priceUsd = priceUsd,
        changePercent24Hr = changePercent24Hr,
        supply = supply,
        maxSupply = maxSupply,
        marketCapUsd = marketCapUsd,
        lastUpdatedMillis = lastUpdatedMillis
    )
}
