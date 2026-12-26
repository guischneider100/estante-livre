package com.estantelivre.entity;

import com.estantelivre.enums.LibraryRole;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_library_roles")
public class UserLibraryRole {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "library_id", nullable = false)
    private Library library;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private LibraryRole role;

    protected UserLibraryRole() {}

    public User getUser() {
        return user;
    }

    public Library getLibrary() {
        return library;
    }

    public LibraryRole getRole() {
        return role;
    }
}
