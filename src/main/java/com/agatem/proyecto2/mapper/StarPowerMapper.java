package com.agatem.proyecto2.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.agatem.proyecto2.external.dto.BrawlerStarPowerDto;
import com.agatem.proyecto2.persistence.entity.Brawler;
import com.agatem.proyecto2.persistence.entity.BrawlerStarPower;

@Mapper
public interface StarPowerMapper {

    StarPowerMapper INSTANCE = Mappers.getMapper(StarPowerMapper.class);

    @Mapping(target = "brawler", source = "brawler")
    @Mapping(target = "id", source = "dto.id")
    @Mapping(target = "name", source = "dto.name")
    @Mapping(target = "description", source = "dto.description")
    BrawlerStarPower toEntity(BrawlerStarPowerDto dto, Brawler brawler);
}
