package com.example.testpractic.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.testpractic.domain.Georg
import com.example.testpractic.domain.Product

val AquilonColors = lightColorScheme(
    primary = Color(0xFF1B7A48),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD5EBE0),
    onPrimaryContainer = Color(0xFF0A3A22),
    secondaryContainer = Color(0xFFD5EBE0),
    onSecondaryContainer = Color(0xFF0A3A22),
    background = Color(0xFFF4F8F5),
    surface = Color.White,
    surfaceVariant = Color(0xFFE2ECE6),
    onSurfaceVariant = Color(0xFF43544A)
)

// 1. УМНЫЙ ЭКРАН — с настоящими ViewModel
@Composable
fun MainAppScreen(
    searchViewModel: SearchViewModel,
    shopViewModel: ShopViewModel,
    modifier: Modifier = Modifier
) {
    MainAppScreenContent(modifier = modifier) { tab, innerPadding ->
        when (tab) {
            0 -> MainScreen(
                viewModel = searchViewModel,
                modifier = Modifier.padding(innerPadding)
            )

            1 -> ShopScreen(
                viewModel = shopViewModel,
                modifier = Modifier.padding(innerPadding)
            )

            2 -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) { Text("Экран 'Скупка' в разработке") }

            3 -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) { Text("Экран 'Контакты' в разработке") }
        }
    }
}

// 2. ГЛУПЫЙ ЭКРАН — только навигация и каркас, легко показывается в превью
@Composable
fun MainAppScreenContent(
    modifier: Modifier = Modifier,
    screenContent: @Composable (tab: Int, innerPadding: PaddingValues) -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }

    MaterialTheme(colorScheme = AquilonColors) {
        Scaffold(
            modifier = modifier,
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Home, contentDescription = null) },
                        label = { Text("Поиск") },
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
                        label = { Text("Магазин") },
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Search, contentDescription = null) },
                        label = { Text("Скупка") },
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Notifications, contentDescription = null) },
                        label = { Text("Контакты") },
                        selected = selectedTab == 3,
                        onClick = { selectedTab = 3 }
                    )
                }
            }
        ) { innerPadding ->
            screenContent(selectedTab, innerPadding)
        }
    }
}

@Preview(showBackground = true, name = "Главный экран (навигация)")
@Composable
fun MainAppScreenPreview() {
    val fakeResults = listOf(
        Georg(id = 1, number = 12345, fio = "Иванов Иван", description = "Награждён медалью."),
        Georg(id = 2, number = 67890, fio = "Петров Пётр", description = "Ветеран боевых действий.")
    )
    val fakeProducts = listOf(
        Product(
            id = 1,
            title = "Новгородская гривна",
            category = "COINS",
            description = "Серебро",
            slug = "grivna",
            price = null,
            imageUrls = emptyList()
        )
    )

    MainAppScreenContent { tab, innerPadding ->
        when (tab) {
            0 -> MainScreenContent(
                searchResults = fakeResults,
                onSearchClicked = {},
                modifier = Modifier.padding(innerPadding)
            )

            1 -> ShopScreenContent(
                products = fakeProducts,
                onCategorySelected = {},
                onProductClick = {},
                selectedCategory = null,
                modifier = Modifier.padding(innerPadding)
            )

            2 -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) { Text("Экран 'Скупка' в разработке") }

            3 -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) { Text("Экран 'Контакты' в разработке") }
        }
    }
}