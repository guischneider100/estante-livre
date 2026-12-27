package com.estantelivre.dto;

import com.estantelivre.enums.BookCondition;
import com.estantelivre.enums.BookStatus;

public record BookResponse(
    Long id,
    String title,
    String author,
    String description, 
    BookCondition condition,
    BookStatus status,
    boolean isConfirmed,
    Long libraryId,
    String libraryName
) {}
