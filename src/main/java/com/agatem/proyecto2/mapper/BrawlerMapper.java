package com.agatem.proyecto2.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.agatem.proyecto2.external.dto.BrawlerDto;
import com.agatem.proyecto2.persistence.entity.Brawler;

@Mapper
public interface BrawlerMapper {

    BrawlerMapper INSTANCE = Mappers.getMapper(BrawlerMapper.class);

    @Mapping(target = "starPowers", ignore = true) // no es lista regular
    @Mapping(target = "gadgets", ignore = true) // no es lista regular
    @Mapping(target = "updatedAt", ignore = true) // autogenerado
    Brawler toEntity(BrawlerDto dto);
}
