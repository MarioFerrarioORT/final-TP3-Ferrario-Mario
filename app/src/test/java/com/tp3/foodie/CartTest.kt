package com.tp3.foodie.model

import org.junit.Assert.assertEquals
import org.junit.Test

class CartTest {

    private fun linea(id: String, size: String, precio: Double, cant: Int = 1) =
        CartLine(id, "Plato $id", "Cat", size, precio, cant, "")

    @Test
    fun casoDeControl_da_3047() {
        val carrito = emptyList<CartLine>()
            .agregar(linea("d01", "M", 8.99))
            .agregar(linea("d02", "M", 11.99))
            .agregar(linea("d03", "M", 6.99))
        val t = carrito.totales(deliveryFeeTienda = 2.5)
        assertEquals(3, t.items)
        assertEquals(27.97, t.subtotal, 0.001)
        assertEquals(2.50, t.deliveryFee, 0.001)
        assertEquals(30.47, t.total, 0.001)
    }

    @Test
    fun mismoPlatoYTalla_sumaCantidades() {
        val carrito = emptyList<CartLine>()
            .agregar(linea("d01", "M", 8.99, 2))
            .agregar(linea("d01", "M", 8.99, 1))
        assertEquals(1, carrito.size)
        assertEquals(3, carrito[0].quantity)
    }

    @Test
    fun otraTalla_creaOtraLinea() {
        val carrito = emptyList<CartLine>()
            .agregar(linea("d01", "M", 8.99))
            .agregar(linea("d01", "L", 10.99))
        assertEquals(2, carrito.size)
    }

    @Test
    fun carritoVacio_deliveryCero() {
        val t = emptyList<CartLine>().totales(deliveryFeeTienda = 2.5)
        assertEquals(0.0, t.total, 0.001)
    }
}