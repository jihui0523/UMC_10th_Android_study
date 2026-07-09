package com.jihee.week2_mission

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jihee.week2_mission.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    fun getProducts(): Flow<List<ProductData>> {
        return repository.getProducts()
    }

    fun getHomeProducts(): Flow<List<ProductData>> {
        return repository.getHomeProducts()
    }

    fun getWishlist(): Flow<List<ProductData>> {
        return repository.getWishlist()
    }

    fun saveWishlist(list: List<ProductData>) {
        viewModelScope.launch {
            repository.saveWishlist(list)
        }
    }

    fun saveProducts(list: List<ProductData>) {
        viewModelScope.launch {
            repository.saveProducts(list)
        }
    }

    fun saveHomeProducts(list: List<ProductData>) {
        viewModelScope.launch {
            repository.saveHomeProducts(list)
        }
    }
}