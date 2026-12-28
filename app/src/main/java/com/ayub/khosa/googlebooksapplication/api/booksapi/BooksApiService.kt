package com.ayub.khosa.googlebooksapplication.api.booksapi

import com.ayub.khosa.googlebooksapplication.BuildConfig

import retrofit2.http.GET
import retrofit2.http.Query

interface GoogleBooksApi {
    @GET("volumes")
    suspend fun searchBooks(
        @Query("q") query: String,
        @Query("key") apiKey: String = BuildConfig.BOOKS_API_KEY
    ): BooksResponse

}



