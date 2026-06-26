package com.example.testpractic.data

import com.example.testpractic.presentation.GeorgRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

//        private const val BASE_URL = "http://10.0.2.2:8086/"
//    private const val BASE_URL = "http://194.87.118.246:8086/"
    private const val BASE_URL = "https://aquilon-antique.ru/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val apiService: GeorgApiService by lazy {
        retrofit.create(GeorgApiService::class.java)
    }

    val  georgRepository:GeorgRepository by lazy{
        GeorgRepository(apiService)
    }
}