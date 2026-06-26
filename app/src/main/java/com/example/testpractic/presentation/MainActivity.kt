package com.example.testpractic.presentation

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.example.testpractic.data.AppDatabase
import com.example.testpractic.data.RetrofitClient
import com.example.testpractic.databinding.ActivityMainBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var bindingClass: ActivityMainBinding
    private val georgAdapter = GeorgAdapter()
    val viewModel: SearchViewModel by viewModels {
        SearchViewModelFactory(RetrofitClient.georgRepository)
    }


//    private val viewModel: SearchViewModel by viewModels {
//        object : ViewModelProvider.Factory {
//            override fun <T : ViewModel> create(modelClass: Class<T>): T {
//
//                // 1. Инициализация БД
//                val db = Room.databaseBuilder(
//                    applicationContext,
//                    AppDatabase::class.java, "georg-database"
//                ).createFromAsset("databases/georg-database.db").build()
//                return SearchViewModel(db.georgDao()) as T
//            }
//        }
//    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        bindingClass = ActivityMainBinding.inflate(layoutInflater)
        setContentView(bindingClass.root)


        bindingClass.recyclerView.adapter = georgAdapter


        bindingClass.button.setOnClickListener {
            val queryText = bindingClass.editTextText.text.toString().trim()
            viewModel.search(queryText)
        }


        lifecycleScope.launch {
            viewModel.searchResults.collectLatest { filteredList ->
                georgAdapter.submitList(filteredList)
                bindingClass.tvCounter.text = "Найдено записей:${filteredList.size}"

//                val currentText = bindingClass.editTextText.text.toString().trim()
//                if (filteredList.isEmpty() && currentText.isNotEmpty()) {
//                    Toast.makeText(
//                        this@MainActivity,
//                        "Ничего не найдено",
//                        Toast.LENGTH_SHORT
//                    ).show()
//                }
            }
        }
    }
}

