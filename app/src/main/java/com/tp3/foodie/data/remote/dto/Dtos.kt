package com.tp3.foodie.data.remote.dto

data class ApiResponse<T>(val data: T, val meta: MetaDto? = null)

data class MetaDto(val page: Int, val pageSize: Int, val total: Int)

data class StoreDto(
    val name: String,
    val currency: String,
    val deliveryFee: Double,
    val defaultSize: String
)

data class CategoryDto(val id: String, val name: String)

data class DishSummaryDto(
    val id: String,
    val name: String,
    val categoryId: String,
    val categoryName: String,
    val price: Double,
    val currency: String,
    val rating: Double,
    val imageUrl: String,
    val featured: Boolean,
    val popular: Boolean
)

data class SizeDto(val code: String, val label: String, val price: Double)

data class DishDetailDto(
    val id: String,
    val name: String,
    val categoryId: String,
    val categoryName: String,
    val price: Double,
    val currency: String,
    val rating: Double,
    val imageUrl: String,
    val featured: Boolean,
    val popular: Boolean,
    val description: String,
    val reviewCount: Int,
    val defaultSize: String,
    val sizes: List<SizeDto>
)