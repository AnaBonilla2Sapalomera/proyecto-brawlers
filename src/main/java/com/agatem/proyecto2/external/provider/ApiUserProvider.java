package com.agatem.proyecto2.external.provider;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.AppException;
import com.agatem.proyecto2.external.dto.UserDto;
import com.agatem.proyecto2.external.dto.UsersDto;

import tools.jackson.databind.ObjectMapper;

public class ApiUserProvider implements ExternalUserProvider {

    private final URI BASE_URL = URI.create("http://127.0.0.1:8000");

    private final HttpClient client;
    private final ObjectMapper objectMapper;

    public ApiUserProvider(HttpClient client, ObjectMapper objectMapper) {
        this.client = client;
        this.objectMapper = objectMapper;
    }

    @Override
    public List<UserDto> findAll() throws AppException {
        var url = BASE_URL.resolve("/api/users");

        try {
            var response = request_GET(url);

            if (response.statusCode() != 200) {
                throw new AppException(
                        "Error HTTP al obtener usuarios. Status: " + response.statusCode());
            }

            var usersDto = objectMapper.readValue(response.body(), UsersDto.class);
            return usersDto.getUsers();

        } catch (IOException e) {
            throw new AppException("Error de comunicación con la API", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AppException("Operación interrumpida", e);
        }
    }

    @Override
    public Optional<UserDto> findById(Long id) throws AppException {
        var url = BASE_URL.resolve("/api/users/" + id);

        try {
            var response = request_GET(url);

            if (response.statusCode() == 404) {
                return Optional.empty();
            }

            if (response.statusCode() != 200) {
                throw new AppException(
                        "Error HTTP al obtener al usuario: " + response.statusCode());
            }

            var user = objectMapper.readValue(response.body(), UserDto.class);
            return Optional.of(user);

        } catch (IOException e) {
            throw new AppException("Error de comunicación con la API", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AppException("Operación interrumpida", e);
        }
    }

    private HttpResponse<String> request_GET(URI url) throws IOException, InterruptedException {
        var request = HttpRequest.newBuilder()
                .uri(url)
                .GET()
                .build();

        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
