package com.example.apis.catalog

import kotlinx.coroutines.flow.Flow

class CatalogRepository(
    private val dao: CatalogDao,
    private val api: CatalogApi = CatalogNetworkModule.api
) {
    // The UI observes this directly. Room emits from the local
    // database immediately (persisted data), and again whenever
    // refresh() successfully writes new data.
    val allProducts: Flow<List<CatalogProduct>> = dao.getAllProducts()

    suspend fun refresh() {
        val products = api.getProducts()
        dao.upsertAll(products)
    }
}