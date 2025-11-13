package com.example.exameplat.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AssetDto(
    @SerialName("id") val id: String,
    @SerialName("rank") val rank: String? = null,
    @SerialName("symbol") val symbol: String,
    @SerialName("name") val name: String,
    @SerialName("supply") val supply: String? = null,
    @SerialName("maxSupply") val maxSupply: String? = null,
    @SerialName("marketCapUsd") val marketCapUsd: String? = null,
    @SerialName("priceUsd") val priceUsd: String? = null,
    @SerialName("changePercent24Hr") val changePercent24Hr: String? = null
)

@Serializable
data class AssetListResponseDto(
    @SerialName("data") val data: List<AssetDto>
)
