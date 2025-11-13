package com.example.exameplat.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.exameplat.ui.detail.AssetDetailScreen
import com.example.exameplat.ui.list.AssetListScreen

private object Routes {
    const val ASSET_LIST = "asset_list"
    const val ASSET_DETAIL = "asset_detail/{assetId}"

    fun assetDetail(assetId: String): String = "asset_detail/$assetId"
}

@Composable
fun AppNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Routes.ASSET_LIST
    ) {
        // Pantalla de listado de criptomonedas
        composable(Routes.ASSET_LIST) {
            AssetListScreen(
                onAssetClick = { assetId ->
                    navController.navigate(Routes.assetDetail(assetId))
                }
            )
        }

        // Pantalla de detalle de un asset
        composable(
            route = Routes.ASSET_DETAIL,
            arguments = listOf(
                navArgument("assetId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val assetId = backStackEntry.arguments?.getString("assetId")
                ?: return@composable

            AssetDetailScreen(
                assetId = assetId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
