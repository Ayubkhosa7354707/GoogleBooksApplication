package com.ayub.khosa.googlebooksapplication.api

import com.ayub.khosa.googlebooksapplication.api.booksapi.GoogleBooksApi
import com.ayub.khosa.googlebooksapplication.api.post.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object RetrofitClient {
    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }


    private const val BASE_URL1 = "https://www.googleapis.com/books/v1/"

    val booksApi: GoogleBooksApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL1)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GoogleBooksApi::class.java)
    }





}