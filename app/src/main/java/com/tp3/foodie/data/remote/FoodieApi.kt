package com.tp3.foodie.data.remote

import com.tp3.foodie.data.remote.dto.ApiResponse
import com.tp3.foodie.data.remote.dto.CategoryDto
import com.tp3.foodie.data.remote.dto.DishDetailDto
import com.tp3.foodie.data.remote.dto.DishSummaryDto
import com.tp3.foodie.data.remote.dto.StoreDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface FoodieApi {

    @GET("v1/store")
    suspend fun getStore(): ApiResponse<StoreDto>

    @GET("v1/categories")
    suspend fun getCategories(): ApiResponse<List<CategoryDto>>

    @GET("v1/dishes")
    suspend fun getDishes(
        @Query("section") section: String? = null,
        @Query("q") q: String? = null,
        @Query("category") category: String? = null,
        @Query("pageSize") pageSize: Int? = null
    ): ApiResponse<List<DishSummaryDto>>

    @GET("v1/dishes/{id}")
    suspend fun getDish(@Path("id") id: String): ApiResponse<DishDetailDto>
}