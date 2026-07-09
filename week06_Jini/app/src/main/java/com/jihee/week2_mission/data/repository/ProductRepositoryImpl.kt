package com.jihee.week2_mission.data.repository

import android.content.Context
import com.jihee.week2_mission.ProductData
import com.jihee.week2_mission.ProductDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : ProductRepository {

    override fun getProducts(): Flow<List<ProductData>> {
        return ProductDataStore.getProducts(context)
    }

    override suspend fun saveProducts(list: List<ProductData>) {
        ProductDataStore.saveProducts(context, list)
    }

    override fun getWishlist(): Flow<List<ProductData>> {
        return ProductDataStore.getWishlist(context)
    }

    override suspend fun saveWishlist(list: List<ProductData>) {
        ProductDataStore.saveWishlist(context, list)
    }

    override fun getHomeProducts(): Flow<List<ProductData>> {
        return ProductDataStore.getHomeProducts(context)
    }

    override suspend fun saveHomeProducts(list: List<ProductData>) {
        ProductDataStore.saveHomeProducts(context, list)
    }
}