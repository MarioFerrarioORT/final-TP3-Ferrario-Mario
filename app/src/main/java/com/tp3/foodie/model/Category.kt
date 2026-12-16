package com.tp3.foodie.model
data class Category(val id: String, val name: String)

val categoriasEjemplo = listOf(
    Category("vegetarian", "Vegetarian"),
    Category("fast_food", "Fast Food"),
    Category("ice_cream", "Ice Cream")
)