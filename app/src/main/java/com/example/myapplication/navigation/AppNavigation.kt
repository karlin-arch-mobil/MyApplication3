package com.example.myapplication.navigation


import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.myapplication.ui.screens.FavoritesScreen
import com.example.myapplication.ui.screens.HomeScreen
import com.example.myapplication.ui.screens.product.ProductRoute
import com.example.myapplication.ui.screens.product.ProductViewModel

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ) {
        // Главный экран
        composable<HomeRoute> {
            HomeScreen(
                onProductClick = { productId ->
                    navController.navigate(ProductDetails(productId))
                },
                onFavoritesClick = {
                    navController.navigate(FavoritesRoute)
                }
            )
        }

        // Экран избранного
        composable<FavoritesRoute> {
            FavoritesScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        // Экран товара
        composable<ProductDetails> { backStackEntry ->
            val route = backStackEntry.toRoute<ProductDetails>()

            val viewModel: ProductViewModel = viewModel(
                factory = ProductViewModel.Factory(route.productId)
            )

            ProductRoute(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}