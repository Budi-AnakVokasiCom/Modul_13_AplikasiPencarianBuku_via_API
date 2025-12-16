// file: ui/BookSearchScreen.kt
package com.example.modul13aplikasipencarianbukuviaapi.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.modul13aplikasipencarianbukuviaapi.R
import com.example.modul13aplikasipencarianbukuviaapi.data.BookItem

@Composable
fun BookSearchScreen(
    bookViewModel: BookViewModel = viewModel(),
    onBookClicked: (BookItem) -> Unit
) {
    val uiState by bookViewModel.uiState.collectAsState()
    val searchQuery by bookViewModel.searchQuery.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        // Kolom Pencarian
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { bookViewModel.onSearchQueryChanged(it) },
                label = { Text("Cari buku...") },
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { bookViewModel.searchBooks() }) {
                Text("Cari")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Konten berdasarkan state
        when (val state = uiState) {
            is BookUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is BookUiState.Success -> {
                BookList(books = state.books, onBookClicked = onBookClicked)
            }
            is BookUiState.Error -> {
                Text("Gagal memuat data. Periksa koneksi internet Anda.")
            }
            is BookUiState.Idle -> {
                Text("Masukkan kata kunci untuk memulai pencarian.")
            }
        }
    }
}

@Composable
fun BookList(books: List<BookItem>, onBookClicked: (BookItem) -> Unit) {
    if (books.isEmpty()) {
        Text("Tidak ada buku yang ditemukan.")
        return
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(books, key = { it.id }) { book ->
            BookItemCard(book = book, onBookClicked = onBookClicked)
        }
    }
}

@Composable
fun BookItemCard(book: BookItem, onBookClicked: (BookItem) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onBookClicked(book) },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Gambar sampul buku
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(book.volumeInfo.imageLinks?.thumbnail?.replace("http://", "https://"))
                    .placeholder(R.drawable.ic_launcher_background) // Ganti dengan placeholder Anda
                    .error(R.drawable.ic_launcher_background)       // Ganti dengan gambar error Anda
                    .crossfade(true)
                    .build(),
                contentDescription = "Sampul buku ${book.volumeInfo.title}",
                modifier = Modifier
                    .size(80.dp, 120.dp)
                    .padding(end = 12.dp),
                contentScale = ContentScale.Crop
            )
            // Informasi buku
            Column {
                Text(
                    text = book.volumeInfo.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Penulis: ${book.volumeInfo.authors?.joinToString(", ") ?: "Tidak diketahui"}",
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
