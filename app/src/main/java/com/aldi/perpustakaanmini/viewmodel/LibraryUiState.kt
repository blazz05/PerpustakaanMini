package com.aldi.perpustakaanmini.viewmodel

import com.aldi.perpustakaanmini.model.Book


/** Satu representasi state yang diperlukan antarmuka. */
data class LibraryUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = "",
    val favoriteIds: Set<String> = emptySet(),
    val onlyAvailable: Boolean = false
) {
    val visibleBooks: List<Book>
        get() = books.filter { book ->
            val matchesQuery = book.title.contains(searchQuery, ignoreCase = true) ||
                    book.author.contains(searchQuery, ignoreCase = true)
            val matchesStock = !onlyAvailable || book.stock > 0
            matchesQuery && matchesStock
        }

    val favoriteBooks: List<Book>
        get() = books.filter { it.id in favoriteIds }
}