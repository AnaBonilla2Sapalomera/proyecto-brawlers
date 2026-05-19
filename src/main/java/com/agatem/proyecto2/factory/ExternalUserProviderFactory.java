package com.agatem.proyecto2.factory;

import java.net.http.HttpClient;
import java.util.Map;

import com.agatem.proyecto2.external.provider.ApiUserProvider;
import com.agatem.proyecto2.external.provider.ExternalUserProvider;
import com.agatem.proyecto2.external.provider.JsonUserProvider;
import com.agatem.proyecto2.view.enums.ExternalSourceType;

import tools.jackson.databind.ObjectMapper;

public class ExternalUserProviderFactory {

    private final Map<ExternalSourceType, ExternalUserProvider> providers;

    public ExternalUserProviderFactory(HttpClient client, ObjectMapper objectMapper) {
        providers = Map.of(
                ExternalSourceType.JSON, new JsonUserProvider(objectMapper),
                ExternalSourceType.API, new ApiUserProvider(client, objectMapper));
    }

    public ExternalUserProvider getProvider(ExternalSourceType type) {
        return providers.get(type);
    }
}
