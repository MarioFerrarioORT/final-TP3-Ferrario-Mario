package com.tp3.foodie.ui.screens.detail

import com.tp3.foodie.model.DishDetail

data class DetailUiState(
    val plato: DishDetail,
    val talla: String = "M",
    val cantidad: Int = 1,
    val esFavorito: Boolean = false,
    val itemsCarrito: Int = 0
)