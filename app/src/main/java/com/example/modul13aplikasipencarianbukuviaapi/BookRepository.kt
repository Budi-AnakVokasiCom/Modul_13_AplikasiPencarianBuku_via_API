// file: data/BookRepository.kt
package com.example.modul13aplikasipencarianbukuviaapi.data

import com.example.modul13aplikasipencarianbukuviaapi.network.ApiService

class BookRepository(private val apiService: ApiService) {
    suspend fun searchBooks(query: String): BookResponse {
        return apiService.searchBooks(query)
    }
}
