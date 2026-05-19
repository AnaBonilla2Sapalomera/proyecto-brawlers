package com.agatem.proyecto2.external.provider;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.AppException;
import com.agatem.proyecto2.external.dto.UserDto;

import tools.jackson.databind.ObjectMapper;

public class JsonUserProvider implements ExternalUserProvider {

    private final Path BASE_PATH = Path.of("data", "users");

    private final ObjectMapper objectMapper;

    public JsonUserProvider(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public List<UserDto> findAll() throws AppException {
        if (!Files.exists(BASE_PATH)) {
            return List.of();
        }

        try (var stream = Files.list(BASE_PATH)) {
            return stream
                    .filter(p -> p.getFileName().toString().endsWith(".json"))
                    .map(this::readUserSafely)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();

        } catch (IOException e) {
            throw new AppException("Error leyendo usuarios desde JSON", e);
        }
    }

    @Override
    public Optional<UserDto> findById(Long id) throws AppException {
        Path file = BASE_PATH.resolve(id + ".json");

        if (Files.exists(file)) {
            return readUserSafely(file);
        }

        return Optional.empty();
    }

    private Optional<UserDto> readUserSafely(Path path) {
        return Optional.of(objectMapper.readValue(path, UserDto.class));
    }
}
