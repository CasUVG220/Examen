package com.example.exameplat.ui.detail

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.exameplat.core.RepositoryProvider
import com.example.exameplat.data.repository.AssetRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class AssetDetailViewModel(
    private val repository: AssetRepository,
    private val assetId: String
) : ViewModel() {

    var state by mutableStateOf(AssetDetailState())
        private set

    init {
        loadAsset()
    }

    fun loadAsset() {
        viewModelScope.launch {
            state = state.copy(
                isLoading = true,
                errorMessage = null
            )

            val result = repository.getAssetOnline(assetId)

            result.onSuccess { detail ->
                state = state.copy(
                    isLoading = false,
                    asset = detail,
                    headerText = "Viendo data más reciente",
                    errorMessage = null
                )
            }.onFailure {
                val offline = repository.getOfflineAsset(assetId).first()
                val lastSync = repository.lastSyncMillis.first()

                if (offline != null && lastSync != null) {
                    state = state.copy(
                        isLoading = false,
                        asset = offline.copy(lastUpdatedMillis = lastSync),
                        headerText = "Viendo data del ${formatMillis(lastSync)}",
                        errorMessage = null
                    )
                } else {
                    state = state.copy(
                        isLoading = false,
                        asset = null,
                        headerText = null,
                        errorMessage = "No se pudo obtener la información de este asset."
                    )
                }
            }
        }
    }

    private fun formatMillis(millis: Long): String {
        val instant = Instant.ofEpochMilli(millis)
        val zoneId = ZoneId.systemDefault()
        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
        return instant.atZone(zoneId).format(formatter)
    }

    companion object {
        fun provideFactory(context: Context, assetId: String): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val repository = RepositoryProvider.provideAssetRepository(context)
                    return AssetDetailViewModel(repository, assetId) as T
                }
            }
        }
    }
}
