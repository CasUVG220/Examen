package com.example.exameplat.ui.list

import com.example.exameplat.data.model.Asset

data class AssetListState(
    val isLoading: Boolean = false,
    val assets: List<Asset> = emptyList(),
    val errorMessage: String? = null,
    val headerText: String? = null
)
