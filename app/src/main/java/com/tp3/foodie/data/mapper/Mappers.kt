package com.tp3.foodie.data.mapper

import com.tp3.foodie.data.remote.dto.CategoryDto
import com.tp3.foodie.data.remote.dto.DishDetailDto
import com.tp3.foodie.data.remote.dto.DishSummaryDto
import com.tp3.foodie.data.remote.dto.StoreDto
import com.tp3.foodie.model.Category
import com.tp3.foodie.model.Dish
import com.tp3.foodie.model.DishDetail
import com.tp3.foodie.model.SizeOption
import com.tp3.foodie.model.Store

fun StoreDto.toModel() = Store(name, currency, deliveryFee, defaultSize)

fun CategoryDto.toModel() = Category(id, name)

fun DishSummaryDto.toModel() = Dish(
    id = id, name = name, categoryId = categoryId, categoryName = categoryName,
    price = price, imageUrl = imageUrl, rating = rating,
    featured = featured, popular = popular
)

fun DishDetailDto.toModel() = DishDetail(
    id = id, name = name, categoryId = categoryId, categoryName = categoryName,
    description = description, imageUrl = imageUrl, rating = rating,
    sizes = sizes.map { SizeOption(it.code, it.price) }
)