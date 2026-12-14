package com.tp3.foodie.ui.screens.home

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.tp3.foodie.model.platosEjemplo
import com.tp3.foodie.ui.components.DestinoBarra

// TEMPORAL: guarda el estado con "remember" para poder probar la pantalla.
// En el paso del ViewModel este archivo se reemplaza por un HomeViewModel.
@Composable
fun HomeRoute(onDishClick: (String) -> Unit) {
    val context = LocalContext.current
    var platos by remember { mutableStateOf(platosEjemplo) }
    var busqueda by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf<String?>(null) }
    var soloFavoritos by remember { mutableStateOf(false) }

    val aviso = { Toast.makeText(context, "Coming soon", Toast.LENGTH_SHORT).show() }

    val visibles = platos.filter {
        (!soloFavoritos || it.isFavorite) && it.name.contains(busqueda, ignoreCase = true)
    }
    val estado = HomeUiState(
        destacados = visibles.filter { it.id in listOf("d01", "d02", "d03") },
        populares = visibles,
        categorias = listOf("Vegetarian", "Fast Food", "Ice Cream"),
        categoriaActiva = categoria,
        busqueda = busqueda,
        soloFavoritos = soloFavoritos
    )

    HomeScreen(
        state = estado,
        onBusquedaChange = { busqueda = it },
        onFiltroClick = {
            busqueda = ""
            categoria = null
        },
        onCategoriaClick = { c -> categoria = if (categoria == c) null else c },
        onDishClick = onDishClick,
        onFavoritoClick = { id ->
            platos = platos.map { if (it.id == id) it.copy(isFavorite = !it.isFavorite) else it }
        },
        onMenuClick = aviso,
        onAvatarClick = aviso,
        onBarraSelect = { destino ->
            when (destino) {
                DestinoBarra.HOME -> soloFavoritos = false
                DestinoBarra.FAVORITES -> soloFavoritos = true
                else -> aviso()
            }
        }
    )
}