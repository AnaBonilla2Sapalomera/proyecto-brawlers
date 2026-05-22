package com.agatem.proyecto2.factory;

import java.net.http.HttpClient;
import java.util.Map;

import com.agatem.proyecto2.enums.ExternalSourceType;
import com.agatem.proyecto2.external.provider.ApiBrawlerProvider;
import com.agatem.proyecto2.external.provider.ExternalBrawlerProvider;
import com.agatem.proyecto2.external.provider.JsonBrawlerProvider;

import tools.jackson.databind.ObjectMapper;

public class ExternalBrawlerProviderFactory {

    private final Map<ExternalSourceType, ExternalBrawlerProvider> providers;

    public ExternalBrawlerProviderFactory(HttpClient client, ObjectMapper objectMapper) {
        providers = Map.of(
                ExternalSourceType.JSON, new JsonBrawlerProvider(objectMapper),
                ExternalSourceType.API, new ApiBrawlerProvider(client, objectMapper));
    }

    public ExternalBrawlerProvider getProvider(ExternalSourceType type) {
        return providers.get(type);
    }
}
