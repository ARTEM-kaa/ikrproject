package com.example.ikrproject.domain

import com.example.ikrproject.data.BookRepository
import com.example.ikrproject.data.BookDto

class GetBooksUseCase(private val repository: BookRepository) {
    fun execute(): List<Book> {
        return repository.getFakeBooks().map { dto ->
            Book(
                id = dto.id.toInt(),
                title = dto.title,
                author = dto.author,
                genre = dto.genre,
                year = dto.year,
                pages = dto.pages,
                description = "${dto.title} by ${dto.author}. ${dto.genre} book published in ${dto.year}. ${dto.pages} pages."
            )
        }
    }

    fun executeFilteredByGenre(genre: String): List<Book> {
        return execute().filter { it.genre.equals(genre, ignoreCase = true) }
    }

    fun executeSortedByYear(): List<Book> {
        return execute().sortedBy { it.year }
    }
}

data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val genre: String,
    val year: Int,
    val pages: Int,
    val description: String
)