package com.tp3.foodie.ui.screens.cart

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.tp3.foodie.model.CartLine
import com.tp3.foodie.model.Order

@Composable
fun CartRoute(
    lineas: List<CartLine>,
    pedidos: List<Order>,
    deliveryFee: Double?,
    onCambiarCantidad: (CartLine, Int) -> Unit,
    onQuitar: (CartLine) -> Unit,
    onCheckout: () -> Unit,
    onAbierto: () -> Unit
) {
    val context = LocalContext.current
    var pestana by rememberSaveable { mutableStateOf(PestanaCarrito.ACTIVE) }
    var porQuitar by remember { mutableStateOf<CartLine?>(null) }

    // Al abrir el carrito, si el envío no se pudo leer antes, se vuelve a pedir
    LaunchedEffect(Unit) { onAbierto() }

    CartScreen(
        state = CartUiState(
            pestana = pestana,
            lineas = lineas,
            pedidos = pedidos,
            deliveryFee = deliveryFee ?: 0.0,
            lineaPorQuitar = porQuitar,
            tiendaLista = deliveryFee != null
        ),
        onMenuClick = { Toast.makeText(context, "Coming soon", Toast.LENGTH_SHORT).show() },
        onPestanaChange = { pestana = it },
        onMenos = { linea ->
            if (linea.quantity > 1) onCambiarCantidad(linea, linea.quantity - 1)
            else porQuitar = linea                       // NAV08: con cantidad 1 pide confirmación
        },
        onMas = { linea -> onCambiarCantidad(linea, linea.quantity + 1) },
        onConfirmarQuitar = {
            porQuitar?.let { onQuitar(it) }
            porQuitar = null
        },
        onCancelarQuitar = { porQuitar = null },
        onCheckout = onCheckout
    )
}