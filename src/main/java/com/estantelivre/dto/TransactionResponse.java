package com.estantelivre.dto;

import com.estantelivre.enums.TransactionConfirmationStatus;
import com.estantelivre.enums.TransactionType;

public record TransactionResponse (
    Long id,
    Long bookId,
    Long userId,
    TransactionType type,
    TransactionConfirmationStatus confirmationStatus,
    Long originLibraryId,
    Long destinationLibraryId
) {}
