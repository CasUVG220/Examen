package com.example.exameplat.ui.list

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

class AssetListViewModel(
    private val repository: AssetRepository
) : ViewModel() {

    var state by mutableStateOf(AssetListState())
        private set

    init {
        loadAssets()
    }

    fun loadAssets() {
        viewModelScope.launch {
            state = state.copy(
                isLoading = true,
                errorMessage = null
            )

            val result = repository.getAssetsOnline()

            result.onSuccess { assets ->
                state = state.copy(
                    isLoading = false,
                    assets = assets,
                    headerText = "Viendo data más reciente",
                    errorMessage = null
                )
            }.onFailure {
                val offlineAssets = repository.getOfflineAssets().first()
                val lastSync = repository.lastSyncMillis.first()

                if (offlineAssets.isNotEmpty() && lastSync != null) {
                    state = state.copy(
                        isLoading = false,
                        assets = offlineAssets,
                        headerText = "Viendo data del ${formatMillis(lastSync)}",
                        errorMessage = null
                    )
                } else {
                    state = state.copy(
                        isLoading = false,
                        assets = emptyList(),
                        headerText = null,
                        errorMessage = "No se pudo obtener la información. Revisa tu conexión."
                    )
                }
            }
        }
    }

    fun onPersistOfflineClick() {
        viewModelScope.launch {
            state = state.copy(
                isLoading = true,
                errorMessage = null
            )

            val result = repository.persistAssetsOffline()

            result.onSuccess {
                val offlineAssets = repository.getOfflineAssets().first()
                val lastSync = repository.lastSyncMillis.first()

                state = state.copy(
                    isLoading = false,
                    assets = offlineAssets,
                    headerText = lastSync?.let { "Viendo data del ${formatMillis(it)}" }
                        ?: state.headerText,
                    errorMessage = null
                )
            }.onFailure {
                state = state.copy(
                    isLoading = false,
                    errorMessage = "No se pudo guardar la data offline."
                )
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
        fun provideFactory(context: Context): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val repository = RepositoryProvider.provideAssetRepository(context)
                    return AssetListViewModel(repository) as T
                }
            }
        }
    }
}
