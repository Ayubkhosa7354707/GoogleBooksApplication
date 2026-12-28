package com.ayub.khosa.googlebooksapplication.api.booksapi


import kotlinx.serialization.Serializable

@Serializable
data class BooksResponse(
    val items: List<BookItem> = emptyList()
)

@Serializable
data class BookItem(
    val id: String,
    val volumeInfo: VolumeInfo
)

@Serializable
data class VolumeInfo(
    val title: String = "No Title",
    val authors: List<String> = emptyList(),
    val description: String? = null,
    val imageLinks: ImageLinks? = null
)

@Serializable
data class ImageLinks(
    val thumbnail: String? = null
) {
    // Google Books often returns HTTP URLs, which Android blocks by default.
    // Convert to HTTPS so Coil loads the image reliably.
    val secureThumbnail: String?
        get() = thumbnail?.replace("http://", "https://")
}