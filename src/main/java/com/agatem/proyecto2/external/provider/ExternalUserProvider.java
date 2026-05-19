package com.agatem.proyecto2.external.provider;

import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.AppException;
import com.agatem.proyecto2.external.dto.UserDto;

public interface ExternalUserProvider {
    List<UserDto> findAll() throws AppException;

    Optional<UserDto> findById(Long id) throws AppException;
}
