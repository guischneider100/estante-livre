package com.estantelivre.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estantelivre.entity.UserLibraryRole;

public interface UserLibraryRoleRepository extends JpaRepository<UserLibraryRole,Long> {
    
}
