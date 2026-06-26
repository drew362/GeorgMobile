package com.example.testpractic.data

import okhttp3.ResponseBody
import retrofit2.http.GET
import retrofit2.http.Query

interface GeorgApiService {
    @GET("search")
    suspend fun searchHeroes(@Query("query") queryText: String): ResponseBody
}