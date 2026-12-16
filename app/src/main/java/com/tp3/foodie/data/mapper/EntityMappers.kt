package com.tp3.foodie.data.mapper

import com.tp3.foodie.data.local.entity.CartLineEntity
import com.tp3.foodie.data.local.entity.OrderLineEntity
import com.tp3.foodie.data.local.entity.OrderWithLines
import com.tp3.foodie.model.CartLine
import com.tp3.foodie.model.Order

fun CartLineEntity.toModel() = CartLine(
    dishId = dishId, name = name, category = category, size = size,
    unitPrice = unitPrice, quantity = quantity, imageUrl = imageUrl
)

fun CartLine.toEntity() = CartLineEntity(
    dishId = dishId, size = size, name = name, category = category,
    unitPrice = unitPrice, quantity = quantity, imageUrl = imageUrl
)

fun OrderLineEntity.toCartLine() = CartLine(
    dishId = dishId, name = name, category = category, size = size,
    unitPrice = unitPrice, quantity = quantity, imageUrl = imageUrl
)

fun CartLine.toOrderLineEntity() = OrderLineEntity(
    orderId = 0, dishId = dishId, name = name, category = category, size = size,
    unitPrice = unitPrice, quantity = quantity, imageUrl = imageUrl
)

fun OrderWithLines.toModel() = Order(
    id = order.id,
    lines = lines.map { it.toCartLine() },
    items = order.items,
    subtotal = order.subtotal,
    deliveryFee = order.deliveryFee,
    total = order.total,
    createdAt = order.createdAt
)