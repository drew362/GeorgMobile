package com.example.testpractic

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Georg::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun georgDao(): GeorgDao
}