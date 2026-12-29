package com.estantelivre.dto;

import jakarta.validation.constraints.NotNull;

public record TransactionCreateRequest(
    @NotNull
    Long bookId,

    @NotNull
    String libraryQrCode
) {}
