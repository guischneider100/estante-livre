package com.estantelivre.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.estantelivre.dto.TransactionCreateRequest;
import com.estantelivre.dto.TransactionResponse;
import com.estantelivre.entity.Book;
import com.estantelivre.entity.Library;
import com.estantelivre.entity.Transaction;
import com.estantelivre.entity.User;
import com.estantelivre.enums.TransactionConfirmationStatus;
import com.estantelivre.enums.TransactionType;
import com.estantelivre.exception.BookNotFoundException;
import com.estantelivre.mapper.TransactionMapper;
import com.estantelivre.repository.BookRepository;
import com.estantelivre.repository.TransactionRepository;

@Service
public class TransactionService {

        private final TransactionRepository transactionRepository;
        private final BookRepository bookRepository;

        private final LibraryService libraryService;
        private final UserService userService;

        private final TransactionMapper transactionMapper;

        public TransactionService(TransactionRepository transactionRepository, BookRepository bookRepository,
                        LibraryService libraryService, UserService userService, TransactionMapper transactionMapper) {
                this.transactionRepository = transactionRepository;
                this.bookRepository = bookRepository;
                this.libraryService = libraryService;
                this.userService = userService;
                this.transactionMapper = transactionMapper;
        }

        @Transactional
        public void registerBook(Book book) {

                createTransaction(TransactionType.REGISTRATION, book, null);
        }

        @Transactional
        public TransactionResponse withdrawBook(TransactionCreateRequest transactionCreateRequest) {
                Book book = getBookOrThrow(transactionCreateRequest.bookId());

                return transactionMapper.toResponse(createTransaction(TransactionType.WITHDRAWAL, book, null));
        }

        @Transactional
        public TransactionResponse returnBook(TransactionCreateRequest transactionCreateRequest) {
                Book book = getBookOrThrow(transactionCreateRequest.bookId());

                return transactionMapper.toResponse(createTransaction(TransactionType.RETURN, book, null));
        }

        @Transactional
        public TransactionResponse transferBook(TransactionCreateRequest transactionCreateRequest) {
                Book book = getBookOrThrow(transactionCreateRequest.bookId());

                return transactionMapper.toResponse(createTransaction(TransactionType.TRANSFER, book,
                                transactionCreateRequest.libraryQrCode()));
        }

        @Transactional
        public TransactionResponse acquireBook(TransactionCreateRequest transactionCreateRequest) {
                Book book = getBookOrThrow(transactionCreateRequest.bookId());

                return transactionMapper.toResponse(createTransaction(TransactionType.ACQUISITION, book, null));
        }

        private Book getBookOrThrow(Long bookId) {
                return bookRepository.findById(bookId)
                                .orElseThrow(() -> new BookNotFoundException("Book not found"));
        }

        private record LibraryLocations(
                        Library origin,
                        Library destination) {
        }

        private Transaction createTransaction(TransactionType transactionType, Book book, String libraryQrCode) {

                User user = userService.retrieveEntityById(1L);

                LibraryLocations libraryLocations = switch (transactionType) {
                        case REGISTRATION, RETURN -> new LibraryLocations(null, book.getLibrary());
                        case WITHDRAWAL, ACQUISITION -> new LibraryLocations(book.getLibrary(), null);
                        case TRANSFER -> new LibraryLocations(book.getLibrary(),
                                        libraryService.retrieveEntityByQrCode(libraryQrCode));
                };

                Transaction transaction = new Transaction(book,
                                user,
                                transactionType,
                                TransactionConfirmationStatus.PENDING,
                                libraryLocations.origin(),
                                libraryLocations.destination(),
                                book.getStatus(),
                                book.getBorrower());

                return transactionRepository.save(transaction);
        }
}
