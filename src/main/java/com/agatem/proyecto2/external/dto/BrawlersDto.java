package com.agatem.proyecto2.external.dto;

import java.util.List;

import lombok.Data;

/**
 * Objeto de transferencia de datos que contiene una lista de Brawlers.
 */
@Data
public class BrawlersDto {

    /** Lista de Brawlers. */
    private List<BrawlerDto> list;
}
