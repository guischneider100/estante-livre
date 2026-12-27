package com.estantelivre.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.estantelivre.dto.BookResponse;
import com.estantelivre.entity.Book;

@Mapper(componentModel = "spring")
public interface BookMapper {

    @Mapping(target = "libraryId", source = "library.id")
    @Mapping(target = "libraryName", source = "library.name")
    BookResponse toResponse(Book book);
}
