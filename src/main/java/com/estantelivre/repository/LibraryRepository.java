package com.estantelivre.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estantelivre.entity.Library;

public interface LibraryRepository extends JpaRepository<Library,Long> {

    Optional<Library> findByQrCode(String qrCode);
    
}