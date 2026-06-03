package com.example.testpractic

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "georg",
    indices = [Index(value = ["fio"])]
)
data class Georg(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "number") val number: Int,
    @ColumnInfo(name = "fio") val fio: String,
    @ColumnInfo(name = "description") val description: String
)
