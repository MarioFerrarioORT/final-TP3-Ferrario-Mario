package com.tp3.foodie.ui.screens.detail

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tp3.foodie.data.ErrorApp
import com.tp3.foodie.model.CartLine
import com.tp3.foodie.ui.components.EstadoCargando
import com.tp3.foodie.ui.components.EstadoError
import com.tp3.foodie.ui.components.EstadoVacio
import com.tp3.foodie.ui.mensaje
import com.tp3.foodie.ui.theme.Fondo
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja

@Composable
fun DetailRoute(
    dishId: String,
    itemsCarrito: Int,
    onAddToCart: (CartLine) -> Unit,
    onCartClick: () -> Unit,
    onBack: () -> Unit,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val estado by viewModel.estado.collectAsStateWithLifecycle()
    val favorito by viewModel.favorito.collectAsStateWithLifecycle()

    var talla by rememberSaveable(dishId) { mutableStateOf("M") }
    var cantidad by rememberSaveable(dishId) { mutableIntStateOf(1) }


    val avisoProximamente = {
        Toast.makeText(context, "Coming soon", Toast.LENGTH_SHORT).show()
    }

    when (val e = estado) {
        DetalleEstado.Cargando -> Box(
            modifier = Modifier.fillMaxSize().background(Fondo).statusBarsPadding(),
            contentAlignment = Alignment.Center
        ) { EstadoCargando() }

        is DetalleEstado.ConError -> DetalleError(
            error = e.error,
            onReintentar = viewModel::cargar,
            onVolver = onBack
        )

        is DetalleEstado.Listo -> {
            val detalle = e.plato
            DetailScreen(
                state = DetailUiState(detalle, talla, cantidad, favorito, itemsCarrito),
                onMenuClick = avisoProximamente,
                onCartClick = onCartClick,
                onTallaChange = { talla = it },
                onMenos = { if (cantidad > 1) cantidad-- },
                onMas = { cantidad++ },
                onFavoritoClick = viewModel::alternarFavorito,
                onReviewsClick = avisoProximamente,
                onAddToCart = {
                    onAddToCart(
                        CartLine(
                            dishId = detalle.id,
                            name = detalle.name,
                            category = detalle.categoryName,
                            size = talla,
                            unitPrice = detalle.precio(talla),
                            quantity = cantidad,
                            imageUrl = detalle.imageUrl
                        )
                    )
                }
            )
        }
    }
}


@Composable
private fun DetalleError(error: ErrorApp, onReintentar: () -> Unit, onVolver: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(Fondo).statusBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
    ) {
        if (error is ErrorApp.NoEncontrado) {
            EstadoVacio(error.mensaje())
        } else {
            EstadoError(error.mensaje(), onReintentar)
        }
        TextButton(onClick = onVolver) {
            Text("Go back", color = Naranja)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DetalleErrorPreview() {
    FoodieTheme { DetalleError(ErrorApp.NoEncontrado, {}, {}) }
}