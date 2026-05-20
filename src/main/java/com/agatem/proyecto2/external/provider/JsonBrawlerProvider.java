package com.agatem.proyecto2.external.provider;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.exception.AppException;
import com.agatem.proyecto2.external.dto.BrawlerDto;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

public class JsonBrawlerProvider implements ExternalBrawlerProvider {

    private final Path BASE_PATH = Path.of("data", "brawlers");

    private final ObjectMapper objectMapper;

    public JsonBrawlerProvider(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public List<BrawlerDto> findAll() throws AppException {
        if (!Files.exists(BASE_PATH)) {
            return List.of();
        }

        var result = new ArrayList<BrawlerDto>();

        try (var stream = Files.list(BASE_PATH)) {

            for (var path : stream.filter(this::isJson).toList()) {
                var brawler = readBrawlerSafely(path);
                result.add(brawler);
            }

        } catch (IOException e) {
            throw new AppException("Error leyendo la carpeta de brawlers", e);
        }

        return result;
    }

    @Override
    public Optional<BrawlerDto> findById(Long id) throws AppException {
        Path file = BASE_PATH.resolve(id + ".json");

        if (Files.exists(file)) {
            return Optional.of(readBrawlerSafely(file));
        }

        return Optional.empty();
    }

    private BrawlerDto readBrawlerSafely(Path path) throws AppException {
        try {
            return objectMapper.readValue(path, BrawlerDto.class);
        } catch (JacksonException e) {
            throw new AppException("Error leyendo " + path, e);
        }
    }

    private boolean isJson(Path path) {
        return !Files.isDirectory(path) && path.getFileName().toString().endsWith(".json");
    }
}
