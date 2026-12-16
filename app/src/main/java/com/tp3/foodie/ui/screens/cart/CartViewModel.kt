package com.tp3.foodie.ui.screens.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tp3.foodie.data.Resultado
import com.tp3.foodie.data.repository.FoodieRepository
import com.tp3.foodie.model.CartLine
import com.tp3.foodie.model.Order
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CartDatos(
    val lineas: List<CartLine> = emptyList(),
    val pedidos: List<Order> = emptyList(),
    val deliveryFee: Double? = null      // null = todavía no se leyó /v1/store
)

@HiltViewModel
class CartViewModel @Inject constructor(
    private val repositorio: FoodieRepository
) : ViewModel() {

    private val deliveryFee = MutableStateFlow<Double?>(null)

    // Une tres fuentes: carrito (Room), pedidos (Room) y envío (servidor)
    val datos: StateFlow<CartDatos> = combine(
        repositorio.carrito,
        repositorio.pedidos,
        deliveryFee
    ) { lineas, pedidos, fee -> CartDatos(lineas, pedidos, fee) }
        .stateIn(viewModelScope, SharingStarted.Eagerly, CartDatos())

    init { cargarTienda() }

    // RF06: el envío sale de GET /v1/store. Si ya lo tenemos, no se vuelve a pedir.
    fun cargarTienda() {
        if (deliveryFee.value != null) return
        viewModelScope.launch {
            val r = repositorio.obtenerTienda()
            if (r is Resultado.Exito) deliveryFee.value = r.datos.deliveryFee
        }
    }

    fun agregar(linea: CartLine) {
        viewModelScope.launch { repositorio.agregarAlCarrito(linea) }
    }

    fun cambiarCantidad(linea: CartLine, cantidad: Int) {
        viewModelScope.launch { repositorio.cambiarCantidad(linea.dishId, linea.size, cantidad) }
    }

    fun quitar(linea: CartLine) {
        viewModelScope.launch { repositorio.quitarDelCarrito(linea.dishId, linea.size) }
    }

    // RF07: sin el envío leído no se confirma, para no congelar un monto incorrecto
    fun confirmarPedido() {
        val fee = deliveryFee.value ?: return
        viewModelScope.launch { repositorio.confirmarPedido(fee) }
    }
}