package com.example.testpractic.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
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
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val selectedProduct by viewModel.selectedProduct.collectAsState()

    if (selectedProduct != null) {
        ProductDetailScreen(
            product = selectedProduct!!,
            onBack = { viewModel.closeProduct() },
            modifier = modifier
        )

    } else

        ShopScreenContent(
            products = products,
            selectedCategory = selectedCategory,
            onCategorySelected = { viewModel.selectCategory(it) },
            modifier = modifier,
            onProductClick = { viewModel.openProduct(it) }
        )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopScreenContent(
    products: List<Product>,
    selectedCategory: String?,
    onCategorySelected: (String?) -> Unit,
    modifier: Modifier = Modifier,
    onProductClick: (Product) -> Unit
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = com.example.testpractic.R.drawable.gungnir_logo),
                            contentDescription = null,
                            modifier = Modifier
                                .size(32.dp)
                                .offset(x = 4.dp),
                            colorFilter = ColorFilter.tint(Color.White)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Column {
                            Text(
                                text = "Аквилон",
                                fontWeight = FontWeight.Bold,
                                lineHeight = 16.sp,
                                modifier = Modifier.offset(y = 7.dp),
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Text(
                                text = "Исторический архив и антиквариат",
                                fontSize = 10.sp,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                                modifier = Modifier.offset(y = (-2).dp)
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            val categories = listOf(
                "Все товары" to null,
                "Допетровские монеты" to "PRE_PETR_COINS",
                "Монеты Николая II" to "NICHOLAS_II_COINS",
                "Антикварное оружие" to "WEAPONS",
                "Восток" to "VOSTOK",
                "Медали Николая II" to "NICHOLAS_II_MEDALS"
            )

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { (title, code) ->
                    FilterChip(
                        selected = selectedCategory == code,
                        onClick = { onCategorySelected(code) },
                        label = { Text(title) }
                    )
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(products) { product ->
                    ProductCard(product = product, onClick = { onProductClick(product) })
                }
            }
        }
    }
}

@Composable
fun ProductCard(product: Product, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column {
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

    MaterialTheme(colorScheme = AquilonColors) {
        ShopScreenContent(
            products = testProducts,
            selectedCategory = null,
            onCategorySelected = {},
            onProductClick = {}
        )
    }
}