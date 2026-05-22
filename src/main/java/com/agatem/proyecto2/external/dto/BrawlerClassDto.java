package com.agatem.proyecto2.external.dto;

import lombok.Data;

/**
 * Objeto de transferencia de datos para la clase de un Brawler.
 */
@Data
public class BrawlerClassDto {

    /** Identificador único de la clase. */
    private Long id;

    /** Nombre de la clase. */
    private String name;
}
