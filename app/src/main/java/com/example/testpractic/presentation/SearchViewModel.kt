package com.example.testpractic.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testpractic.data.GeorgDao
import com.example.testpractic.data.RetrofitClient
import com.example.testpractic.domain.Georg
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class SearchViewModel : ViewModel() {

    private val _searchResults = MutableStateFlow<List<Georg>>(emptyList())
    val searchResults: StateFlow<List<Georg>> = _searchResults

    fun search(queryText: String) {
        if (queryText.isEmpty()) return

        viewModelScope.launch {
            try {

//                val numberInt = queryText.toIntOrNull()
//                val filteredList = if (numberInt != null) {
//                    georgDao.findFioByNumber(numberInt) // Строгий поиск по номеру
//                } else {
//                    georgDao.searchGeorgs("%$queryText%") // Мягкий поиск по имени
//                }
                val filteredList = RetrofitClient.apiService.searchHeroes(queryText)
                _searchResults.value = filteredList
            } catch (e: Exception) {
                e.printStackTrace()
                _searchResults.value = emptyList()
            }
        }
    }
}