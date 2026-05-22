package com.agatem.proyecto2.external.provider;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.exception.AppException;
import com.agatem.proyecto2.external.dto.BrawlerDto;
import com.agatem.proyecto2.external.dto.BrawlersDto;

import tools.jackson.databind.ObjectMapper;

public class ApiBrawlerProvider implements ExternalBrawlerProvider {

    private final URI BASE_URL = URI.create("https://api.brawlify.com");

    private final HttpClient client;
    private final ObjectMapper objectMapper;

    public ApiBrawlerProvider(HttpClient client, ObjectMapper objectMapper) {
        this.client = client;
        this.objectMapper = objectMapper;
    }

    @Override
    public List<BrawlerDto> findAll() throws AppException {
        var url = BASE_URL.resolve("/v1/brawlers");

        var response = request_GET(url);

        if (response.statusCode() != 200) {
            throw new AppException(
                    "Error HTTP al obtener brawlers. Status: " + response.statusCode());
        }

        var brawlers = objectMapper.readValue(response.body(), BrawlersDto.class);
        brawlers.getList().forEach(this::fixRarityColor);
        return brawlers.getList();
    }

    @Override
    public Optional<BrawlerDto> findById(Long id) throws AppException {
        var url = BASE_URL.resolve("/v1/brawlers/" + id);

        var response = request_GET(url);

        if (response.statusCode() == 404) {
            return Optional.empty();
        }

        if (response.statusCode() != 200) {
            throw new AppException(
                    "Error HTTP al obtener al brawler: " + response.statusCode());
        }

        var brawler = objectMapper.readValue(response.body(), BrawlerDto.class);
        fixRarityColor(brawler);
        return Optional.of(brawler);
    }

    private void fixRarityColor(BrawlerDto brawler) {
        brawler.getRarity().setColor(brawler.getRarity().getColor().replace("v", ""));
    }

    private HttpResponse<String> request_GET(URI url) throws AppException {
        try {
            var request = HttpRequest.newBuilder()
                    .uri(url)
                    .GET()
                    .build();

            return client.send(request, HttpResponse.BodyHandlers.ofString());

        } catch (IOException e) {
            throw new AppException("Error de comunicación con la API", e);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AppException("Operación interrumpida", e);
        }
    }
}
