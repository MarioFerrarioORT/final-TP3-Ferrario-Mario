package com.tp3.foodie.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.tp3.foodie.data.local.entity.OrderEntity
import com.tp3.foodie.data.local.entity.OrderLineEntity
import com.tp3.foodie.data.local.entity.OrderWithLines
import kotlinx.coroutines.flow.Flow

@Dao
abstract class OrderDao {

    @Transaction
    @Query("SELECT * FROM orders ORDER BY createdAt DESC")
    abstract fun observarPedidos(): Flow<List<OrderWithLines>>

    @Insert
    abstract suspend fun insertarPedido(pedido: OrderEntity): Long

    @Insert
    abstract suspend fun insertarLineas(lineas: List<OrderLineEntity>)

    @Query("DELETE FROM cart_lines")
    abstract suspend fun vaciarCarrito()

    // Checkout (RF07): todo o nada. Guarda el pedido, sus líneas y vacía el carrito.
    @Transaction
    open suspend fun confirmarPedido(pedido: OrderEntity, lineas: List<OrderLineEntity>): Long {
        val id = insertarPedido(pedido)
        insertarLineas(lineas.map { it.copy(orderId = id) })
        vaciarCarrito()
        return id
    }
}