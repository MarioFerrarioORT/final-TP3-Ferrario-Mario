package com.tp3.foodie.model

data class CartLine(
    val dishId: String,
    val name: String,
    val category: String,
    val size: String,
    val unitPrice: Double,
    val quantity: Int,
    val imageUrl: String
)

// RF05: la línea es plato + talla. Mismo par -> suma cantidades; otra talla -> línea nueva.
fun List<CartLine>.agregar(nueva: CartLine): List<CartLine> {
    val existe = any { it.dishId == nueva.dishId && it.size == nueva.size }
    return if (existe) {
        map {
            if (it.dishId == nueva.dishId && it.size == nueva.size)
                it.copy(quantity = it.quantity + nueva.quantity)
            else it
        }
    } else this + nueva
}

// NAV06: el badge muestra la suma de cantidades, no la cantidad de líneas.
val List<CartLine>.totalItems: Int get() = sumOf { it.quantity }