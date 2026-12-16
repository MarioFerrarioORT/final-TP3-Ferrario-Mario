package com.tp3.foodie.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.tp3.foodie.data.local.entity.CartLineEntity
import kotlinx.coroutines.flow.Flow

@Dao
abstract class CartDao {

    // Flow: avisa solo cada vez que el carrito cambia
    @Query("SELECT * FROM cart_lines ORDER BY rowid")
    abstract fun observarLineas(): Flow<List<CartLineEntity>>

    @Query("SELECT * FROM cart_lines ORDER BY rowid")
    abstract suspend fun obtenerLineas(): List<CartLineEntity>

    @Query("SELECT * FROM cart_lines WHERE dishId = :dishId AND size = :size")
    abstract suspend fun buscar(dishId: String, size: String): CartLineEntity?

    // Upsert = inserta si no existe, actualiza si ya existe
    @Upsert
    abstract suspend fun guardar(linea: CartLineEntity)

    // Mismo plato y talla: suma cantidades. Otra talla: línea nueva.
    @Transaction
    open suspend fun agregar(linea: CartLineEntity) {
        val existente = buscar(linea.dishId, linea.size)
        guardar(
            if (existente == null) linea
            else existente.copy(quantity = existente.quantity + linea.quantity)
        )
    }

    @Query("UPDATE cart_lines SET quantity = :cantidad WHERE dishId = :dishId AND size = :size")
    abstract suspend fun fijarCantidad(dishId: String, size: String, cantidad: Int)

    @Query("DELETE FROM cart_lines WHERE dishId = :dishId AND size = :size")
    abstract suspend fun quitar(dishId: String, size: String)
}