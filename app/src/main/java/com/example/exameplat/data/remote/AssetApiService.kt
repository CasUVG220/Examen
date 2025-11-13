// app/src/main/java/com/example/exameplat/data/remote/AssetApiService.kt
package com.example.exameplat.data.remote

import com.example.exameplat.data.remote.dto.AssetDetailResponseDto
import com.example.exameplat.data.remote.dto.AssetDto
import com.example.exameplat.data.remote.dto.AssetListResponseDto
import io.ktor.client.call.body
import io.ktor.client.request.get

class AssetApiService(
    private val client: io.ktor.client.HttpClient = KtorClientProvider.client
) {

    // Lista de assets: GET https://rest.coincap.io/v3/assets
    suspend fun getAssets(): List<AssetDto> {
        val response: AssetListResponseDto = client
            .get("/v3/assets")
            .body()
        return response.data
    }

    // Detalle de un asset: GET https://rest.coincap.io/v3/assets/{id}
    suspend fun getAsset(id: String): AssetDto {
        val response: AssetDetailResponseDto = client
            .get("/v3/assets/$id")
            .body()
        return response.data
    }
}
