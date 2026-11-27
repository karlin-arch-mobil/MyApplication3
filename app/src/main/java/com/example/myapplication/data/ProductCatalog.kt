package com.example.myapplication.data

import com.example.myapplication.model.Product

object ProductCatalog {
    val products = listOf(
        Product(1, "Ноутбук", 50000.0, "Мощный ноутбук для работы и игр."),
        Product(2, "Смартфон", 30000.0, "Современный смартфон с хорошей камерой."),
        Product(3, "Наушники", 5000.0, "Беспроводные наушники с шумоподавлением.")
    )

    fun findById(id: Int): Product? {
        return products.find { it.id == id }
    }
}