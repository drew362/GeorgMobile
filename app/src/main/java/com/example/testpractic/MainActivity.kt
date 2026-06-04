package com.example.testpractic

import android.os.Bundle

import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.example.testpractic.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class MainActivity : AppCompatActivity() {
    private lateinit var bindingClass: ActivityMainBinding
    private val georgAdapter = GeorgAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindingClass = ActivityMainBinding.inflate(layoutInflater)
        setContentView(bindingClass.root)
        bindingClass.recyclerView.adapter = georgAdapter

        // 1. Инициализация БД
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "georg-database"
        ).createFromAsset("databases/georg-database.db").build()

        val georgDao = db.georgDao()

//        lifecycleScope.launch(Dispatchers.IO) {
//            try {
//                val currentCount = georgDao.findAll().size
//
//                if (currentCount > 0) {
//                    Log.d("MY_DEBUG", "База уже заполнена. Записей: $currentCount")
//                    withContext(Dispatchers.Main) {
//                        val checkList = georgDao.findAll()
//                        georgAdapter.submitList(checkList)
//                        bindingClass.tvCounter.text = "Найдено записей: ${checkList.size}"
//                    }
//                    return@launch
//                }
//
//                // --- НАЧАЛО ИМПОРТА ---
//                withContext(Dispatchers.Main) {
//                    bindingClass.progressBar.visibility = View.VISIBLE
//                    bindingClass.button.isEnabled = false
//                    bindingClass.tvCounter.text = "Синхронизация базы данных..."
//                }
//
//
//                val batchList = mutableListOf<Georg>()
//                val batchSize = 2000 // Оптимальный размер пачки для экономии памяти
//                var totalImported = 0
//
//                assets.open("all_georgs_toms.csv").bufferedReader().use { reader ->
//                    val format = CSVFormat.DEFAULT.builder()
//                        .setHeader("number", "fio", "description")
//                        .setSkipHeaderRecord(true)
//                        .build()
//
//                    //  стриминговый парсер, который читает файл построчно
//                    val parser = format.parse(reader)
//                    val iterator = parser.iterator()
//
//                    while (iterator.hasNext()) {
//                        val record = iterator.next()
//                        val numStr = record.get("number").trim()
//                        val name = record.get("fio").trim()
//                        val info = record.get("description").trim()
//
//                        if (name.isNotEmpty()) {
//                            batchList.add(
//                                Georg(
//                                    id = 0,
//                                    number = numStr.toIntOrNull() ?: 0,
//                                    fio = name,
//                                    description = info
//                                )
//                            )
//                        }
//
//                        // Как только набрали 2000 записей — сбрасываем их в БД и чистим память
//                        if (batchList.size >= batchSize) {
//                            georgDao.insertAll(batchList)
//                            totalImported += batchList.size
//                            Log.d("MY_DEBUG", "Записано пачкой: $totalImported записей...")
//                            batchList.clear() // Освобождаем оперативную память!
//                        }
//                    }
//
//                    // Записываем остаток, который не вошел в последнюю ровную пачку
//                    if (batchList.isNotEmpty()) {
//                        georgDao.insertAll(batchList)
//                        totalImported += batchList.size
//                        batchList.clear()
//                    }
//                }
//
//                Log.d("MY_DEBUG", "Все данные успешно импортированы. Всего: $totalImported")
//
//
//                val initialViewList = georgDao.findAll().take(500) // Защита от OOM при рендере гигантского списка
//
//                withContext(Dispatchers.Main) {
//                    georgAdapter.submitList(initialViewList)
//                    bindingClass.tvCounter.text = "Импортировано: $totalImported записей"
//                    bindingClass.progressBar.visibility = View.GONE
//                    bindingClass.button.isEnabled = true
//                    Toast.makeText(this@MainActivity, "Импорт завершен успешно!", Toast.LENGTH_LONG).show()
//                }
//
//            } catch (e: Exception) {
//                Log.e("MY_DEBUG", "Ошибка при импорте: ${e.message}")
//                e.printStackTrace()
//                withContext(Dispatchers.Main) {
//                    bindingClass.progressBar.visibility = View.GONE
//                    bindingClass.button.isEnabled = true
//                    bindingClass.tvCounter.text = "Ошибка загрузки данных"
//                    Toast.makeText(this@MainActivity, "Ошибка памяти или чтения", Toast.LENGTH_LONG).show()
//                }
//            }
//        }


        bindingClass.button.setOnClickListener {
            val queryText = bindingClass.editTextText.text.toString().trim()
            lifecycleScope.launch(Dispatchers.IO) {
                val filteredList = georgDao.searchGeorgs("%$queryText%")
                withContext(Dispatchers.Main) {
                    georgAdapter.submitList(filteredList)

                    bindingClass.tvCounter.text = "Найдено записей: ${filteredList.size}"

                    if (filteredList.isEmpty()) {
                        Toast.makeText(this@MainActivity, "Ничего не найдено", Toast.LENGTH_SHORT)
                            .show()
                    }
                }
            }
        }
    }
}
