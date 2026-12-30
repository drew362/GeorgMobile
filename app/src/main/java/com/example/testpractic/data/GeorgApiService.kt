package com.example.testpractic.data

import com.example.testpractic.domain.Georg
import com.example.testpractic.domain.Product
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GeorgApiService {
    @GET("api/search")
    suspend fun searchHeroes(@Query("query") queryText: String): List<Georg>

    @GET("api/products")
    suspend fun getProducts(): List<Product>

    @GET("api/products")
    suspend fun getProductsByFilter(@Query("category") category: String?=null):List<Product>

    @GET("api/products/{slug}")
    suspend fun getProductBySlug(@Path("slug")slug:String): Product
}