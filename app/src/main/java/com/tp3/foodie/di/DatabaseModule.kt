package com.tp3.foodie.di

import android.content.Context
import androidx.room.Room
import com.tp3.foodie.data.local.FoodieDatabase
import com.tp3.foodie.data.local.dao.CartDao
import com.tp3.foodie.data.local.dao.FavoriteDao
import com.tp3.foodie.data.local.dao.OrderDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): FoodieDatabase =
        Room.databaseBuilder(context, FoodieDatabase::class.java, "foodie.db").build()

    @Provides
    fun provideCartDao(db: FoodieDatabase): CartDao = db.cartDao()

    @Provides
    fun provideOrderDao(db: FoodieDatabase): OrderDao = db.orderDao()

    @Provides
    fun provideFavoriteDao(db: FoodieDatabase): FavoriteDao = db.favoriteDao()
}