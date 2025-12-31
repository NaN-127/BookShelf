package com.example.bookshelf.data.model

import kotlinx.serialization.Serializable


@Serializable
data class BookResponse(
    val items: List<BookItem> = emptyList()
)

@Serializable
data class BookItem(
    val id: String,
    val volumeInfo: VolumeInfo,
    val accessInfo: AccessInfo? = null
)

@Serializable
data class VolumeInfo(
    val title: String,
    val authors: List<String> = emptyList(),
    val imageLinks: ImageLinks? = null
)

@Serializable
data class ImageLinks(
    val thumbnail: String? = null
)

@Serializable
data class AccessInfo(
    val acsTokenLink: String? = null
)




