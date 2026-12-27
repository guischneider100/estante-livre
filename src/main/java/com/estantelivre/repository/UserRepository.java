package com.estantelivre.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estantelivre.entity.User;

public interface UserRepository extends JpaRepository<User,Long>{

}