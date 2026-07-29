package com.example.apis.data

import retrofit2.http.GET

interface FakeStoreApi {
    @GET("products/1")
    suspend fun getProduct(): Product
}