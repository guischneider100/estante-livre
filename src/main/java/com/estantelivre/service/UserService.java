package com.estantelivre.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.estantelivre.dto.UserCreateRequest;
import com.estantelivre.dto.UserResponse;
import com.estantelivre.entity.User;
import com.estantelivre.exception.UserNotFoundException;
import com.estantelivre.mapper.UserMapper;
import com.estantelivre.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Transactional
    public UserResponse register(UserCreateRequest userCreateRequest) {

        return userMapper.toResponse(userRepository.save(userMapper.toEntity(userCreateRequest)));
    }

    @Transactional(readOnly = true)
    public UserResponse retrieveById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));

        return userMapper.toResponse(user);
    }
    
    @Transactional(readOnly = true)
    public User retrieveEntityById(Long id) {
        
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
    }
}
