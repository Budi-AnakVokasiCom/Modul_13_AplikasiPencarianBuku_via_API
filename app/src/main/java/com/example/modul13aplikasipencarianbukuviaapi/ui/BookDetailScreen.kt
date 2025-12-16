// file: ui/BookDetailScreen.kt
package com.example.modul13aplikasipencarianbukuviaapi.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.modul13aplikasipencarianbukuviaapi.R
import com.example.modul13aplikasipencarianbukuviaapi.data.BookItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookDetailScreen(
    book: BookItem?,
    onNavigateUp: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                // Judul akan menampilkan judul buku jika ada, jika tidak "Detail Buku"
                title = { Text(book?.volumeInfo?.title ?: "Detail Buku") },
                navigationIcon = {
                    IconButton(onClick = onNavigateUp) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        if (book == null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("Buku tidak ditemukan.")
            }
            return@Scaffold
        }

        // Gunakan .verticalScroll() agar konten bisa di-scroll jika tidak muat di layar
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp) // Padding horizontal untuk sisi
                .verticalScroll(rememberScrollState()), // Penting untuk konten panjang
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp)) // Spasi dari TopAppBar

            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(book.volumeInfo.imageLinks?.thumbnail?.replace("http://", "https://"))
                    .placeholder(R.drawable.ic_launcher_background)
                    .error(R.drawable.ic_launcher_background)
                    .crossfade(true)
                    .build(),
                // Perbaikan string interpolation
                contentDescription = "Sampul buku ${book.volumeInfo.title}",
                modifier = Modifier
                    .height(250.dp)
                    .fillMaxWidth(),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = book.volumeInfo.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center // Agar judul di tengah
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                // Perbaikan string interpolation
                text = "Penulis: ${book.volumeInfo.authors?.joinToString(", ") ?: "Tidak diketahui"}",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                // Perbaikan string interpolation
                text = "Penerbit: ${book.volumeInfo.publisher ?: "Tidak diketahui"}",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                // Perbaikan string interpolation
                text = "Tanggal Terbit: ${book.volumeInfo.publishedDate ?: "Tidak diketahui"}",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            // Deskripsi
            Text(
                text = book.volumeInfo.description ?: "Tidak ada deskripsi.",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(16.dp)) // Spasi di bagian bawah
        }
    }
}