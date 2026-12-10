package com.aldi.perpustakaanmini.data

import com.aldi.perpustakaanmini.model.Book

/** Repository sementara: data masih berasal dari memori, belum menggunakan DB Room maupun API. */
class BookRepository {
    fun getAllBooks(): List<Book> = sampleBooks
}