package com.tp3.foodie.ui.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Home : Screen("home")
    data object Detail : Screen("detail/{dishId}") {
        fun crear(dishId: String) = "detail/$dishId"
    }
    data object Cart : Screen("cart")
}