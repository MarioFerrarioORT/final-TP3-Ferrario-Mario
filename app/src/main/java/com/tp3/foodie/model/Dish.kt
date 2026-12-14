package com.tp3.foodie.model

data class Dish(
    val id: String,
    val name: String,
    val category: String,
    val price: Double,
    val imageUrl: String,
    val isFavorite: Boolean = false
)