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

/**
 * Proveedor de brawlers que obtiene los datos desde archivos JSON locales.
 */
public class JsonBrawlerProvider implements ExternalBrawlerProvider {

    private final Path BASE_PATH = Path.of("data", "brawlers");

    private final ObjectMapper objectMapper;

    /**
     * Construye un nuevo JsonBrawlerProvider.
     *
     * @param objectMapper El mapeador de objetos Jackson para leer los archivos
     *                     JSON.
     */
    public JsonBrawlerProvider(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * Recupera todos los brawlers leyendo cada archivo JSON en el directorio base.
     *
     * @return Una lista de {@link BrawlerDto}. Si el directorio no existe, devuelve
     *         una lista vacía.
     * @throws AppException Si ocurre un error de E/S al listar o leer los archivos.
     */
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

    /**
     * Busca un brawler por su ID buscando un archivo .json con ese nombre.
     *
     * @param id El identificador único del brawler.
     * @return Un {@link Optional} con el brawler si el archivo existe, o vacío en
     *         caso contrario.
     * @throws AppException Si ocurre un error al leer el archivo JSON.
     */
    @Override
    public Optional<BrawlerDto> findById(Long id) throws AppException {
        Path file = BASE_PATH.resolve(id + ".json");

        if (Files.exists(file)) {
            return Optional.of(readBrawlerSafely(file));
        }

        return Optional.empty();
    }

    /**
     * Lee un archivo JSON y lo convierte en un objeto BrawlerDto de forma segura.
     *
     * @param path La ruta del archivo a leer.
     * @return El objeto {@link BrawlerDto} resultante.
     * @throws AppException Si ocurre un error al leer el archivo al deserializarlo.
     */
    private BrawlerDto readBrawlerSafely(Path path) throws AppException {
        try {
            return objectMapper.readValue(path, BrawlerDto.class);
        } catch (JacksonException e) {
            throw new AppException("Error leyendo " + path, e);
        }
    }

    /**
     * Verifica si una ruta corresponde a un archivo con extensión .json.
     *
     * @param path La ruta a verificar.
     * @return Si es un archivo y termina en .json.
     */
    private boolean isJson(Path path) {
        return !Files.isDirectory(path) && path.getFileName().toString().endsWith(".json");
    }
}
