package com.example.apis.catalog

import retrofit2.http.GET

interface CatalogApi {
    @GET("products")
    suspend fun getProducts(): List<CatalogProduct>
}