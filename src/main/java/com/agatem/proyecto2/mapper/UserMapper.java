package com.agatem.proyecto2.mapper;

import com.agatem.proyecto2.external.dto.UserDto;
import com.agatem.proyecto2.persistence.entity.User;

public class UserMapper {

    public static User toEntity(UserDto dto) {
        var entity = new User();
        entity.setId(dto.getId());
        entity.setUsername(dto.getName());
        entity.setEmail(dto.getEmail());
        return entity;
    }
}
