package com.agatem.proyecto2.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.agatem.proyecto2.external.dto.BrawlerGadgetDto;
import com.agatem.proyecto2.persistence.entity.Brawler;
import com.agatem.proyecto2.persistence.entity.BrawlerGadget;

@Mapper
public interface GadgetMapper {

    GadgetMapper INSTANCE = Mappers.getMapper(GadgetMapper.class);

    @Mapping(target = "brawler", source = "brawler")
    @Mapping(target = "id", source = "dto.id")
    @Mapping(target = "name", source = "dto.name")
    @Mapping(target = "description", source = "dto.description")
    BrawlerGadget toEntity(BrawlerGadgetDto dto, Brawler brawler);
}
