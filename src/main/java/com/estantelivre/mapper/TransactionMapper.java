package com.estantelivre.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.estantelivre.dto.TransactionResponse;
import com.estantelivre.entity.Transaction;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    @Mapping(target = "bookId", source = "book.id")
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "originLibraryId", source = "origin.id")
    @Mapping(target = "destinationLibraryId", source = "destination.id")
    TransactionResponse toResponse(Transaction transaction);

}
