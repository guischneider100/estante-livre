package com.estantelivre.mapper;

import org.mapstruct.Mapper;

import com.estantelivre.dto.UserCreateRequest;
import com.estantelivre.dto.UserResponse;
import com.estantelivre.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    UserResponse toResponse(User user);

    User toEntity(UserCreateRequest userCreateRequest);
}
