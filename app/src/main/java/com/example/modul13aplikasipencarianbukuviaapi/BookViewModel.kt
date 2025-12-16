// file: ui/BookViewModel.kt
package com.example.modul13aplikasipencarianbukuviaapi.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.modul13aplikasipencarianbukuviaapi.data.BookItem
import com.example.modul13aplikasipencarianbukuviaapi.data.BookRepository
import com.example.modul13aplikasipencarianbukuviaapi.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// State untuk merepresentasikan kondisi UI
sealed interface BookUiState {
    data class Success(val books: List<BookItem>) : BookUiState
    data object Error : BookUiState
    data object Loading : BookUiState
    data object Idle : BookUiState
}

class BookViewModel : ViewModel() {
    private val bookRepository = BookRepository(RetrofitInstance.api)

    // StateFlow untuk menampung status pencarian
    private val _uiState = MutableStateFlow<BookUiState>(BookUiState.Idle)
    val uiState: StateFlow<BookUiState> = _uiState.asStateFlow()

    // StateFlow untuk menampung query dari TextField
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Tambahkan di dalam BookViewModel
    private val _selectedBook = MutableStateFlow<BookItem?>(null)
    val selectedBook: StateFlow<BookItem?> = _selectedBook.asStateFlow()

    fun selectBook(book: BookItem) {
        _selectedBook.value = book}


    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun searchBooks() {
        // Hanya lakukan pencarian jika query tidak kosong
        if (_searchQuery.value.isBlank()) {
            return
        }
        viewModelScope.launch {
            _uiState.value = BookUiState.Loading
            try {
                val result = bookRepository.searchBooks(_searchQuery.value)
                _uiState.value = BookUiState.Success(result.items ?: emptyList())
            } catch (e: Exception) {
                // Tangani error, misalnya koneksi internet
                _uiState.value = BookUiState.Error
            }
        }
    }
}
