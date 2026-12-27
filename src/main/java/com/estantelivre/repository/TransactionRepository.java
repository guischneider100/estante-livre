package com.estantelivre.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estantelivre.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {

}