package com.tp3.foodie.data.repository

import android.util.Log
import com.google.gson.JsonParseException
import com.tp3.foodie.data.ErrorApp
import com.tp3.foodie.data.Resultado
import com.tp3.foodie.data.mapper.toModel
import com.tp3.foodie.data.remote.FoodieApi
import com.tp3.foodie.model.Category
import com.tp3.foodie.model.Dish
import com.tp3.foodie.model.DishDetail
import com.tp3.foodie.model.Store
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FoodieRepository @Inject constructor(private val api: FoodieApi) {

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