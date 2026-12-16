package com.tp3.foodie.model

data class Dish(
    val id: String,
    val name: String,
    val categoryId: String,
    val categoryName: String,
    val price: Double,
    val imageUrl: String,
    val rating: Double = 0.0,
    val featured: Boolean = false,
    val popular: Boolean = false,
    val isFavorite: Boolean = false
)