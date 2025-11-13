package com.example.exameplat.data.local.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "assets")
data class AssetEntity(
    @PrimaryKey val id: String,
    val name: String,
    val symbol: String,
    val priceUsd: Double?,
    val changePercent24Hr: Double?,
    val supply: Double?,
    val maxSupply: Double?,
    val marketCapUsd: Double?,
    val lastUpdatedMillis: Long
)
