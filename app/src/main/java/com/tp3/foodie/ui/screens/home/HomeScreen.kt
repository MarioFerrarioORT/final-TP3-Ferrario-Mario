package com.tp3.foodie.ui.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import com.tp3.foodie.model.platosEjemplo
import com.tp3.foodie.ui.components.*
import com.tp3.foodie.ui.theme.*
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

@Composable
fun HomeScreen(
    state: HomeUiState,
    onBusquedaChange: (String) -> Unit,
    onFiltroClick: () -> Unit,
    onCategoriaClick: (String) -> Unit,
    onDishClick: (String) -> Unit,
    onFavoritoClick: (String) -> Unit,
    onMenuClick: () -> Unit,
    onAvatarClick: () -> Unit,
    onBarraSelect: (DestinoBarra) -> Unit
) {
    val scope = rememberCoroutineScope()
    val pagerState = rememberPagerState(pageCount = { state.destacados.size })
    val listaPopulares = rememberLazyListState()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            FoodieBottomBar(
                seleccionado = if (state.soloFavoritos) DestinoBarra.FAVORITES else DestinoBarra.HOME,
                onSelect = onBarraSelect,

            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(top = padding.calculateTopPadding())
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = padding.calculateBottomPadding())
        ) {
            FoodieTopBar(
                title = "Home",
                onMenuClick = onMenuClick,
                trailing = { UserAvatar(onClick = onAvatarClick) }
            )
            Spacer(Modifier.height(40.dp))
            FoodieSearchBar(
                query = state.busqueda,
                onQueryChange = onBusquedaChange,
                onFilterClick = onFiltroClick,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            Spacer(Modifier.height(25.dp))
            Row(
                Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                state.categorias.forEachIndexed { indice, categoria ->
                    CategoryChip(
                        text = categoria,
                        background = if (indice == 0) ChipDurazno else ChipBeige,
                        selected = categoria == state.categoriaActiva,
                        onClick = { onCategoriaClick(categoria) }
                    )
                }
            }
            Spacer(Modifier.height(25.dp))

            if (state.destacados.isEmpty() && state.populares.isEmpty()) {
                Box(
                    Modifier.fillMaxWidth().height(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No results", style = MaterialTheme.typography.bodyLarge, color = TextoTenue)
                }
            } else {
                if (state.destacados.isNotEmpty()) {
                    HorizontalPager(
                        state = pagerState,
                        contentPadding = PaddingValues(horizontal = 110.dp),
                        pageSpacing = 10.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) { pagina ->
                        val plato = state.destacados[pagina]

                        val distancia = ((pagerState.currentPage - pagina) +
                                pagerState.currentPageOffsetFraction).absoluteValue.coerceIn(0f, 1f)
                        val escala = lerp(1f, 0.85f, distancia)
                        FeaturedDishCard(
                            dish = plato,
                            onClick = { onDishClick(plato.id) },
                            onFavoriteClick = { onFavoritoClick(plato.id) },
                            onNextClick = {
                                scope.launch {
                                    pagerState.animateScrollToPage(
                                        (pagerState.currentPage + 1) % state.destacados.size
                                    )
                                }
                            },
                            modifier = Modifier.graphicsLayer {
                                scaleX = escala
                                scaleY = escala
                            }
                        )
                    }
                }

                Spacer(Modifier.height(8.dp))
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Popular Items",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        "Popular Items",
                        style = MaterialTheme.typography.labelLarge.copy(fontSize = 15.sp),
                        color = Naranja,
                        modifier = Modifier.clickable {
                            scope.launch { listaPopulares.animateScrollToItem(0) }
                        }
                    )
                }
                Spacer(Modifier.height(12.dp))
                LazyRow(
                    state = listaPopulares,
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.populares, key = { it.id }) { plato ->
                        PopularDishCard(dish = plato, onClick = { onDishClick(plato.id) })
                    }
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Preview(showBackground = true, widthDp = 430, heightDp = 932)
@Composable
private fun HomeScreenPreview() {
    FoodieTheme {
        HomeScreen(
            state = HomeUiState(
                destacados = platosEjemplo.take(3),
                populares = platosEjemplo.drop(3),
                categorias = listOf("Vegetarian", "Fast Food", "Ice Cream"),
                categoriaActiva = "Vegetarian"
            ),
            onBusquedaChange = {}, onFiltroClick = {}, onCategoriaClick = {},
            onDishClick = {}, onFavoritoClick = {},
            onMenuClick = {}, onAvatarClick = {}, onBarraSelect = {}
        )
    }
}