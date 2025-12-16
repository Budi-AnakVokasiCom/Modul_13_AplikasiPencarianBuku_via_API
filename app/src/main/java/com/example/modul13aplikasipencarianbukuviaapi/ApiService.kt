package com.example.modul13aplikasipencarianbukuviaapi.network

import com.example.modul13aplikasipencarianbukuviaapi.data.BookResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("volumes")
    suspend fun searchBooks(@Query("q") query: String): BookResponse
}
