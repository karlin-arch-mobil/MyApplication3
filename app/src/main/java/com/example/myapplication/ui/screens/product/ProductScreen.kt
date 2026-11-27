package com.example.myapplication.ui.screens.product

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.model.Product

@Composable
fun ProductScreen(
    product: Product?,
    quantity: Int,
    isFavorite: Boolean,
    totalPrice: Double,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onToggleFavorite: () -> Unit,
    onBackClick: () -> Unit
) {
    if (product == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Товар не найден", style = MaterialTheme.typography.headlineSmall)
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = product.name, style = MaterialTheme.typography.headlineMedium)
        Text(text = "Цена: ${product.price} ₽", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = product.description, style = MaterialTheme.typography.bodyMedium)

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = onDecrease, enabled = quantity > 1) {
                Text("-")
            }
            Text(text = quantity.toString(), style = MaterialTheme.typography.headlineSmall)
            Button(onClick = onIncrease) {
                Text("+")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Итого: $totalPrice ₽", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onToggleFavorite,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isFavorite) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            )
        ) {
            Text(if (isFavorite) "В избранном" else "В избранное")
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(onClick = onBackClick) {
            Text("Назад")
        }
    }
}