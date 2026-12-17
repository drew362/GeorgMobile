package com.example.testpractic.presentation

import com.example.testpractic.data.GeorgApiService
import com.example.testpractic.domain.Georg
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jsoup.Jsoup

class GeorgRepository(private val apiService: GeorgApiService) {

    suspend fun getHeroes(queryText: String): List<Georg> = withContext(Dispatchers.IO) {
        try {
            apiService.searchHeroes(queryText)
        } catch (e: Exception) {
            emptyList()
        }
    }

}