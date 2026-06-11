package com.example.testpractic.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.testpractic.domain.Georg

@Database(entities = [Georg::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun georgDao(): GeorgDao
}