package com.example.shoopMIHS

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.shoopMIHS.ui.screen.BasicInfoScreen
import com.example.shoopMIHS.ui.screen.DaftarProdukScreen
import com.example.shoopMIHS.ui.screen.DetailProductScreen
import com.example.shoopMIHS.ui.screen.HubungiKamiScreen
import com.example.shoopMIHS.ui.theme.MIHSshoopTheme
import com.example.shoopMIHS.ui.viewmodel.ProductViewModel

/** Main entry activity hosting the MVVM product catalog and navigation graph. */
class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MIHSshoopTheme {
                val navController = rememberNavController()
                val productViewModel: ProductViewModel = viewModel()

                NavHost(
                    navController = navController,
                    startDestination = "daftar_produk"
                ) {
                    composable("daftar_produk") {
                        DaftarProdukScreen(
                            navController = navController,
                            viewModel = productViewModel
                        )
                    }
                    composable(
                        route = "detail/{productId}",
                        arguments = listOf(navArgument("productId") {
                            type = NavType.IntType
                        })
                    ) { backStackEntry ->
                        val productId = backStackEntry.arguments?.getInt("productId") ?: 0
                        DetailProductScreen(
                            productId = productId,
                            navController = navController,
                            viewModel = productViewModel
                        )
                    }
                    composable("hubungi_kami") {
                        HubungiKamiScreen(navController = navController)
                    }
                    composable("basic_info") {
                        BasicInfoScreen(
                            onNavigateToForm = {
                                navController.navigate("hubungi_kami")
                            }
                        )
                    }
                }
            }
        }
    }
}

