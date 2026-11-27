package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.ProductCatalog
import com.example.myapplication.ui.components.ProductCard

@Composable
fun HomeScreen(
    onProductClick: (Int) -> Unit,
    onFavoritesClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "TechStore", style = MaterialTheme.typography.headlineMedium)
        Text(text = "Каталог товаров", style = MaterialTheme.typography.titleMedium)

        Button(
            onClick = onFavoritesClick,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Text("Перейти в избранное")
        }

        LazyColumn {
            items(ProductCatalog.products) { product ->
                ProductCard(
                    product = product,
                    onClick = { onProductClick(product.id) }
                )
            }
        }
    }
}