package com.example.apis.catalog

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface CatalogUiState {
    data object Loading : CatalogUiState
    data class Success(val products: List<CatalogProduct>) : CatalogUiState
    data class Error(val message: String) : CatalogUiState
}

class CatalogViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CatalogRepository(
        dao = CatalogDatabase.getInstance(application).catalogDao()
    )

    private val isRefreshing = MutableStateFlow(false)
    private val errorMessage = MutableStateFlow<String?>(null)

    val uiState: StateFlow<CatalogUiState> = combine(
        repository.allProducts,
        isRefreshing,
        errorMessage
    ) { products, refreshing, error ->
        when {
            products.isNotEmpty() -> CatalogUiState.Success(products)
            refreshing -> CatalogUiState.Loading
            error != null -> CatalogUiState.Error(error)
            else -> CatalogUiState.Loading
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CatalogUiState.Loading
    )

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            isRefreshing.value = true
            errorMessage.value = null
            try {
                repository.refresh()
            } catch (e: Exception) {
                errorMessage.value = e.message ?: "Something went wrong"
            } finally {
                isRefreshing.value = false
            }
        }
    }
}