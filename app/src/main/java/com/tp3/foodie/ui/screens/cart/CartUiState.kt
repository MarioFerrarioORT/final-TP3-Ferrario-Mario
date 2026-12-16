package com.tp3.foodie.ui.screens.cart

import com.tp3.foodie.model.CartLine
import com.tp3.foodie.model.CartTotals
import com.tp3.foodie.model.Order
import com.tp3.foodie.model.totales

enum class PestanaCarrito { ACTIVE, PREVIOUS }

data class CartUiState(
    val pestana: PestanaCarrito = PestanaCarrito.ACTIVE,
    val lineas: List<CartLine> = emptyList(),
    val pedidos: List<Order> = emptyList(),
    val deliveryFee: Double = 0.0,
    val lineaPorQuitar: CartLine? = null,
    val tiendaLista: Boolean = true
) {
    val totales: CartTotals get() = lineas.totales(deliveryFee)
    // UI05: sin líneas (o sin el envío leído) el Checkout queda deshabilitado
    val puedeHacerCheckout: Boolean get() = lineas.isNotEmpty() && tiendaLista
}