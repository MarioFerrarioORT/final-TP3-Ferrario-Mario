package com.tp3.foodie.ui.screens.detail

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.tp3.foodie.model.CartLine
import com.tp3.foodie.model.aDetalleEjemplo
import com.tp3.foodie.model.platosEjemplo

@Composable
fun DetailRoute(
    dishId: String,
    itemsCarrito: Int,
    onAddToCart: (CartLine) -> Unit,
    onCartClick: () -> Unit
) {
    val context = LocalContext.current
    val detalle = remember(dishId) {
        platosEjemplo.first { it.id == dishId }.aDetalleEjemplo()
    }
    var talla by remember { mutableStateOf("M") }
    var cantidad by remember { mutableStateOf(1) }
    var favorito by remember { mutableStateOf(false) }

    val avisoProximamente = {
        Toast.makeText(context, "Coming soon", Toast.LENGTH_SHORT).show()
    }

    DetailScreen(
        state = DetailUiState(detalle, talla, cantidad, favorito, itemsCarrito),
        onMenuClick = avisoProximamente,
        onCartClick = onCartClick,
        onTallaChange = { talla = it },
        onMenos = { if (cantidad > 1) cantidad-- },
        onMas = { cantidad++ },
        onFavoritoClick = { favorito = !favorito },
        onReviewsClick = avisoProximamente,
        onAddToCart = {
            onAddToCart(
                CartLine(
                    dishId = detalle.id,
                    name = detalle.name,
                    category = detalle.category,
                    size = talla,
                    unitPrice = detalle.precio(talla),
                    quantity = cantidad,
                    imageUrl = detalle.imageUrl
                )
            )
        }
    )
}