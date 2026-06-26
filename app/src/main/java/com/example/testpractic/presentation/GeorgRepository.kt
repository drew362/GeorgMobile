package com.example.testpractic.presentation

import com.example.testpractic.data.GeorgApiService
import com.example.testpractic.domain.Georg
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jsoup.Jsoup

class GeorgRepository(private val apiService: GeorgApiService) {

    suspend fun getHeroes(queryText: String): List<Georg> = withContext(Dispatchers.IO) {
        try {
            val responseBody = apiService.searchHeroes(queryText)
            val htmlString = responseBody.string()

            val doc = Jsoup.parse(htmlString)
            val elements = doc.select(".alert.alert-info")

            elements.map { element ->
                val fullNumberText = element.selectFirst("h3")?.text() ?: ""
                val numberInt = fullNumberText.replace(Regex("[^0-9]"), "").toIntOrNull() ?: 0
                val fio = element.selectFirst(".fw-bold")?.text() ?: ""
                val description = element.selectFirst("p.text-muted")?.text() ?: ""

                Georg(id = 0, number = numberInt, fio = fio, description = description)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

}