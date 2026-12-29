package com.estantelivre.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.estantelivre.enums.BookStatus;
import com.estantelivre.enums.TransactionConfirmationStatus;
import com.estantelivre.enums.TransactionType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "confirmation_status", nullable = false)
    private TransactionConfirmationStatus confirmationStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "origin_library_id")
    private Library origin;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_library_id")
    private Library destination;

    @Enumerated(EnumType.STRING)
    @Column(name = "previous_book_status")
    private BookStatus previousBookStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "previous_borrower_id")
    private User previousBorrower;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Transaction() {
    }

    public Transaction(Book book, User user, TransactionType type, TransactionConfirmationStatus confirmationStatus,
            Library origin, Library destination, BookStatus previousBookStatus, User previousBorrower) {
        this.book = book;
        this.user = user;
        this.type = type;
        this.confirmationStatus = confirmationStatus;
        this.origin = origin;
        this.destination = destination;
        this.previousBookStatus = previousBookStatus;
        this.previousBorrower = previousBorrower;
    }

    public Long getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public TransactionConfirmationStatus getConfirmationStatus() {
        return confirmationStatus;
    }

    public void setConfirmationStatus(TransactionConfirmationStatus confirmationStatus) {
        this.confirmationStatus = confirmationStatus;
    }

    public Library getOrigin() {
        return origin;
    }

    public void setOrigin(Library origin) {
        this.origin = origin;
    }

    public Library getDestination() {
        return destination;
    }

    public void setDestination(Library destination) {
        this.destination = destination;
    }

    public BookStatus getPreviousBookStatus() {
        return previousBookStatus;
    }

    public void setPreviousBookStatus(BookStatus previousBookStatus) {
        this.previousBookStatus = previousBookStatus;
    }

    public User getPreviousBorrower() {
        return previousBorrower;
    }

    public void setPreviousBorrower(User previousBorrower) {
        this.previousBorrower = previousBorrower;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
