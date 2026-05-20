package com.agatem.proyecto2.mapper;

import com.agatem.proyecto2.external.dto.BrawlerDto;
import com.agatem.proyecto2.persistence.entity.Brawler;

public class BrawlerMapper {

    private BrawlerMapper() {
        /* utility class */
    }

    public static Brawler toEntity(BrawlerDto dto) {
        var entity = new Brawler();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        return entity;
    }
}
