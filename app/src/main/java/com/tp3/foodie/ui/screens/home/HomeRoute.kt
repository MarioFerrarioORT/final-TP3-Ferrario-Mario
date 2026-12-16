package com.tp3.foodie.ui.screens.home

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.tp3.foodie.model.categoriasEjemplo
import com.tp3.foodie.model.platosEjemplo
import com.tp3.foodie.ui.components.DestinoBarra
import com.tp3.foodie.ui.normalizado

@Composable
fun HomeRoute(onDishClick: (String) -> Unit) {
    val context = LocalContext.current
    var busqueda by remember { mutableStateOf("") }
    var categoriaActiva by remember { mutableStateOf<String?>(null) }
    var soloFavoritos by remember { mutableStateOf(false) }
    var favoritos by remember { mutableStateOf(emptySet<String>()) }

    val visibles = platosEjemplo
        .map { it.copy(isFavorite = it.id in favoritos) }
        .filter { plato ->
            (categoriaActiva == null || plato.categoryId == categoriaActiva) &&
                    (busqueda.isBlank() ||
                            plato.name.normalizado().contains(busqueda.trim().normalizado())) &&
                    (!soloFavoritos || plato.isFavorite)
        }

    val aviso = { Toast.makeText(context, "Coming soon", Toast.LENGTH_SHORT).show() }

    HomeScreen(
        state = HomeUiState(
            destacados = visibles.filter { it.featured },   // section=featured
            populares = visibles.filter { it.popular },     // section=popular
            categorias = categoriasEjemplo,
            categoriaActiva = categoriaActiva,
            busqueda = busqueda,
            soloFavoritos = soloFavoritos
        ),
        onBusquedaChange = { busqueda = it },
        onFiltroClick = {
            busqueda = ""
            categoriaActiva = null
        },
        onCategoriaClick = { id ->
            categoriaActiva = if (categoriaActiva == id) null else id
        },
        onDishClick = onDishClick,
        onFavoritoClick = { id ->
            favoritos = if (id in favoritos) favoritos - id else favoritos + id
        },
        onMenuClick = aviso,
        onAvatarClick = aviso,
        onBarraSelect = { destino ->
            when (destino) {
                DestinoBarra.HOME -> { soloFavoritos = false }
                DestinoBarra.FAVORITES -> { soloFavoritos = true }   // NAV04
                else -> aviso()                                      // NAV05
            }
        }
    )
}