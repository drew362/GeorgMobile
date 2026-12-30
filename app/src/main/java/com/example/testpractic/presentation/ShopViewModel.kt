package com.example.testpractic.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.testpractic.data.GeorgApiService
import com.example.testpractic.domain.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ShopViewModel(private val apiService: GeorgApiService) : ViewModel() {

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory

    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct: StateFlow<Product?> = _selectedProduct


    init {
        loadProducts(null)
    }

    private fun loadProducts(category: String?) {
        viewModelScope.launch {
            try {
                val response = apiService.getProductsByFilter(category)
                _products.value = response
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun selectCategory(category: String?) {
        _selectedCategory.value = category
        loadProducts(category)
    }

    fun openProduct(product: Product) {
        _selectedProduct.value = product
    }

    fun closeProduct() {
        _selectedProduct.value = null
    }

}


class ShopViewModelFactory(private val apiService: GeorgApiService) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(ShopViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ShopViewModel(apiService) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}