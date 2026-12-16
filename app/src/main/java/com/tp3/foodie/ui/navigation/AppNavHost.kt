package com.tp3.foodie.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tp3.foodie.model.totalItems
import com.tp3.foodie.ui.screens.cart.CartRoute
import com.tp3.foodie.ui.screens.cart.CartViewModel
import com.tp3.foodie.ui.screens.detail.DetailRoute
import com.tp3.foodie.ui.screens.home.HomeRoute
import com.tp3.foodie.ui.screens.splash.SplashScreen

@Composable
fun AppNavHost(cartViewModel: CartViewModel = hiltViewModel()) {
    val navController = rememberNavController()
    // Un solo CartViewModel para toda la app: Detalle y Carrito ven el mismo carrito
    val cart by cartViewModel.datos.collectAsStateWithLifecycle()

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
            HomeRoute(
                onDishClick = {
                id -> navController.navigate(Screen.Detail.crear(id))
                },
                onCartClick = {
                    navController.navigate(Screen.Cart.route) { launchSingleTop = true }
                }
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("dishId") { type = NavType.StringType })
        ) { entry ->
            DetailRoute(
                dishId = entry.arguments?.getString("dishId") ?: "",
                itemsCarrito = cart.lineas.totalItems,          // NAV06: suma de cantidades
                onAddToCart = cartViewModel::agregar,
                onCartClick = {
                    navController.navigate(Screen.Cart.route) {
                        popUpTo(Screen.Home.route)               // NAV01: atrás vuelve al Home
                        launchSingleTop = true
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Cart.route) {
            CartRoute(
                lineas = cart.lineas,
                pedidos = cart.pedidos,
                deliveryFee = cart.deliveryFee,
                onCambiarCantidad = cartViewModel::cambiarCantidad,
                onQuitar = cartViewModel::quitar,
                onCheckout = cartViewModel::confirmarPedido,
                onAbierto = cartViewModel::cargarTienda
            )
        }
    }
}