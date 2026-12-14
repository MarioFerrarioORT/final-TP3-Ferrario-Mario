package com.tp3.foodie.ui.screens.home

import com.tp3.foodie.model.Dish

data class HomeUiState(
    val destacados: List<Dish> = emptyList(),
    val populares: List<Dish> = emptyList(),
    val categorias: List<String> = emptyList(),
    val categoriaActiva: String? = null,
    val busqueda: String = "",
    val soloFavoritos: Boolean = false
)