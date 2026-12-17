package com.example.testpractic.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.testpractic.domain.Product


@Composable
fun ShopScreen(viewModel: ShopViewModel, modifier: Modifier = Modifier) {

    val products by viewModel.products.collectAsState()

    ShopScreenContent(products = products, modifier = modifier)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopScreenContent(products: List<Product>, modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Магазин",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },

        ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(products) { product ->
                ProductCard(product)
            }
        }
    }
}

@Composable
fun ProductCard(product: Product) {
    Card(
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column {
            // ИСПРАВЛЕНИЕ: берем первую картинку из списка безопасно (firstOrNull)
            AsyncImage(
                model = product.imageUrls.firstOrNull(),
                contentDescription = product.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            )

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = product.title,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = product.price?.let { "$it ₽" } ?: "Цена по запросу",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp
                )
            }
        }
    }
}


@Preview(showBackground = true, name = "Предпросмотр магазина")
@Composable
fun ShopScreenPreview() {

    val testProducts = listOf(
        Product(
            id = 1,
            title = "Полтина трехгранной гривны",
            category = "PRE_PETR_COINS",
            description = "Великое Княжество Литовское...",
            slug = "poltina-trehgrannoj-grivny",
            price = 15000,
            imageUrls = listOf("https://storage.yandexcloud.net/my-unique-antique-shop-images/items/5/54706a41-3eaa-4a90-9eed-89d87dc7d6e6.JPG")
        ),
        Product(
            id = 2,
            title = "Новгородская гривна",
            category = "PRE_PETR_COINS",
            description = "Новгородская гривна серебра...",
            slug = "novgorodskaya-grivna",
            price = null,
            imageUrls = listOf("https://storage.yandexcloud.net/my-unique-antique-shop-images/items/5/0ea8208f-3b13-4f9f-a700-0e55c83569de.JPG")
        )
    )

    ShopScreenContent(products = testProducts)
}