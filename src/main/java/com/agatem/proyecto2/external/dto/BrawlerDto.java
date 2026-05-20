package com.agatem.proyecto2.external.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class BrawlerDto {

    private Long id;

    private String name;

    private String description;

    @JsonProperty("class")
    private BrawlerClassDto brawlerClass;

    private BrawlerRarityDto rarity;

    private List<BrawlerStarPowerDto> starPowers;

    private List<BrawlerGadgetDto> gadgets;
}
