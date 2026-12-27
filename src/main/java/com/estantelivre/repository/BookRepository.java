package com.estantelivre.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estantelivre.entity.Book;

public interface BookRepository extends JpaRepository<Book,Long> {

    
}