package com.ayub.khosa.googlebooksapplication.feature.books


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayub.khosa.googlebooksapplication.api.booksapi.BookItem
import com.ayub.khosa.googlebooksapplication.api.booksapi.GoogleBooksApi
import com.ayub.khosa.googlebooksapplication.api.RetrofitClient
import com.ayub.khosa.googlebooksapplication.utils.PrintLogs
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface BooksUiState {
    data object Idle : BooksUiState
    data object Loading : BooksUiState
    data class Success(val books: List<BookItem>) : BooksUiState
    data class Error(val message: String) : BooksUiState
}

class BooksViewModel(
) : ViewModel() {

    private val _uiState = MutableStateFlow<BooksUiState>(BooksUiState.Idle)
    val uiState: StateFlow<BooksUiState> = _uiState.asStateFlow()

    init {
        searchBooks("aaaa")
    }

    fun searchBooks(query: String) {

        PrintLogs.printInfo("searchBooks : $query")

        if (query.isBlank()) return

        viewModelScope.launch {
            _uiState.value = BooksUiState.Loading
            try {


                val booksApi: GoogleBooksApi = RetrofitClient.booksApi


                PrintLogs.printInfo("searchBooks : booksApi")


                val response = booksApi.searchBooks(query = query.trim())
                println("response : $response")
                _uiState.value = BooksUiState.Success(response.items)
            } catch (e: Exception) {
                PrintLogs.printInfo("searchBooks : Exception : ${e.localizedMessage}")
                e.printStackTrace()
                _uiState.value = BooksUiState.Error(e.localizedMessage ?: "Failed to load books")
            }
        }
    }
}
