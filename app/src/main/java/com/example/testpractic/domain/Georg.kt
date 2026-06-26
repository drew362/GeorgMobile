package com.example.testpractic.domain

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(
    tableName = "georg",
    indices = [Index(value = ["fio"])]
)
data class Georg(
    @PrimaryKey(autoGenerate = true)
    @SerializedName("id")
    val id: Long = 0,
    @SerializedName("number")
    val number: Int,
    @SerializedName("name")
    val fio: String,
    @SerializedName("description")
    val description: String
)
