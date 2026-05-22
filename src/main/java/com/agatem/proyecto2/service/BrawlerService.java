package com.agatem.proyecto2.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.enums.ExternalSourceType;
import com.agatem.proyecto2.exception.AppException;
import com.agatem.proyecto2.external.dto.BrawlerDto;
import com.agatem.proyecto2.factory.ExternalBrawlerProviderFactory;
import com.agatem.proyecto2.mapper.BrawlerMapper;
import com.agatem.proyecto2.mapper.GadgetMapper;
import com.agatem.proyecto2.mapper.StarPowerMapper;
import com.agatem.proyecto2.persistence.entity.Brawler;
import com.agatem.proyecto2.persistence.entity.BrawlerClass;
import com.agatem.proyecto2.persistence.entity.BrawlerGadget;
import com.agatem.proyecto2.persistence.entity.BrawlerRarity;
import com.agatem.proyecto2.persistence.entity.BrawlerStarPower;
import com.j256.ormlite.dao.Dao;

/**
 * Servicio encargado de la lógica de negocio relacionada con los Brawlers.
 * Gestiona la obtención de datos de fuentes externas y la persistencia en la
 * base de datos local.
 */
public class BrawlerService {

    private final Dao<Brawler, Long> brawlerDao;
    private final Dao<BrawlerClass, Long> classDao;
    private final Dao<BrawlerRarity, Long> rarityDao;
    private final Dao<BrawlerStarPower, Long> starPowerDao;
    private final Dao<BrawlerGadget, Long> gadgetDao;
    private final ExternalBrawlerProviderFactory factory;

    /**
     * Constructor del servicio que inicializa los DAOs y la factoría de
     * proveedores.
     *
     * @param brawlerDao   DAO para la entidad Brawler.
     * @param classDao     DAO para la entidad BrawlerClass.
     * @param rarityDao    DAO para la entidad BrawlerRarity.
     * @param starPowerDao DAO para la entidad BrawlerStarPower.
     * @param gadgetDao    DAO para la entidad BrawlerGadget.
     * @param factory      Factoría para obtener proveedores de datos externos.
     */
    public BrawlerService(
            Dao<Brawler, Long> brawlerDao,
            Dao<BrawlerClass, Long> classDao,
            Dao<BrawlerRarity, Long> rarityDao,
            Dao<BrawlerStarPower, Long> starPowerDao,
            Dao<BrawlerGadget, Long> gadgetDao,
            ExternalBrawlerProviderFactory factory) {
        this.brawlerDao = brawlerDao;
        this.classDao = classDao;
        this.rarityDao = rarityDao;
        this.starPowerDao = starPowerDao;
        this.gadgetDao = gadgetDao;
        this.factory = factory;
    }

    /**
     * Obtiene todos los brawlers disponibles en una fuente externa específica.
     *
     * @param type El tipo de fuente externa (API, JSON, etc.).
     * @return List de BrawlerDto con la información obtenida.
     * @throws AppException Si ocurre un error al consultar la fuente externa.
     */
    public List<BrawlerDto> fetchExternalBrawlers(ExternalSourceType type) throws AppException {
        return factory.getProvider(type).findAll();
    }

    /**
     * Obtiene un brawler específico de una fuente externa por su identificador.
     *
     * @param type El tipo de fuente externa.
     * @param id   El identificador único del brawler.
     * @return Un {@link Optional} con el BrawlerDto si se encuentra, o vacío en
     *         caso contrario.
     * @throws AppException Si ocurre un error al consultar la fuente externa.
     */
    public Optional<BrawlerDto> fetchExternalBrawler(ExternalSourceType type, Long id) throws AppException {
        return factory.getProvider(type).findById(id);
    }

    /**
     * Recupera todos los brawlers almacenados en la base de datos local.
     *
     * @return List de entidades Brawler.
     * @throws SQLException Si ocurre un error al consultar la base de datos.
     */
    public List<Brawler> getAll() throws SQLException {
        return brawlerDao.queryForAll();
    }

    /**
     * Busca un brawler en la base de datos local por su ID.
     *
     * @param id El identificador del brawler.
     * @return Un {@link Optional} con el brawler si existe, o vacío si no.
     * @throws SQLException Si ocurre un error al consultar la base de datos.
     */
    public Optional<Brawler> getById(Long id) throws SQLException {
        return Optional.ofNullable(brawlerDao.queryForId(id));
    }

    /**
     * Crea un brawler en la base de datos local solo si no existe ya con ese ID.
     *
     * @param dto El DTO con la información del brawler.
     * @throws SQLException Si ocurre un error en la persistencia.
     */
    public void createIfNotExists(BrawlerDto dto) throws SQLException {
        if (!brawlerDao.idExists(dto.getId())) {
            createOrUpdate(dto);
        }
    }

    /**
     * Crea o actualiza un brawler en la base de datos local, incluyendo sus
     * entidades relacionadas (clase, rareza, habilidades estelares y gadgets).
     *
     * @param dto El DTO con la información actualizada del brawler.
     * @throws SQLException Si ocurre un error en la persistencia de cualquiera de
     *                      las entidades.
     */
    public void createOrUpdate(BrawlerDto dto) throws SQLException {
        var brawler = BrawlerMapper.INSTANCE.toEntity(dto);

        // Class
        classDao.createOrUpdate(brawler.getBrawlerClass());

        // Rarity
        rarityDao.createOrUpdate(brawler.getRarity());

        // Brawler
        brawlerDao.createOrUpdate(brawler);

        // Star Powers
        for (var spDto : dto.getStarPowers()) {
            var sp = StarPowerMapper.INSTANCE.toEntity(spDto, brawler);
            starPowerDao.createOrUpdate(sp);
        }

        // Gadgets
        for (var gDto : dto.getGadgets()) {
            var g = GadgetMapper.INSTANCE.toEntity(gDto, brawler);
            gadgetDao.createOrUpdate(g);
        }
    }
}
