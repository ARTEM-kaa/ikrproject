package com.example.ikrproject.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData
import com.example.ikrproject.domain.Book
import com.example.ikrproject.domain.GetBooksUseCase
import com.example.ikrproject.data.BookRepository

class BookViewModel : ViewModel() {
    private val getBooksUseCase = GetBooksUseCase(BookRepository())

    private val _books = MutableLiveData<List<Book>>()
    val books: LiveData<List<Book>> = _books

    private val _selectedBook = MutableLiveData<Book?>()
    val selectedBook: LiveData<Book?> = _selectedBook

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        loadBooks()
    }

    fun loadBooks() {
        _isLoading.value = true
        _books.value = getBooksUseCase.execute()
        _isLoading.value = false
    }

    fun filterByGenre(genre: String) {
        _books.value = getBooksUseCase.executeFilteredByGenre(genre)
    }

    fun sortByYear() {
        _books.value = getBooksUseCase.executeSortedByYear()
    }

    fun selectBook(book: Book) {
        _selectedBook.value = book
    }

    fun clearSelection() {
        _selectedBook.value = null
    }
}