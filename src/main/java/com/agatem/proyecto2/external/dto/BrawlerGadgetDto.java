package com.agatem.proyecto2.external.dto;

import lombok.Data;

/**
 * Objeto de transferencia de datos para un gadget de un Brawler.
 */
@Data
public class BrawlerGadgetDto {

    /** Identificador único del gadget. */
    private Long id;

    /** Nombre del gadget. */
    private String name;

    /** Descripción del gadget. */
    private String description;
}
