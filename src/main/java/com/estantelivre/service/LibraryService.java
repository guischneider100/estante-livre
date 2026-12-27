package com.estantelivre.service;

import org.springframework.stereotype.Service;

import com.estantelivre.dto.LibraryCreateRequest;
import com.estantelivre.dto.LibraryResponse;
import com.estantelivre.exception.DuplicatedLibraryRegisterException;
import com.estantelivre.mapper.LibraryMapper;
import com.estantelivre.repository.LibraryRepository;

import jakarta.transaction.Transactional;

@Service
public class LibraryService {

    private final LibraryRepository libraryRepository;

    private final LibraryMapper libraryMapper;

    public LibraryService(LibraryRepository libraryRepository, LibraryMapper libraryMapper) {
        this.libraryRepository = libraryRepository;
        this.libraryMapper = libraryMapper;
    }

    @Transactional
    public LibraryResponse register(LibraryCreateRequest libraryCreateRequest) {
        if(libraryRepository.findByQrCode(libraryCreateRequest.qrCode()).isPresent()) 
            throw new DuplicatedLibraryRegisterException("Library already registered");
        
        return libraryMapper.toResponse(
                libraryRepository.save(
                    libraryMapper.toEntity(libraryCreateRequest)));
    }
}
