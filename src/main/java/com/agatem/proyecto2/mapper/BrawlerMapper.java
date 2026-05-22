package com.agatem.proyecto2.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.agatem.proyecto2.external.dto.BrawlerDto;
import com.agatem.proyecto2.persistence.entity.Brawler;

/**
 * Mapper para convertir DTO a entidades de brawlers.
 */
@Mapper
public interface BrawlerMapper {

    /** Instancia única del mapper. */
    BrawlerMapper INSTANCE = Mappers.getMapper(BrawlerMapper.class);

    /**
     * Convierte un {@link BrawlerDto} en una entidad {@link Brawler}.
     * Ciertos campos como starPowers, gadgets y updatedAt son ignorados.
     *
     * @param dto El objeto de transferencia de datos.
     * @return La entidad del brawler.
     */
    @Mapping(target = "starPowers", ignore = true) // no es lista regular
    @Mapping(target = "gadgets", ignore = true) // no es lista regular
    @Mapping(target = "updatedAt", ignore = true) // autogenerado
    Brawler toEntity(BrawlerDto dto);
}
