package com.estantelivre.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.estantelivre.dto.LibraryCreateRequest;
import com.estantelivre.dto.LibraryResponse;
import com.estantelivre.service.LibraryService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/libraries")
public class LibraryController {
    
    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PostMapping("/register")
    public ResponseEntity<LibraryResponse> register(@RequestBody @Valid LibraryCreateRequest libraryCreateRequest) {
        return ResponseEntity.ok(libraryService.register(libraryCreateRequest));
    }
    
}
