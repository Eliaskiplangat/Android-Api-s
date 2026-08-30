package com.example.apis.catalog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.apis.data.ClothingCatalogScreen

private enum class AppDestination {
    Home, ClothingCatalog, ProductCatalog
}

@Composable
fun AppRoot() {
    var destination by remember { mutableStateOf(AppDestination.Home) }

    when (destination) {
        AppDestination.Home -> HomeScreen(
            onOpenClothingCatalog = { destination = AppDestination.ClothingCatalog },
            onOpenProductCatalog = { destination = AppDestination.ProductCatalog }
        )
        AppDestination.ClothingCatalog -> ClothingCatalogScreen()
        AppDestination.ProductCatalog -> CatalogScreen()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreen(
    onOpenClothingCatalog: () -> Unit,
    onOpenProductCatalog: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Home") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenClothingCatalog() }
            ) {
                Text(
                    text = "Clothing Catalog",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenProductCatalog() }
            ) {
                Text(
                    text = "Product Catalog (saved with Room)",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}