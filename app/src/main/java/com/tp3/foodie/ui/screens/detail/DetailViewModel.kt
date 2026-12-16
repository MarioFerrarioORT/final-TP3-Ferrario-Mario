package com.tp3.foodie.ui.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tp3.foodie.data.ErrorApp
import com.tp3.foodie.data.Resultado
import com.tp3.foodie.data.repository.FoodieRepository
import com.tp3.foodie.model.DishDetail
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface DetalleEstado {
    data object Cargando : DetalleEstado
    data class Listo(val plato: DishDetail) : DetalleEstado
    data class ConError(val error: ErrorApp) : DetalleEstado
}

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repositorio: FoodieRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val dishId: String = checkNotNull(savedStateHandle["dishId"])

    private val _estado = MutableStateFlow<DetalleEstado>(DetalleEstado.Cargando)
    val estado: StateFlow<DetalleEstado> = _estado.asStateFlow()

    init { cargar() }

    fun cargar() {
        _estado.value = DetalleEstado.Cargando
        viewModelScope.launch {
            _estado.value = when (val r = repositorio.obtenerPlato(dishId)) {
                is Resultado.Exito -> DetalleEstado.Listo(r.datos)
                is Resultado.Fallo -> DetalleEstado.ConError(r.error)
            }
        }
    }
}