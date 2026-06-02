package com.pucetec.ae1473exam1.services

import com.pucetec.ae1473exam1.dto.BookRequest
import com.pucetec.ae1473exam1.dto.BookResponse
import com.pucetec.ae1473exam1.entities.Book
import com.pucetec.ae1473exam1.repositories.BookRepository
import org.springframework.stereotype.Service

@Service
class BookService(private val bookRepository: BookRepository) {

    fun createBook(request: BookRequest): BookResponse {
        // 1. Normalizar título y autor (quitar espacios y poner mayúsculas)
        val normalizedTitle = capitalizeWords(request.title)
        val normalizedAuthor = capitalizeWords(request.author)

        // 2. Guardar la entidad mapeada en la BD
        val bookEntity = Book(
            title = normalizedTitle,
            author = normalizedAuthor,
            priceUsd = request.priceUsd
        )
        val savedBook = bookRepository.save(bookEntity)

        // 3. Retornar el Response calculado
        return mapToResponse(savedBook)
    }

    fun getAllBooks(): List<BookResponse> {
        // 1. Obtener todos los libros usando únicamente findAll()
        val books = bookRepository.findAll()

        // 2. Mapear a DTOs y ordenar alfabéticamente por 'title' en memoria
        return books.map { mapToResponse(it) }
            .sortedBy { it.title }
    }

    // Métodos auxiliares para la lógica de negocio requerida
    private fun capitalizeWords(text: String): String {
        return text.trim()
            .split("\\s+".toRegex())
            .filter { it.isNotEmpty() }
            .joinToString(" ") { word ->
                word.lowercase().replaceFirstChar { it.uppercase() }
            }
    }

    private fun mapToResponse(book: Book): BookResponse {
        val slug = book.title.lowercase().replace(" ", "-")
        val finalPrice = book.priceUsd * 1.12 // 12% de IVA

        return BookResponse(
            id = book.id,
            title = book.title,
            author = book.author,
            slug = slug,
            priceUsd = book.priceUsd,
            finalPrice = finalPrice
        )
    }
}