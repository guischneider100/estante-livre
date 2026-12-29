package com.estantelivre.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.estantelivre.dto.BookCreateRequest;
import com.estantelivre.dto.BookResponse;
import com.estantelivre.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/register")
    public ResponseEntity<BookResponse> register(@RequestBody @Valid BookCreateRequest bookCreateRequest) {
        return ResponseEntity.ok(bookService.register(bookCreateRequest));
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> retrieveAll() {
        return ResponseEntity.ok(bookService.retrieveAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> retrieveById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.retrieveById(id));
    }
    
    
}
