package com.tp3.foodie.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tp3.foodie.model.CartLine
import com.tp3.foodie.model.agregar
import com.tp3.foodie.model.totalItems
import com.tp3.foodie.ui.screens.detail.DetailRoute
import com.tp3.foodie.ui.screens.splash.SplashScreen
import com.tp3.foodie.ui.screens.home.HomeRoute
import com.tp3.foodie.model.Order
import com.tp3.foodie.model.aPedido
import com.tp3.foodie.ui.screens.cart.CartRoute
@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    var carrito by remember { mutableStateOf(emptyList<CartLine>()) }
    var pedidos by remember { mutableStateOf(emptyList<Order>()) }
    val deliveryFee = 2.5

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onFinished = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeRoute(onDishClick = { id -> navController.navigate(Screen.Detail.crear(id)) })
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("dishId") { type = NavType.StringType })
        ) { entry ->
            DetailRoute(
                dishId = entry.arguments?.getString("dishId") ?: "",
                itemsCarrito = carrito.totalItems,
                onAddToCart = { carrito = carrito.agregar(it) },
                onCartClick = {
                    navController.navigate(Screen.Cart.route) {
                        popUpTo(Screen.Home.route)
                        launchSingleTop = true
                    }
                },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Screen.Cart.route) {
            CartRoute(
                lineas = carrito,
                pedidos = pedidos,
                deliveryFee = deliveryFee,
                onLineasChange = { carrito = it },
                onCheckout = {
                    val ahora = System.currentTimeMillis()
                    pedidos = listOf(
                        carrito.aPedido((pedidos.size + 1).toLong(), deliveryFee, ahora)
                    ) + pedidos
                    carrito = emptyList()
                }
            )
        }
    }


}