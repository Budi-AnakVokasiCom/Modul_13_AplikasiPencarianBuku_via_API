package com.example.modul13aplikasipencarianbukuviaapi.data

import com.google.gson.annotations.SerializedName

// Wrapper terluar dari respons API
data class BookResponse(
    @SerializedName("items")
    val items: List<BookItem>?
)

// Setiap item buku dalam daftar
data class BookItem(
    @SerializedName("id")
    val id: String,
    @SerializedName("volumeInfo")
    val volumeInfo: VolumeInfo
)

// Informasi detail buku
data class VolumeInfo(
    @SerializedName("title")
    val title: String,
    @SerializedName("authors")
    val authors: List<String>?,
    @SerializedName("publisher")
    val publisher: String?,
    @SerializedName("publishedDate")
    val publishedDate: String?,
    @SerializedName("description")
    val description: String?,
    @SerializedName("imageLinks")
    val imageLinks: ImageLinks?
)

// Link untuk gambar sampul
data class ImageLinks(
    @SerializedName("thumbnail")
    val thumbnail: String?
)
