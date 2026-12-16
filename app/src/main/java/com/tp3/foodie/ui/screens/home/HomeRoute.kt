package com.tp3.foodie.ui.screens.home

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tp3.foodie.ui.components.DestinoBarra

@Composable
fun HomeRoute(
    onDishClick: (String) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val estado by viewModel.estado.collectAsStateWithLifecycle()

    val aviso = { Toast.makeText(context, "Coming soon", Toast.LENGTH_SHORT).show() }

    HomeScreen(
        state = estado,
        onBusquedaChange = viewModel::onBusquedaChange,
        onFiltroClick = viewModel::onFiltroClick,
        onCategoriaClick = viewModel::onCategoriaClick,
        onDishClick = onDishClick,
        onFavoritoClick = viewModel::onFavoritoClick,
        onMenuClick = aviso,
        onAvatarClick = aviso,
        onBarraSelect = { destino ->
            when (destino) {
                DestinoBarra.HOME -> viewModel.onSoloFavoritos(false)
                DestinoBarra.FAVORITES -> viewModel.onSoloFavoritos(true)   // NAV04
                else -> aviso()                                             // NAV05
            }
        },
        onReintentar = viewModel::reintentar
    )
}