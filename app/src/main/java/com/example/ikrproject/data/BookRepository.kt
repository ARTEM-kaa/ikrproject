package com.example.ikrproject.data

class BookRepository {
    fun getFakeBooks(): List<BookDto> {
        return listOf(
            BookDto("1", "1984", "George Orwell", "Classic", 1949, 328),
            BookDto("2", "To Kill a Mockingbird", "Harper Lee", "Fiction", 1960, 281),
            BookDto("3", "The Great Gatsby", "F. Scott Fitzgerald", "Classic", 1925, 218),
            BookDto("4", "The Hobbit", "J.R.R. Tolkien", "Fantasy", 1937, 310),
            BookDto("5", "Harry Potter and the Philosopher's Stone", "J.K. Rowling", "Fantasy", 1997, 223),
            BookDto("6", "Pride and Prejudice", "Jane Austen", "Romance", 1813, 279),
            BookDto("7", "The Da Vinci Code", "Dan Brown", "Thriller", 2003, 454),
            BookDto("8", "The Alchemist", "Paulo Coelho", "Fiction", 1988, 163)
        )
    }
}

data class BookDto(
    val id: String,
    val title: String,
    val author: String,
    val genre: String,
    val year: Int,
    val pages: Int
)