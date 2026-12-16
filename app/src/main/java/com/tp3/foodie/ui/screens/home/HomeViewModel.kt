package com.tp3.foodie.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tp3.foodie.data.Resultado
import com.tp3.foodie.data.repository.FoodieRepository
import com.tp3.foodie.model.Dish
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repositorio: FoodieRepository
) : ViewModel() {

    private val _estado = MutableStateFlow(HomeUiState(cargando = true))
    val estado: StateFlow<HomeUiState> = _estado.asStateFlow()

    // Lo que devolvió el servidor, sin marcar favoritos ni filtrar
    private var destacadosApi: List<Dish> = emptyList()
    private var popularesApi: List<Dish> = emptyList()

    // RF08: los favoritos salen de Room y se actualizan solos
    private var favoritos: Set<String> = emptySet()

    private var cargaJob: Job? = null

    init {
        viewModelScope.launch {
            repositorio.favoritos.collect { ids ->
                favoritos = ids
                publicar()
            }
        }
        cargarCategorias()
        cargar()
    }

    private fun cargarCategorias() {
        viewModelScope.launch {
            val r = repositorio.obtenerCategorias()
            if (r is Resultado.Exito) _estado.update { it.copy(categorias = r.datos) }
        }
    }

    // Una sola consulta activa: si llega otra, se cancela la anterior
    private fun cargar(espera: Long = 0) {
        cargaJob?.cancel()
        cargaJob = viewModelScope.launch {
            if (espera > 0) delay(espera)
            _estado.update { it.copy(cargando = true, error = null) }
            val actual = _estado.value

            // RF02: texto y categoría viajan juntos al servidor
            val pedidoDestacados = async {
                repositorio.buscarPlatos("featured", actual.busqueda, actual.categoriaActiva)
            }
            val pedidoPopulares = async {
                repositorio.buscarPlatos("popular", actual.busqueda, actual.categoriaActiva)
            }
            val d = pedidoDestacados.await()
            val p = pedidoPopulares.await()

            if (d is Resultado.Exito && p is Resultado.Exito) {
                destacadosApi = d.datos
                popularesApi = p.datos
                _estado.update { it.copy(cargando = false, error = null) }
                publicar()
            } else {
                val error = (d as? Resultado.Fallo)?.error ?: (p as? Resultado.Fallo)?.error
                _estado.update { it.copy(cargando = false, error = error) }
            }
        }
    }

    // Arma las listas visibles: marca favoritos y aplica "solo favoritos"
    private fun publicar() {
        _estado.update { actual ->
            fun List<Dish>.visibles() = map { it.copy(isFavorite = it.id in favoritos) }
                .filter { !actual.soloFavoritos || it.isFavorite }
            actual.copy(
                destacados = destacadosApi.visibles(),
                populares = popularesApi.visibles()
            )
        }
    }

    fun onBusquedaChange(texto: String) {
        _estado.update { it.copy(busqueda = texto) }
        cargar(espera = 350)               // espera a que el usuario deje de escribir
    }

    fun onCategoriaClick(id: String) {
        _estado.update { it.copy(categoriaActiva = if (it.categoriaActiva == id) null else id) }
        cargar()
    }

    // NAV03: el botón de filtro limpia búsqueda y categoría
    fun onFiltroClick() {
        _estado.update { it.copy(busqueda = "", categoriaActiva = null) }
        cargar()
    }

    // Se guarda en Room; el Flow de favoritos avisa y se vuelve a publicar solo
    fun onFavoritoClick(id: String) {
        viewModelScope.launch { repositorio.alternarFavorito(id) }
    }

    // NAV04: la barra inferior (Home / Favorites)
    fun onSoloFavoritos(activo: Boolean) {
        _estado.update { it.copy(soloFavoritos = activo) }
        publicar()
    }

    // RF04: repite la última consulta (misma búsqueda y categoría)
    fun reintentar() {
        if (_estado.value.categorias.isEmpty()) cargarCategorias()
        cargar()
    }
}