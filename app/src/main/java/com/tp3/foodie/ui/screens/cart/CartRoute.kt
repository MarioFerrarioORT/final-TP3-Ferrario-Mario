
package com.tp3.foodie.ui.screens.cart

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.tp3.foodie.model.CartLine
import com.tp3.foodie.model.Order
import com.tp3.foodie.model.cambiarCantidad
import com.tp3.foodie.model.quitar

@Composable
fun CartRoute(
    lineas: List<CartLine>,
    pedidos: List<Order>,
    deliveryFee: Double,
    onLineasChange: (List<CartLine>) -> Unit,
    onCheckout: () -> Unit
) {
    val context = LocalContext.current
    var pestana by remember { mutableStateOf(PestanaCarrito.ACTIVE) }
    var porQuitar by remember { mutableStateOf<CartLine?>(null) }

    CartScreen(
        state = CartUiState(pestana, lineas, pedidos, deliveryFee, porQuitar),
        onMenuClick = { Toast.makeText(context, "Coming soon", Toast.LENGTH_SHORT).show() },
        onPestanaChange = { pestana = it },
        onMenos = { linea ->
            if (linea.quantity > 1) onLineasChange(lineas.cambiarCantidad(linea, linea.quantity - 1))
            else porQuitar = linea                       // NAV08: con cantidad 1 pide confirmación
        },
        onMas = { linea -> onLineasChange(lineas.cambiarCantidad(linea, linea.quantity + 1)) },
        onConfirmarQuitar = {
            porQuitar?.let { onLineasChange(lineas.quitar(it)) }
            porQuitar = null
        },
        onCancelarQuitar = { porQuitar = null },
        onCheckout = onCheckout
    )
}