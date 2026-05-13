package com.agatem.proyecto2.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiService {
    private final HttpClient client;

    public ApiService(HttpClient client) {
        this.client = client;
    }

    public String get(URI url) throws IOException, InterruptedException {
        var request = HttpRequest.newBuilder()
                .uri(url)
                .GET()
                .build();

        var response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}
