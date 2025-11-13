package com.example.exameplat.data.model

data class AssetDetail(
    val id: String,
    val name: String,
    val symbol: String,
    val priceUsd: Double?,
    val changePercent24Hr: Double?,
    val supply: Double?,
    val maxSupply: Double?,
    val marketCapUsd: Double?,
    val lastUpdatedMillis: Long?
)
