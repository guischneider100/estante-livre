package com.estantelivre.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.estantelivre.dto.TransactionCreateRequest;
import com.estantelivre.dto.TransactionResponse;
import com.estantelivre.service.TransactionService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/withdraw-book")
    public ResponseEntity<TransactionResponse> withdrawBook(@RequestBody @Valid TransactionCreateRequest transactionCreateRequest) {
        return ResponseEntity.ok(transactionService.withdrawBook(transactionCreateRequest));
    }
    
    @PostMapping("/return-book")
    public ResponseEntity<TransactionResponse> returnBook(@RequestBody @Valid TransactionCreateRequest transactionCreateRequest) {
        return ResponseEntity.ok(transactionService.returnBook(transactionCreateRequest));
    }

    @PostMapping("/transfer-book")
    public ResponseEntity<TransactionResponse> transferBook(@RequestBody @Valid TransactionCreateRequest transactionCreateRequest) {
        return ResponseEntity.ok(transactionService.transferBook(transactionCreateRequest));
    }

    @PostMapping("/acquire-book")
    public ResponseEntity<TransactionResponse> acquireBook(@RequestBody @Valid TransactionCreateRequest transactionCreateRequest) {
        return ResponseEntity.ok(transactionService.acquireBook(transactionCreateRequest));
    }
}
