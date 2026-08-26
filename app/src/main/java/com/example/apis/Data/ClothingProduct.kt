package com.example.apis.data

import androidx.annotation.DrawableRes
import com.example.apis.R

data class ClothingProduct(
    val id: Int,
    @DrawableRes val imageRes: Int,
    val name: String,
    val category: String,
    val description: String
)


val sampleClothingProducts = listOf(
    ClothingProduct(
        id = 1,
        imageRes = R.drawable.clothing_jersey,
        name = "Team Basketball Jersey",
        category = "Jerseys",
        description = "Sleeveless basketball jersey, navy with red trim, as worn courtside."
    ),
    ClothingProduct(
        id = 2,
        imageRes = R.drawable.clothing_leather_vest,
        name = "Studded Leather Vest",
        category = "Outerwear",
        description = "Rugged studded leather vest layered over a knit sweater."
    ),
    ClothingProduct(
        id = 3,
        imageRes = R.drawable.clothing_tshirt_shorts,
        name = "Oversized Tee & Shorts Set",
        category = "Casual Wear",
        description = "Relaxed-fit white tee paired with black shorts, classic streetwear look."
    ),
    ClothingProduct(
        id = 4,
        imageRes = R.drawable.clothing_denim_jacket,
        name = "Classic Denim Jacket",
        category = "Jackets",
        description = "Faded blue denim jacket worn over a plaid button-down shirt."
    )
)
