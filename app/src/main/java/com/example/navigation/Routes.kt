package com.example.navigation

import kotlinx.serialization.Serializable

@Serializable
data object Home

@Serializable
data class OrderDetails(
    val productName: String,
    val quantity: Int,
    val price: Double
)