package com.example.apis.catalog

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CatalogDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(products: List<CatalogProduct>)

    @Query("SELECT * FROM catalog_products")
    fun getAllProducts(): Flow<List<CatalogProduct>>
}