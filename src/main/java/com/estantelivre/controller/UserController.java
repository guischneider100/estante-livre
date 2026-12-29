package com.estantelivre.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.estantelivre.dto.UserCreateRequest;
import com.estantelivre.dto.UserResponse;
import com.estantelivre.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody @Valid UserCreateRequest userCreateRequest) {
        return ResponseEntity.ok(userService.register(userCreateRequest));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> retrieveById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.retrieveById(id));
    }
    
}
