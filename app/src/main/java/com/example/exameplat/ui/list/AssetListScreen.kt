package com.example.exameplat.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.exameplat.data.model.Asset

@Composable
fun AssetListScreen(
    onAssetClick: (String) -> Unit
) {
    val context = LocalContext.current
    val viewModel: AssetListViewModel = viewModel(
        factory = AssetListViewModel.provideFactory(context)
    )
    val uiState = viewModel.state

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Criptomonedas",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        uiState.headerText?.let { header ->
            Text(
                text = header,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Button(
            onClick = { viewModel.onPersistOfflineClick() }
        ) {
            Text(text = "Ver offline")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (uiState.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            return
        }

        uiState.errorMessage?.let { error ->
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        if (uiState.assets.isNotEmpty()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(uiState.assets) { asset ->
                    AssetRow(
                        asset = asset,
                        onClick = { onAssetClick(asset.id) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        } else if (uiState.errorMessage == null) {
            Text(text = "No hay datos para mostrar.")
        }
    }
}

@Composable
private fun AssetRow(
    asset: Asset,
    onClick: () -> Unit
) {
    val change = asset.changePercent24Hr ?: 0.0
    val changeColor = if (change >= 0.0) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.error
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
        ) {
            Text(
                text = "${asset.name} (${asset.symbol})",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Precio: ${formatPrice(asset.priceUsd)} USD",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "24h: ${"%.2f".format(change)}%",
                style = MaterialTheme.typography.bodyMedium,
                color = changeColor
            )
        }
    }
}

private fun formatPrice(price: Double?): String {
    return if (price == null) {
        "-"
    } else {
        "%.4f".format(price)
    }
}
