package com.tp3.foodie.ui.screens.home

import android.widget.Toast
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tp3.foodie.ui.components.DestinoBarra
import com.tp3.foodie.ui.debug.ScenarioDialog

@Composable
fun HomeRoute(
    onDishClick: (String) -> Unit,
    onCartClick: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val estado by viewModel.estado.collectAsStateWithLifecycle()
    var mostrarEscenarios by remember { mutableStateOf(false) }

    val aviso = { Toast.makeText(context, "Coming soon", Toast.LENGTH_SHORT).show() }

    Box(Modifier.fillMaxSize()) {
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
                    DestinoBarra.BAG -> onCartClick()
                    else -> aviso()                                             // NAV05
                }
            },
            onReintentar = viewModel::reintentar
        )

        // Zona invisible sobre el título "Home": toque largo = panel de pruebas
        Box(
            Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .size(width = 120.dp, height = 56.dp)
                .pointerInput(Unit) {
                    detectTapGestures(onLongPress = { mostrarEscenarios = true })
                }
        )
    }

    if (mostrarEscenarios) {
        ScenarioDialog(
            onDismiss = { mostrarEscenarios = false },
            onApply = { recargar ->
                mostrarEscenarios = false
                if (recargar) viewModel.reintentar()
            }
        )
    }
}