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

val List<CartLine>.totalItems: Int get() = sumOf { it.quantity }


data class CartTotals(
    val items: Int,
    val subtotal: Double,
    val deliveryFee: Double
) {
    val total: Double get() = subtotal + deliveryFee
}

// RF06: el costo de envío viene de la tienda (/v1/store); con el carrito vacío es 0
fun List<CartLine>.totales(deliveryFeeTienda: Double): CartTotals {
    val subtotal = sumOf { it.unitPrice * it.quantity }
    return CartTotals(
        items = totalItems,
        subtotal = subtotal,
        deliveryFee = if (isEmpty()) 0.0 else deliveryFeeTienda
    )
}

fun List<CartLine>.cambiarCantidad(linea: CartLine, nuevaCantidad: Int): List<CartLine> =
    map {
        if (it.dishId == linea.dishId && it.size == linea.size) it.copy(quantity = nuevaCantidad)
        else it
    }

fun List<CartLine>.quitar(linea: CartLine): List<CartLine> =
    filterNot { it.dishId == linea.dishId && it.size == linea.size }