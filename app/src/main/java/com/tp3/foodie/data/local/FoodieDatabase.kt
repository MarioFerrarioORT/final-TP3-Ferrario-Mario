package com.tp3.foodie.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.tp3.foodie.data.local.dao.CartDao
import com.tp3.foodie.data.local.dao.FavoriteDao
import com.tp3.foodie.data.local.dao.OrderDao
import com.tp3.foodie.data.local.entity.CartLineEntity
import com.tp3.foodie.data.local.entity.FavoriteEntity
import com.tp3.foodie.data.local.entity.OrderEntity
import com.tp3.foodie.data.local.entity.OrderLineEntity

@Database(
    entities = [CartLineEntity::class, OrderEntity::class, OrderLineEntity::class, FavoriteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FoodieDatabase : RoomDatabase() {
    abstract fun cartDao(): CartDao
    abstract fun orderDao(): OrderDao
    abstract fun favoriteDao(): FavoriteDao
}