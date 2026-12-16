package com.tp3.foodie.ui.screens.cart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.tp3.foodie.model.CartLine
import com.tp3.foodie.model.platosEjemplo
import com.tp3.foodie.ui.components.CartIconButton
import com.tp3.foodie.ui.components.CartLineCard
import com.tp3.foodie.ui.components.FoodieTopBar
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja
import com.tp3.foodie.ui.theme.TextoTenue

@Composable
fun CartScreen(
    state: CartUiState,
    onMenuClick: () -> Unit,
    onPestanaChange: (PestanaCarrito) -> Unit,
    onMenos: (CartLine) -> Unit,
    onMas: (CartLine) -> Unit,
    onConfirmarQuitar: () -> Unit,
    onCancelarQuitar: () -> Unit,
    onCheckout: () -> Unit
) {
    val density = LocalDensity.current
    var alturaPanel by remember { mutableStateOf(0.dp) }
    val formaEncabezado = RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)
    val activa = state.pestana == PestanaCarrito.ACTIVE
    val margenInferior = if (activa) alturaPanel + 16.dp else 24.dp

    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Column(Modifier.fillMaxSize()) {
            // ---- Encabezado  ----
            Column(
                Modifier
                    .zIndex(1f)
                    .fillMaxWidth()
                    .shadow(10.dp, formaEncabezado, clip = false,
                        ambientColor = Color(0x33000000), spotColor = Color(0x33000000))
                    .background(Color.White, formaEncabezado)
                    .statusBarsPadding()
                    .padding(bottom = 12.dp)
            ) {
                FoodieTopBar(
                    title = "Cart food",
                    onMenuClick = onMenuClick,
                    trailing = { CartIconButton(count = state.totales.items, onClick = {}) }
                )
                Spacer(Modifier.height(28.dp))
                CartTabs(state.pestana, onPestanaChange)
            }

            // ---- Contenido de la pestaña ----
            if (activa) {
                if (state.lineas.isEmpty()) {
                    EstadoVacio("Your cart is empty", Modifier.weight(1f).padding(bottom = alturaPanel))
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 39.dp, bottom = margenInferior),
                        verticalArrangement = Arrangement.spacedBy(32.dp)
                    ) {
                        items(state.lineas, key = { "${it.dishId}-${it.size}" }) { linea ->
                            CartLineCard(
                                linea = linea,
                                onMenos = { onMenos(linea) },
                                onMas = { onMas(linea) }
                            )
                        }
                    }
                }
            } else {
                if (state.pedidos.isEmpty()) {
                    EstadoVacio("No previous orders", Modifier.weight(1f))
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 39.dp, bottom = margenInferior),
                        verticalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        items(state.pedidos, key = { it.id }) { pedido -> OrderCard(pedido) }
                    }
                }
            }
        }

        // ---- Summary flotante, solo en Active ----
        if (activa) {
            SummaryPanel(
                totales = state.totales,
                puedeCheckout = state.puedeHacerCheckout,
                onCheckout = onCheckout,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .onSizeChanged { alturaPanel = with(density) { it.height.toDp() } }
            )
        }

        // ---- NAV08: confirmar antes de quitar ----
        state.lineaPorQuitar?.let { linea ->
            AlertDialog(
                onDismissRequest = onCancelarQuitar,
                title = { Text("Remove item?") },
                text = { Text("Remove ${linea.name} (${linea.size}) from your cart?") },
                confirmButton = {
                    TextButton(onClick = onConfirmarQuitar) { Text("Remove", color = Naranja) }
                },
                dismissButton = {
                    TextButton(onClick = onCancelarQuitar) { Text("Cancel") }
                }
            )
        }
    }
}

@Composable
private fun EstadoVacio(texto: String, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Text(texto, style = MaterialTheme.typography.bodyLarge, color = TextoTenue)
    }
}

private val lineasDePrueba = platosEjemplo.take(3).map {
    CartLine(it.id, it.name, it.categoryName, "M", it.price, 1, it.imageUrl)
}

@Preview(showBackground = true, widthDp = 430, heightDp = 932)
@Composable
private fun CartScreenPreview() {
    FoodieTheme {
        CartScreen(
            state = CartUiState(lineas = lineasDePrueba, deliveryFee = 2.5),
            onMenuClick = {}, onPestanaChange = {}, onMenos = {}, onMas = {},
            onConfirmarQuitar = {}, onCancelarQuitar = {}, onCheckout = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 430, heightDp = 932)
@Composable
private fun CartScreenVacioPreview() {
    FoodieTheme {
        CartScreen(
            state = CartUiState(deliveryFee = 2.5),
            onMenuClick = {}, onPestanaChange = {}, onMenos = {}, onMas = {},
            onConfirmarQuitar = {}, onCancelarQuitar = {}, onCheckout = {}
        )
    }
}