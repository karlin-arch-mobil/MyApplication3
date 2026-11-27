package com.example.myapplication.navigation


import kotlinx.serialization.Serializable

@Serializable
data object HomeRoute

@Serializable
data object FavoritesRoute

@Serializable
data class ProductDetails(val productId: Int)