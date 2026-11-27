package com.example.myapplication.ui.screens.product

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun ProductRoute(
    viewModel: ProductViewModel,
    onBackClick: () -> Unit
) {
    val product by viewModel.product.collectAsState()
    val quantity by viewModel.quantity.collectAsState()
    val isFavorite by viewModel.isFavorite.collectAsState()

    ProductScreen(
        product = product,
        quantity = quantity,
        isFavorite = isFavorite,
        totalPrice = viewModel.getTotalPrice(),
        onIncrease = viewModel::increaseQuantity,
        onDecrease = viewModel::decreaseQuantity,
        onToggleFavorite = viewModel::toggleFavorite,
        onBackClick = onBackClick
    )
}