package com.estantelivre.exception;

public class LibraryNotFoundException extends ResourceNotFoundException {
    
    public LibraryNotFoundException(String message) {
        super(message);
    }

}
