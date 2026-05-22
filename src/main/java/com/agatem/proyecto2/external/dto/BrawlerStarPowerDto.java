package com.agatem.proyecto2.external.dto;

import lombok.Data;

/**
 * Objeto de transferencia de datos para una habilidad estelar de un Brawler.
 */
@Data
public class BrawlerStarPowerDto {

    /** Identificador único de la habilidad estelar. */
    private Long id;

    /** Nombre de la habilidad estelar. */
    private String name;

    /** Descripción de la habilidad estelar. */
    private String description;
}
