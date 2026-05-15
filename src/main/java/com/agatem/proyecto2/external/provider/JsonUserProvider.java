package com.agatem.proyecto2.external.provider;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.external.dto.UserDto;

import tools.jackson.databind.ObjectMapper;

public class JsonUserProvider implements ExternalUserProvider {

    private final Path PASE_PATH = Path.of("data", "users");

    private final ObjectMapper objectMapper;

    public JsonUserProvider(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public List<UserDto> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public Optional<UserDto> findById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }
}
