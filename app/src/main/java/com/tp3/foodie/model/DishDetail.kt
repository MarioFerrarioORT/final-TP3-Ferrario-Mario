package com.tp3.foodie.model

data class SizeOption(val size: String, val price: Double)

data class DishDetail(
    val id: String,
    val name: String,
    val category: String,
    val description: String,
    val imageUrl: String,
    val sizes: List<SizeOption>
) {
    fun precio(talla: String): Double =
        sizes.firstOrNull { it.size == talla }?.price ?: sizes.first().price
}

// Solo para esta etapa: arma un detalle a partir del plato de la lista.
fun Dish.aDetalleEjemplo() = DishDetail(
    id = id,
    name = name,
    category = category,
    description = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.",
    imageUrl = imageUrl,
    sizes = listOf(
        SizeOption("S", price - 2),
        SizeOption("M", price),
        SizeOption("L", price + 2)
    )
)
