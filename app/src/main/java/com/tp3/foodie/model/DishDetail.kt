package com.tp3.foodie.model

data class SizeOption(val size: String, val price: Double)

data class DishDetail(
    val id: String,
    val name: String,
    val categoryId: String,
    val categoryName: String,
    val description: String,
    val imageUrl: String,
    val rating: Double,
    val sizes: List<SizeOption>
) {
    fun precio(talla: String): Double =
        sizes.firstOrNull { it.size == talla }?.price ?: sizes.first().price
}