package com.agatem.proyecto2.external.dto;

import lombok.Data;

/**
 * Objeto de transferencia de datos para la rareza de un Brawler.
 */
@Data
public class BrawlerRarityDto {

    /** Identificador único de la rareza. */
    private Long id;

    /** Nombre de la rareza. */
    private String name;

    /** Color asociado a la rareza. */
    private String color;
}
