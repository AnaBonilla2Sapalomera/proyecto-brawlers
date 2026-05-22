package com.agatem.proyecto2.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.agatem.proyecto2.external.dto.BrawlerGadgetDto;
import com.agatem.proyecto2.persistence.entity.Brawler;
import com.agatem.proyecto2.persistence.entity.BrawlerGadget;

/**
 * Mapper para convertir DTO a entidades de gadgets.
 */
@Mapper
public interface GadgetMapper {

    /** Instancia única del mapper. */
    GadgetMapper INSTANCE = Mappers.getMapper(GadgetMapper.class);

    /**
     * Convierte un {@link BrawlerGadgetDto} en una entidad {@link BrawlerGadget}.
     * 
     * @param dto     El DTO del gadget.
     * @param brawler El Brawler al que pertenece el gadget.
     * @return La entidad del gadget.
     */
    @Mapping(target = "brawler", source = "brawler")
    @Mapping(target = "id", source = "dto.id")
    @Mapping(target = "name", source = "dto.name")
    @Mapping(target = "description", source = "dto.description")
    BrawlerGadget toEntity(BrawlerGadgetDto dto, Brawler brawler);
}
