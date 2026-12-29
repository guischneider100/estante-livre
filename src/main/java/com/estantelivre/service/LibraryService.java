package com.estantelivre.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.estantelivre.dto.LibraryCreateRequest;
import com.estantelivre.dto.LibraryResponse;
import com.estantelivre.entity.Library;
import com.estantelivre.exception.DuplicatedLibraryRegisterException;
import com.estantelivre.exception.LibraryNotFoundException;
import com.estantelivre.mapper.LibraryMapper;
import com.estantelivre.repository.LibraryRepository;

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
        if (libraryRepository.findByQrCode(libraryCreateRequest.qrCode()).isPresent())
            throw new DuplicatedLibraryRegisterException("Library already registered");

        return libraryMapper.toResponse(
                libraryRepository.save(
                        libraryMapper.toEntity(libraryCreateRequest)));
    }

    @Transactional(readOnly = true)
    public List<LibraryResponse> retrieveAll() {

        return libraryRepository.findAll().stream()
                .map(library -> libraryMapper.toResponse(library))
                .toList();
    }

    @Transactional(readOnly = true)
    public LibraryResponse retrieveById(Long id) {

        Library library = libraryRepository.findById(id)
                .orElseThrow(() -> new LibraryNotFoundException("Library not found"));

        return libraryMapper.toResponse(library);
    }

    @Transactional(readOnly = true)
    public LibraryResponse retrieveByQrCode(String qrCode) {

        Library library = libraryRepository.findByQrCode(qrCode)
                .orElseThrow(() -> new LibraryNotFoundException("Library not found"));

        return libraryMapper.toResponse(library);
    }

    @Transactional(readOnly = true)
    public Library retrieveEntityByQrCode(String qrCode) {

        return libraryRepository.findByQrCode(qrCode)
                .orElseThrow(() -> new LibraryNotFoundException("Library not found"));
    }

}
