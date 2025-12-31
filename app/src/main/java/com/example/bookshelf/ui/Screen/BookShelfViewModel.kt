package com.example.bookshelf.ui.Screen

import android.system.Os.stat
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookshelf.data.Repository.BookShelfRepository
import com.example.bookshelf.data.model.AccessInfo
import com.example.bookshelf.data.model.BookItem
import com.example.bookshelf.data.model.BookResponse
import com.example.bookshelf.data.model.ImageLinks
import com.example.bookshelf.data.model.VolumeInfo
import kotlinx.coroutines.launch


data class BookUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val booksData: List<BookItem> = emptyList(),


    )
class BookShelfViewModel(
    private val bookRepository: BookShelfRepository
): ViewModel() {

     var state by mutableStateOf(BookUiState())
         private set


    init {
        loadBookData()
    }

    fun loadBookData(){
        viewModelScope.launch {
            state = state.copy(isLoading = true)

            try {


                state = state.copy(booksData = bookRepository.getBooks())


                state = state.copy(isLoading = false)


            }catch (e: Exception){
                state = state.copy(isLoading = true)

                state = state.copy(error = e.localizedMessage)
                state = state.copy(isLoading = false)



            }



        }
    }

}