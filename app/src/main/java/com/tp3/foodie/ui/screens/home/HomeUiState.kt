package com.tp3.foodie.ui.screens.home

import com.tp3.foodie.model.Category
import com.tp3.foodie.model.Dish
import com.tp3.foodie.data.ErrorApp

data class HomeUiState(
    val destacados: List<Dish> = emptyList(),
    val populares: List<Dish> = emptyList(),
    val categorias: List<Category> = emptyList(),
    val categoriaActiva: String? = null,
    val busqueda: String = "",
    val soloFavoritos: Boolean = false,
    val cargando: Boolean = false,
    val error: ErrorApp? = null
)