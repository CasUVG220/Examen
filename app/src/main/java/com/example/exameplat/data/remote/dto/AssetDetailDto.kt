package com.example.exameplat.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AssetDetailResponseDto(
    @SerialName("data") val data: AssetDto
)
