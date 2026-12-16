package com.tp3.foodie.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.tp3.foodie.data.local.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
abstract class FavoriteDao {

    @Query("SELECT dishId FROM favorites")
    abstract fun observarIds(): Flow<List<String>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE dishId = :id)")
    abstract suspend fun esFavorito(id: String): Boolean

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun agregar(favorito: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE dishId = :id")
    abstract suspend fun quitar(id: String)

    @Transaction
    open suspend fun alternar(id: String) {
        if (esFavorito(id)) quitar(id) else agregar(FavoriteEntity(id))
    }
}