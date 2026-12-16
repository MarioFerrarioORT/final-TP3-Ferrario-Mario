package com.tp3.foodie.data

import com.google.gson.Gson
import com.google.gson.JsonParseException
import com.google.gson.reflect.TypeToken
import com.tp3.foodie.data.mapper.toModel
import com.tp3.foodie.data.remote.dto.ApiResponse
import com.tp3.foodie.data.remote.dto.DishDetailDto
import com.tp3.foodie.data.remote.dto.DishSummaryDto
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DtoParsingTest {
    private val gson = Gson()

    @Test
    fun lista_de_platos_del_mock() {
        val json = """{"data": [{"id": "d01", "name": "Prawn Mix Salad", "categoryId": "seafood",
            "categoryName": "Seafood", "price": 8.99, "currency": "USD", "rating": 4.0,
            "imageUrl": "http://10.0.2.2:8000/images/d01.jpg", "featured": true, "popular": false}],
            "meta": {"page": 1, "pageSize": 1, "total": 3}}"""
        val tipo = object : TypeToken<ApiResponse<List<DishSummaryDto>>>() {}.type
        val respuesta: ApiResponse<List<DishSummaryDto>> = gson.fromJson(json, tipo)

        val plato = respuesta.data.first().toModel()
        assertEquals("d01", plato.id)
        assertEquals("Seafood", plato.categoryName)
        assertEquals(8.99, plato.price, 0.001)
        assertTrue(plato.featured)
        assertEquals(3, respuesta.meta?.total)
    }

    @Test
    fun detalle_con_tallas_del_mock() {
        val json = """{"data": {"id": "d01", "name": "Prawn Mix Salad", "categoryId": "seafood",
            "categoryName": "Seafood", "price": 8.99, "currency": "USD", "rating": 4.0,
            "imageUrl": "http://10.0.2.2:8000/images/d01.jpg", "featured": true, "popular": false,
            "description": "Chilled prawns.", "reviewCount": 48, "defaultSize": "M",
            "sizes": [{"code": "S", "label": "S", "price": 7.49},
                      {"code": "M", "label": "M", "price": 8.99},
                      {"code": "L", "label": "L", "price": 10.49}]}}"""
        val tipo = object : TypeToken<ApiResponse<DishDetailDto>>() {}.type
        val respuesta: ApiResponse<DishDetailDto> = gson.fromJson(json, tipo)

        val detalle = respuesta.data.toModel()
        assertEquals(3, detalle.sizes.size)
        assertEquals(10.49, detalle.precio("L"), 0.001)
        assertEquals(8.99, detalle.precio("M"), 0.001)
    }

    @Test(expected = JsonParseException::class)
    fun json_roto_lanza_error_de_parseo() {
        val tipo = object : TypeToken<ApiResponse<List<DishSummaryDto>>>() {}.type
        gson.fromJson<ApiResponse<List<DishSummaryDto>>>("""{"data": INVALID_JSON""", tipo)
    }
}