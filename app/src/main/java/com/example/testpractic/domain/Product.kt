package com.example.testpractic.domain

import com.google.gson.annotations.SerializedName

data class Product(

    @SerializedName("category") val category: String,
    @SerializedName("description") val description: String,
    @SerializedName("id") val id: Int,
    @SerializedName("imageUrls") val imageUrls: List<String>,
    @SerializedName("price") val price: Int?,
    @SerializedName("slug") val slug: String,
    @SerializedName("title") val title: String
)
