package com.jihee.week2_mission.data.repository

import android.content.Context
import com.jihee.week2_mission.ProductData
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getProducts(): Flow<List<ProductData>>
    suspend fun saveProducts(list: List<ProductData>)

    fun getWishlist(): Flow<List<ProductData>>
    suspend fun saveWishlist(list: List<ProductData>)

    fun getHomeProducts(): Flow<List<ProductData>>
    suspend fun saveHomeProducts(list: List<ProductData>)
}