package com.example.apis.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ProductUiState {
    data object Loading : ProductUiState
    data class Success(val product: Product) : ProductUiState
    data class Error(val message: String) : ProductUiState
}

private const val PRODUCT_ID = 1

class ProductViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getInstance(application).productDao()

    private val _uiState = MutableStateFlow<ProductUiState>(ProductUiState.Loading)
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    init {
        fetchProduct()
    }

    fun fetchProduct() {
        viewModelScope.launch {
            _uiState.value = ProductUiState.Loading

            // Show cached data immediately if we have it, while the network call runs
            dao.getProduct(PRODUCT_ID)?.let { cached ->
                _uiState.value = ProductUiState.Success(cached)
            }

            try {
                val product = NetworkModule.api.getProduct()
                dao.upsert(product)
                _uiState.value = ProductUiState.Success(product)
            } catch (e: Exception) {
                // Only surface an error if we had no cached data to fall back on
                if (_uiState.value !is ProductUiState.Success) {
                    _uiState.value = ProductUiState.Error(e.message ?: "Something went wrong")
                }
            }
        }
    }
}