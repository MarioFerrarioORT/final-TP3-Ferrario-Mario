package com.tp3.foodie.data.local.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Relation

// Una línea del carrito = plato + talla (RF05)
@Entity(tableName = "cart_lines", primaryKeys = ["dishId", "size"])
data class CartLineEntity(
    val dishId: String,
    val size: String,
    val name: String,
    val category: String,
    val unitPrice: Double,
    val quantity: Int,
    val imageUrl: String
)

// Un pedido con los montos congelados al momento del Checkout (RF07)
@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val items: Int,
    val subtotal: Double,
    val deliveryFee: Double,
    val total: Double,
    val createdAt: Long
)

// Las líneas de cada pedido; si se borra el pedido, se borran sus líneas
@Entity(
    tableName = "order_lines",
    foreignKeys = [
        ForeignKey(
            entity = OrderEntity::class,
            parentColumns = ["id"],
            childColumns = ["orderId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("orderId")]
)
data class OrderLineEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val orderId: Long,
    val dishId: String,
    val name: String,
    val category: String,
    val size: String,
    val unitPrice: Double,
    val quantity: Int,
    val imageUrl: String
)

@Entity(tableName = "favorites")
data class FavoriteEntity(@PrimaryKey val dishId: String)

// Un pedido junto con sus líneas (una consulta que trae las dos tablas)
data class OrderWithLines(
    @Embedded val order: OrderEntity,
    @Relation(parentColumn = "id", entityColumn = "orderId")
    val lines: List<OrderLineEntity>
)