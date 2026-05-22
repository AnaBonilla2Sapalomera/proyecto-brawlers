package com.agatem.proyecto2.factory;

import java.net.http.HttpClient;
import java.util.Map;

import com.agatem.proyecto2.enums.ExternalSourceType;
import com.agatem.proyecto2.external.provider.ApiBrawlerProvider;
import com.agatem.proyecto2.external.provider.ExternalBrawlerProvider;
import com.agatem.proyecto2.external.provider.JsonBrawlerProvider;

import tools.jackson.databind.ObjectMapper;

/**
 * Fabrica que gestiona la creación y el acceso a los diferentes proveedores de
 * brawlers externos.
 */
public class ExternalBrawlerProviderFactory {

    private final Map<ExternalSourceType, ExternalBrawlerProvider> providers;

    /**
     * Construye la fábrica e inicializa los proveedores disponibles (JSON y API).
     *
     * @param client       El cliente HTTP para el proveedor de API.
     * @param objectMapper El mapeador de objetos Jackson para los proveedores.
     */
    public ExternalBrawlerProviderFactory(HttpClient client, ObjectMapper objectMapper) {
        providers = Map.of(
                ExternalSourceType.JSON, new JsonBrawlerProvider(objectMapper),
                ExternalSourceType.API, new ApiBrawlerProvider(client, objectMapper));
    }

    /**
     * Obtiene el proveedor correspondiente al tipo de fuente externa solicitado.
     *
     * @param type El tipo de fuente externa (JSON o API).
     * @return El objeto {@link ExternalBrawlerProvider} correspondiente.
     */
    public ExternalBrawlerProvider getProvider(ExternalSourceType type) {
        return providers.get(type);
    }
}
