package com.example.testpractic.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.testpractic.data.RetrofitClient

class MainActivity : ComponentActivity() {

    private val searchViewModel: SearchViewModel by viewModels {
        SearchViewModelFactory(RetrofitClient.georgRepository)
    }

    private val shopViewModel: ShopViewModel by viewModels {
        ShopViewModelFactory(RetrofitClient.apiService)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MainAppScreen(
                searchViewModel = searchViewModel,
                shopViewModel = shopViewModel
            )
        }
    }
}