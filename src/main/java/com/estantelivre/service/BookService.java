package com.estantelivre.service;

import org.springframework.stereotype.Service;

import com.estantelivre.dto.BookCreateRequest;
import com.estantelivre.dto.BookResponse;
import com.estantelivre.entity.Book;
import com.estantelivre.entity.Library;
import com.estantelivre.exception.LibraryNotFoundException;
import com.estantelivre.mapper.BookMapper;
import com.estantelivre.repository.BookRepository;
import com.estantelivre.repository.LibraryRepository;

import jakarta.transaction.Transactional;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final LibraryRepository libraryRepository;

    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, LibraryRepository libraryRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.libraryRepository = libraryRepository;
        this.bookMapper = bookMapper;
    }

    @Transactional
    public BookResponse register(BookCreateRequest bookCreateRequest) {
        Library library = libraryRepository.findByQrCode(bookCreateRequest.qrCode())
                .orElseThrow(() -> new LibraryNotFoundException("Library not found"));

        Book newBook = new Book(
                bookCreateRequest.title(),
                bookCreateRequest.author(),
                bookCreateRequest.description(),
                bookCreateRequest.condition(),
                library);

        return bookMapper.toResponse(bookRepository.save(newBook));
    }
}
