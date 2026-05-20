package com.agatem.proyecto2.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.agatem.proyecto2.external.dto.BrawlerDto;
import com.agatem.proyecto2.persistence.entity.Brawler;

@Mapper
public interface BrawlerMapper {

    BrawlerMapper INSTANCE = Mappers.getMapper(BrawlerMapper.class);

    @Mapping(target = "updatedAt", ignore = true)
    Brawler toEntity(BrawlerDto dto);
}
