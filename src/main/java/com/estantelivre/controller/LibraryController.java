package com.estantelivre.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.estantelivre.dto.LibraryCreateRequest;
import com.estantelivre.dto.LibraryResponse;
import com.estantelivre.service.LibraryService;

import jakarta.validation.Valid;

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
    
    @GetMapping
    public ResponseEntity<List<LibraryResponse>> retrieveAll() {
        return ResponseEntity.ok(libraryService.retrieveAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LibraryResponse> retrieveById(@PathVariable Long id) {
        return ResponseEntity.ok(libraryService.retrieveById(id));
    }

    @GetMapping("/qr/{qrCode}")
    public ResponseEntity<LibraryResponse> retrieveByQrCode(@PathVariable String qrCode) {
        return ResponseEntity.ok(libraryService.retrieveByQrCode(qrCode));
    }
    
}
