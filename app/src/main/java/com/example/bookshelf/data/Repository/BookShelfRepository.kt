package com.example.bookshelf.data.Repository

import android.util.Log.e
import com.example.bookshelf.data.Network.BookShelfApi
import com.example.bookshelf.data.model.AccessInfo
import com.example.bookshelf.data.model.BookItem
import com.example.bookshelf.data.model.BookResponse
import com.example.bookshelf.data.model.ImageLinks
import com.example.bookshelf.data.model.VolumeInfo
import kotlinx.serialization.json.Json

class BookShelfRepository(
    private val api: BookShelfApi
) {

    suspend fun getBooks(): List<BookItem>{
        return api.fetchBook()
    }






}