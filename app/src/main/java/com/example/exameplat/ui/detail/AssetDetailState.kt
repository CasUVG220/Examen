package com.example.exameplat.ui.detail

import com.example.exameplat.data.model.AssetDetail

data class AssetDetailState(
    val isLoading: Boolean = false,
    val asset: AssetDetail? = null,
    val errorMessage: String? = null,
    val headerText: String? = null // "
)
