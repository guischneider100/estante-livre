package com.estantelivre.mapper;

import org.mapstruct.Mapper;

import com.estantelivre.dto.LibraryCreateRequest;
import com.estantelivre.dto.LibraryResponse;
import com.estantelivre.entity.Library;

@Mapper(componentModel = "spring")
public interface LibraryMapper {

    LibraryResponse toResponse(Library library);
    
    Library toEntity(LibraryCreateRequest libraryCreateRequest);
}
