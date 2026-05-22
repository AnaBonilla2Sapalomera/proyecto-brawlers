package com.agatem.proyecto2.external.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

/**
 * Objeto de transferencia de datos para un Brawler.
 */
@Data
public class BrawlerDto {

    /** Identificador único del Brawler. */
    private Long id;

    /** Nombre del Brawler. */
    private String name;

    /** Descripción del Brawler. */
    private String description;

    /** Clase a la que pertenece el Brawler. */
    @JsonProperty("class")
    private BrawlerClassDto brawlerClass;

    /** Rareza del Brawler. */
    private BrawlerRarityDto rarity;

    /** Lista de habilidades estelares del Brawler. */
    private List<BrawlerStarPowerDto> starPowers;

    /** Lista de gadgets del Brawler. */
    private List<BrawlerGadgetDto> gadgets;
}
