package com.agatem.proyecto2.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.agatem.proyecto2.external.dto.BrawlerStarPowerDto;
import com.agatem.proyecto2.persistence.entity.Brawler;
import com.agatem.proyecto2.persistence.entity.BrawlerStarPower;

/**
 * Mapper para convertir DTO a entidades de habilidades estelares.
 */
@Mapper
public interface StarPowerMapper {

    /** Instancia única del mapper. */
    StarPowerMapper INSTANCE = Mappers.getMapper(StarPowerMapper.class);

    /**
     * Convierte un {@link BrawlerStarPowerDto} en una entidad
     * {@link BrawlerStarPower}.
     * 
     * @param dto     El DTO de la habilidad estelar.
     * @param brawler El Brawler al que pertenece la habilidad estelar.
     * @return La entidad de la habilidad estelar.
     */
    @Mapping(target = "brawler", source = "brawler")
    @Mapping(target = "id", source = "dto.id")
    @Mapping(target = "name", source = "dto.name")
    @Mapping(target = "description", source = "dto.description")
    BrawlerStarPower toEntity(BrawlerStarPowerDto dto, Brawler brawler);
}
