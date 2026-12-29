package com.estantelivre.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.estantelivre.dto.BookCreateRequest;
import com.estantelivre.dto.BookResponse;
import com.estantelivre.entity.Book;
import com.estantelivre.entity.Library;
import com.estantelivre.exception.BookNotFoundException;
import com.estantelivre.mapper.BookMapper;
import com.estantelivre.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;
    
    private final LibraryService libraryService;

    private final TransactionService transactionService;

    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, LibraryService libraryService, TransactionService transactionService, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.libraryService = libraryService;
        this.transactionService = transactionService;
        this.bookMapper = bookMapper;
    }

    @Transactional
    public BookResponse register(BookCreateRequest bookCreateRequest) {
        Library library = libraryService.retrieveEntityByQrCode(bookCreateRequest.qrCode());

        Book newBook = new Book(
                bookCreateRequest.title(),
                bookCreateRequest.author(),
                bookCreateRequest.description(),
                bookCreateRequest.condition(),
                library);

        Book savedBook = bookRepository.save(newBook);

        transactionService.registerBook(savedBook);

        return bookMapper.toResponse(savedBook);
    }

    @Transactional(readOnly = true)
    public List<BookResponse> retrieveAll() {
        
        return bookRepository.findAll().stream()
                .map(book -> bookMapper.toResponse(book))
                .toList();
    }

    @Transactional(readOnly = true)
    public BookResponse retrieveById(Long id) {

        Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found"));

        return bookMapper.toResponse(book);
    }

    @Transactional(readOnly = true)
    public Book retrieveEntityById(Long id) {

        return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found"));
    }
}
