package com.tp3.foodie.ui.screens.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tp3.foodie.R
import com.tp3.foodie.model.aDetalleEjemplo
import com.tp3.foodie.model.platosEjemplo
import com.tp3.foodie.ui.comoPrecio
import com.tp3.foodie.ui.components.CartIconButton
import com.tp3.foodie.ui.components.DishPhotoWithLeaves
import com.tp3.foodie.ui.components.FavoriteBadge
import com.tp3.foodie.ui.components.FoodieButton
import com.tp3.foodie.ui.components.FoodieTopBar
import com.tp3.foodie.ui.components.QuantityPill
import com.tp3.foodie.ui.components.SizeSelector
import com.tp3.foodie.ui.theme.Fondo
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja
import com.tp3.foodie.ui.theme.TextoTenue

@Composable
fun DetailScreen(
    state: DetailUiState,
    onMenuClick: () -> Unit,
    onCartClick: () -> Unit,
    onTallaChange: (String) -> Unit,
    onMenos: () -> Unit,
    onMas: () -> Unit,
    onFavoritoClick: () -> Unit,
    onReviewsClick: () -> Unit,
    onAddToCart: () -> Unit
) {
    val plato = state.plato
    val tipos = MaterialTheme.typography

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Box(Modifier.statusBarsPadding()) {
                FoodieTopBar(
                    title = "Food",
                    onMenuClick = onMenuClick,
                    trailing = { CartIconButton(count = state.itemsCarrito, onClick = onCartClick) }
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = padding.calculateTopPadding())
        ) {
            // ---- Contenido que hace scroll ----
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                DishPhotoWithLeaves {
                    Box(
                        Modifier
                            .size(240.dp)
                            .clip(CircleShape)
                            .background(Color.LightGray)
                    )
                }
                QuantityPill(
                    cantidad = state.cantidad,
                    onMenos = onMenos,
                    onMas = onMas,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                Spacer(Modifier.height(32.dp))

                // El padding horizontal va solo en los textos
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = plato.name,
                            style = tipos.headlineMedium.copy(fontSize = 32.sp, lineHeight = 44.sp),
                            modifier = Modifier.fillMaxWidth(0.6f)
                        )
                        Column(
                            horizontalAlignment = Alignment.End,
                            modifier = Modifier.padding(top = 10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Image(
                                    painter = painterResource(R.drawable.ic_star),
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    "(4.0)",
                                    color = Naranja,
                                    style = tipos.titleMedium.copy(fontSize = 16.sp)
                                )
                            }
                            Text(
                                "View all reviews",
                                color = TextoTenue,
                                style = tipos.bodySmall.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold),
                                modifier = Modifier.clickable(onClick = onReviewsClick)
                            )
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    SizeSelector(
                        tallas = plato.sizes.map { it.size },
                        seleccionada = state.talla,
                        onSelect = onTallaChange
                    )
                    Spacer(Modifier.height(24.dp))
                    Text(
                        plato.precio(state.talla).comoPrecio(),
                        color = Naranja,
                        style = tipos.headlineMedium.copy(fontSize = 30.sp)
                    )
                    Spacer(Modifier.height(12.dp))
                    Text("Description", style = tipos.titleMedium.copy(fontSize = 18.sp))
                    Spacer(Modifier.height(12.dp))
                    Text(
                        plato.description,
                        color = TextoTenue,
                        style = tipos.bodyMedium.copy(lineHeight = 18.sp)
                    )
                }
                // Espacio final: el último renglón puede subir por encima de los botones
                Spacer(Modifier.height(140.dp))
            }

            // ---- Botones flotando encima, con degradé ----
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Fondo.copy(alpha = 0.85f))
                        )
                    )
                    .navigationBarsPadding()
                    .padding(start = 20.dp, end = 20.dp, top = 40.dp, bottom = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(50.dp)
            ) {
                FavoriteBadge(active = state.esFavorito, size = 66.dp, onClick = onFavoritoClick)
                FoodieButton(
                    texto = "Add to cart",
                    onClick = onAddToCart,
                    modifier = Modifier
                        .weight(1f)
                        .height(66.dp),
                    estilo = tipos.labelLarge.copy(fontSize = 20.sp)
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 430, heightDp = 932)
@Composable
private fun DetailScreenPreview() {
    FoodieTheme {
        DetailScreen(
            state = DetailUiState(
                plato = platosEjemplo.first().aDetalleEjemplo(),
                cantidad = 3,
                esFavorito = true,
                itemsCarrito = 3
            ),
            onMenuClick = {}, onCartClick = {}, onTallaChange = {}, onMenos = {}, onMas = {},
            onFavoritoClick = {}, onReviewsClick = {}, onAddToCart = {}
        )
    }
}
