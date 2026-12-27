package com.estantelivre.dto;

import com.estantelivre.enums.BookCondition;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookCreateRequest(
    @NotBlank
    String title,

    @NotBlank
    String author,

    String description, 

    @NotNull
    BookCondition condition, 

    @NotBlank
    String qrCode
) {}
