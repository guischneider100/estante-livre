package com.estantelivre.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.estantelivre.dto.TransactionCreateRequest;
import com.estantelivre.dto.TransactionResponse;
import com.estantelivre.entity.Book;
import com.estantelivre.entity.Library;
import com.estantelivre.entity.Transaction;
import com.estantelivre.entity.User;
import com.estantelivre.enums.BookStatus;
import com.estantelivre.enums.TransactionConfirmationStatus;
import com.estantelivre.enums.TransactionType;
import com.estantelivre.exception.BookNotFoundException;
import com.estantelivre.exception.IncorrectLibraryLocationException;
import com.estantelivre.exception.InvalidOperationException;
import com.estantelivre.exception.InvalidUserException;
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

        private final Long testUserId = 1L;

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

                validateBookLibrary(book, transactionCreateRequest.libraryQrCode());

                validateBookStatus(book, BookStatus.AVAILABLE);

                Transaction transaction = createTransaction(TransactionType.WITHDRAWAL, book, null);

                updateBookStatus(book, BookStatus.WITHDRAWN);
                book.setBorrower(userService.retrieveEntityById(testUserId));

                return transactionMapper.toResponse(transaction);
        }

        @Transactional
        public TransactionResponse returnBook(TransactionCreateRequest transactionCreateRequest) {
                Book book = getBookOrThrow(transactionCreateRequest.bookId());
                User user = userService.retrieveEntityById(testUserId);

                validateBookLibrary(book, transactionCreateRequest.libraryQrCode());

                validateBookStatus(book, BookStatus.WITHDRAWN);

                validateBorrower(book, user);

                Transaction transaction = createTransaction(TransactionType.RETURN, book, null);

                updateBookStatus(book, BookStatus.AVAILABLE);
                book.setBorrower(null);

                return transactionMapper.toResponse(transaction);
        }

        @Transactional
        public TransactionResponse transferBook(TransactionCreateRequest transactionCreateRequest) {
                Book book = getBookOrThrow(transactionCreateRequest.bookId());
                User user = userService.retrieveEntityById(testUserId);

                Library library = libraryService.retrieveEntityByQrCode(transactionCreateRequest.libraryQrCode());

                if(book.getLibrary().getId().equals(library.getId())) 
                        throw new InvalidOperationException("Book belongs to this library");

                validateBookStatus(book, BookStatus.WITHDRAWN);

                validateBorrower(book, user);

                Transaction transaction = createTransaction(TransactionType.TRANSFER, book, transactionCreateRequest.libraryQrCode());

                updateBookStatus(book, BookStatus.AVAILABLE);
                book.setLibrary(library);
                book.setConfirmed(false);
                book.setBorrower(null);

                return transactionMapper.toResponse(transaction);
        }

        @Transactional
        public TransactionResponse acquireBook(TransactionCreateRequest transactionCreateRequest) {
                Book book = getBookOrThrow(transactionCreateRequest.bookId());
                User user = userService.retrieveEntityById(testUserId);

                validateBookStatus(book, BookStatus.WITHDRAWN);

                validateBorrower(book, user);

                Transaction transaction = createTransaction(TransactionType.ACQUISITION, book, null);

                updateBookStatus(book, BookStatus.ACQUIRED);
                book.setOwner(user);
                book.setBorrower(null);

                return transactionMapper.toResponse(transaction);
        }

        private Book getBookOrThrow(Long bookId) {
                return bookRepository.findById(bookId)
                                .orElseThrow(() -> new BookNotFoundException("Book not found"));
        }

        private Transaction createTransaction(TransactionType transactionType, Book book, String libraryQrCode) {

                User user = userService.retrieveEntityById(testUserId);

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

        private void updateBookStatus(Book book, BookStatus bookStatus) {
                book.setStatus(bookStatus);
        }

        private void validateBookLibrary(Book book, String libraryQrCode) {
                Library library = libraryService.retrieveEntityByQrCode(libraryQrCode);

                if(!book.getLibrary().getId().equals(library.getId())) 
                        throw new IncorrectLibraryLocationException("Book doesn't belong to this library");
        }

        private void validateBookStatus(Book book, BookStatus expectedBookStatus) {
                if(book.getStatus() != expectedBookStatus) 
                        throw new InvalidOperationException("Book is not available for this operation");
        }

        private void validateBorrower(Book book, User user) {
                if(!book.getBorrower().getId().equals(user.getId())) 
                        throw new InvalidUserException("Book doens't belong to this user");
        }

        private record LibraryLocations(
                        Library origin,
                        Library destination) {
        }
}
