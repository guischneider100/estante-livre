package com.estantelivre.exception;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleLibraryNotFound(ResourceNotFoundException exception) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                             .body(exception.getMessage());
    }

    @ExceptionHandler(DuplicatedLibraryRegisterException.class)
    public ResponseEntity<String> handleDuplicatedLibraryRegister(DuplicatedLibraryRegisterException exception) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                             .body(exception.getMessage());
    }

    @ExceptionHandler(IncorrectLibraryLocationException.class)
    public ResponseEntity<String> handleIncorrectLibraryLocation(IncorrectLibraryLocationException exception) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .body(exception.getMessage());
    }

    @ExceptionHandler(InvalidOperationException.class)
    public ResponseEntity<String> handleInvalidOperation(InvalidOperationException exception) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .body(exception.getMessage());
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<String> handleDatabasePersistenceError(DataAccessException exception) {
    
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                             .body("An error occurred while accessing the database.");
    }
}
