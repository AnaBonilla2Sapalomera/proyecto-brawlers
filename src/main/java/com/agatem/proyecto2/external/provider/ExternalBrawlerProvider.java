package com.agatem.proyecto2.external.provider;

import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.exception.AppException;
import com.agatem.proyecto2.external.dto.BrawlerDto;

/**
 * Interfaz que define las operaciones para obtener información de Brawlers
 * desde una fuente externa.
 */
public interface ExternalBrawlerProvider {
    /**
     * Recupera todos los brawlers disponibles en la fuente externa.
     *
     * @return Una lista de objetos {@link BrawlerDto}.
     * @throws AppException Si ocurre un error durante la recuperación de los datos.
     */
    List<BrawlerDto> findAll() throws AppException;

    /**
     * Busca un brawler específico por su identificador único en la fuente externa.
     *
     * @param id El identificador único del brawler.
     * @return Un {@link Optional} que contiene el {@link BrawlerDto} si se
     *         encuentra, o vacío en caso contrario.
     * @throws AppException Si ocurre un error durante la recuperación de los datos.
     */
    Optional<BrawlerDto> findById(Long id) throws AppException;
}
