package com.example.testpractic.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.testpractic.data.GeorgDao
import com.example.testpractic.data.RetrofitClient
import com.example.testpractic.domain.Georg
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class SearchViewModel(private val repository: GeorgRepository) : ViewModel() {

    private val _searchResults = MutableStateFlow<List<Georg>>(emptyList())
    val searchResults: StateFlow<List<Georg>> = _searchResults

    fun search(queryText: String) {
        if (queryText.isEmpty()) return

        viewModelScope.launch {
            val result = repository.getHeroes(queryText)
            _searchResults.value = result
        }
    }
}


class SearchViewModelFactory(private val repository: GeorgRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(SearchViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return SearchViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
    }
}
