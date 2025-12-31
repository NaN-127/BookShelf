package com.example.bookshelf.data.Network

import android.R.attr.data
import android.util.Log.v
import com.example.bookshelf.data.model.AccessInfo
import com.example.bookshelf.data.model.BookItem
import com.example.bookshelf.data.model.BookResponse
import com.example.bookshelf.data.model.ImageLinks
import com.example.bookshelf.data.model.VolumeInfo
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.Json

class BookShelfApi {
    private val json = Json {
        ignoreUnknownKeys = true
    }

    suspend fun fetchBook(): List<BookItem>{
        val responseData =  KtorClient.client.get("https://www.googleapis.com/books/v1/volumes?q=jazz+history").body<BookResponse>()

        return responseData.items

    }



}