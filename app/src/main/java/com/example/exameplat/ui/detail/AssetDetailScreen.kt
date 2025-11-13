package com.example.exameplat.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.exameplat.data.model.AssetDetail

@Composable
fun AssetDetailScreen(
    assetId: String,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    val viewModel: AssetDetailViewModel = viewModel(
        factory = AssetDetailViewModel.provideFactory(context, assetId)
    )
    val uiState = viewModel.state

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Barra
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Atrás"
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Detalle de asset",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.errorMessage != null -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = uiState.errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(onClick = { viewModel.loadAsset() }) {
                        Text(text = "Reintentar")
                    }
                }
            }

            uiState.asset != null -> {
                AssetDetailContent(
                    asset = uiState.asset,
                    headerText = uiState.headerText
                )
            }

            else -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "No hay información disponible.")
                }
            }
        }
    }
}

@Composable
private fun AssetDetailContent(
    asset: AssetDetail,
    headerText: String?
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        headerText?.let { header ->
            Text(
                text = header,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Text(
            text = "${asset.name} (${asset.symbol})",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(text = "Precio: ${formatPrice(asset.priceUsd)} USD")
                Text(
                    text = "Cambio 24h: ${
                        asset.changePercent24Hr?.let { "%.2f".format(it) } ?: "-"
                    }%"
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Supply: ${asset.supply ?: 0.0}")
                Text(text = "Max Supply: ${asset.maxSupply ?: 0.0}")
                Text(text = "Market Cap (USD): ${asset.marketCapUsd ?: 0.0}")
            }
        }
    }
}

private fun formatPrice(price: Double?): String {
    return if (price == null) "-" else "%.4f".format(price)
}
