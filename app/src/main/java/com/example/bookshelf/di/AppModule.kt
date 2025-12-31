package com.example.bookshelf.di

import com.example.bookshelf.data.Network.BookShelfApi
import com.example.bookshelf.data.Repository.BookShelfRepository
import com.example.bookshelf.ui.Screen.BookShelfViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single {
        BookShelfApi()
    }

    single {
        BookShelfRepository(get())
    }

    viewModel { BookShelfViewModel(get()) }
}