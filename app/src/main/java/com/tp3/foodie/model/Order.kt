package com.tp3.foodie.model

// RF07: un pedido guarda los montos CONGELADOS. Si mañana cambia un precio o el envío,
// los pedidos anteriores no se modifican.
data class Order(
    val id: Long,
    val lines: List<CartLine>,
    val items: Int,
    val subtotal: Double,
    val deliveryFee: Double,
    val total: Double,
    val createdAt: Long
)

fun List<CartLine>.aPedido(id: Long, deliveryFeeTienda: Double, ahora: Long): Order {
    val t = totales(deliveryFeeTienda)
    return Order(id, this, t.items, t.subtotal, t.deliveryFee, t.total, ahora)
}