package com.agatem.proyecto2.external.provider;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.AppException;
import com.agatem.proyecto2.external.dto.UserDto;

import tools.jackson.core.JacksonException;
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

        var result = new ArrayList<UserDto>();

        try (var stream = Files.list(BASE_PATH)) {

            for (var path : stream.filter(this::isJson).toList()) {
                var user = readUserSafely(path);
                result.add(user);
            }

        } catch (IOException e) {
            throw new AppException("Error leyendo la carpeta de usuarios", e);
        }

        return result;
    }

    @Override
    public Optional<UserDto> findById(Long id) throws AppException {
        Path file = BASE_PATH.resolve(id + ".json");

        if (Files.exists(file)) {
            return Optional.of(readUserSafely(file));
        }

        return Optional.empty();
    }

    private UserDto readUserSafely(Path path) throws AppException {
        try {
            return objectMapper.readValue(path, UserDto.class);
        } catch (JacksonException e) {
            throw new AppException("Error leyendo " + path, e);
        }
    }

    private boolean isJson(Path path) {
        return !Files.isDirectory(path) && path.getFileName().toString().endsWith(".json");
    }
}
