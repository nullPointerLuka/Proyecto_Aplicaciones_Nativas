package com.example.tienda.models

data class Product(
    val name: String,
    val price: Double,
    val imageResId: Int,
    var quantity: Int = 1
)
