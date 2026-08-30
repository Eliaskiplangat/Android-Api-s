package com.example.apis.catalog

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "catalog_products")
data class CatalogProduct(
    @PrimaryKey val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    @Embedded(prefix = "rating_") val rating: CatalogRating
)

@Serializable
data class CatalogRating(
    val rate: Double,
    val count: Int
)