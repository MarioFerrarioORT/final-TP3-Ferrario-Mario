package com.tp3.foodie.data.repository

import android.util.Log
import com.google.gson.JsonParseException
import com.tp3.foodie.data.ErrorApp
import com.tp3.foodie.data.Resultado
import com.tp3.foodie.data.local.dao.CartDao
import com.tp3.foodie.data.local.dao.FavoriteDao
import com.tp3.foodie.data.local.dao.OrderDao
import com.tp3.foodie.data.local.entity.OrderEntity
import com.tp3.foodie.data.mapper.toEntity
import com.tp3.foodie.data.mapper.toModel
import com.tp3.foodie.data.mapper.toOrderLineEntity
import com.tp3.foodie.data.remote.FoodieApi
import com.tp3.foodie.model.CartLine
import com.tp3.foodie.model.Category
import com.tp3.foodie.model.Dish
import com.tp3.foodie.model.DishDetail
import com.tp3.foodie.model.Order
import com.tp3.foodie.model.Store
import com.tp3.foodie.model.aPedido
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FoodieRepository @Inject constructor(
    private val api: FoodieApi,
    private val cartDao: CartDao,
    private val orderDao: OrderDao,
    private val favoriteDao: FavoriteDao
) {
    // ---------- Room: lo que se observa ----------
    val carrito: Flow<List<CartLine>> =
        cartDao.observarLineas().map { lista -> lista.map { it.toModel() } }

    val pedidos: Flow<List<Order>> =
        orderDao.observarPedidos().map { lista -> lista.map { it.toModel() } }

    val favoritos: Flow<Set<String>> =
        favoriteDao.observarIds().map { it.toSet() }

    // ---------- Room: acciones ----------
    suspend fun agregarAlCarrito(linea: CartLine) = cartDao.agregar(linea.toEntity())

    suspend fun cambiarCantidad(dishId: String, size: String, cantidad: Int) =
        cartDao.fijarCantidad(dishId, size, cantidad)

    suspend fun quitarDelCarrito(dishId: String, size: String) = cartDao.quitar(dishId, size)

    suspend fun alternarFavorito(id: String) = favoriteDao.alternar(id)

    // RF07: congela montos y guarda el pedido; el carrito queda vacío
    suspend fun confirmarPedido(deliveryFeeTienda: Double) {
        val lineas = cartDao.obtenerLineas().map { it.toModel() }
        if (lineas.isEmpty()) return
        val pedido = lineas.aPedido(0, deliveryFeeTienda, System.currentTimeMillis())
        orderDao.confirmarPedido(
            OrderEntity(
                items = pedido.items,
                subtotal = pedido.subtotal,
                deliveryFee = pedido.deliveryFee,
                total = pedido.total,
                createdAt = pedido.createdAt
            ),
            lineas.map { it.toOrderLineEntity() }
        )
    }
    // ---------- Retrofit ----------
    suspend fun obtenerTienda(): Resultado<Store> =
        llamar { api.getStore().data.toModel() }

    suspend fun obtenerCategorias(): Resultado<List<Category>> =
        llamar { api.getCategories().data.map { it.toModel() } }

    suspend fun buscarPlatos(
        seccion: String? = null,
        texto: String = "",
        categoriaId: String? = null
    ): Resultado<List<Dish>> = llamar {
        api.getDishes(
            section = seccion,
            q = texto.trim().ifBlank { null },
            category = categoriaId,
            pageSize = 50
        ).data.map { it.toModel() }
    }

    suspend fun obtenerPlato(id: String): Resultado<DishDetail> =
        llamar { api.getDish(id).data.toModel() }

    private suspend fun <T> llamar(bloque: suspend () -> T): Resultado<T> =
        try {
            Resultado.Exito(bloque())
        } catch (e: CancellationException) {
            throw e
        } catch (e: HttpException) {
            Log.e("Foodie", "HTTP ${e.code()}", e)
            Resultado.Fallo(
                if (e.code() == 404) ErrorApp.NoEncontrado else ErrorApp.Servidor(e.code())
            )
        } catch (e: IOException) {
            Log.e("Foodie", "Sin conexión", e)
            Resultado.Fallo(ErrorApp.SinConexion)
        } catch (e: JsonParseException) {
            Log.e("Foodie", "JSON inválido", e)
            Resultado.Fallo(ErrorApp.RespuestaInvalida)
        }
}