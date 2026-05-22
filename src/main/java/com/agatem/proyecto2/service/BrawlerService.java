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

public class BrawlerService {

    private final Dao<Brawler, Long> brawlerDao;
    private final Dao<BrawlerClass, Long> classDao;
    private final Dao<BrawlerRarity, Long> rarityDao;
    private final Dao<BrawlerStarPower, Long> starPowerDao;
    private final Dao<BrawlerGadget, Long> gadgetDao;
    private final ExternalBrawlerProviderFactory factory;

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

    // obtener todos de la api
    public List<BrawlerDto> fetchExternalBrawlers(ExternalSourceType type) throws AppException {
        return factory.getProvider(type).findAll();
    }

    // obtener uno de la api
    public Optional<BrawlerDto> fetchExternalBrawler(ExternalSourceType type, Long id) throws AppException {
        return factory.getProvider(type).findById(id);
    }

    // get all db brawlers
    public List<Brawler> getAll() throws SQLException {
        return brawlerDao.queryForAll();
    }

    // get db brawler by id
    public Optional<Brawler> getById(Long id) throws SQLException {
        return Optional.ofNullable(brawlerDao.queryForId(id));
    }

    // crear en la db si no existe
    public void createIfNotExists(BrawlerDto dto) throws SQLException {
        if (!brawlerDao.idExists(dto.getId())) {
            createOrUpdate(dto);
        }
    }

    // actualizar o crear en la db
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
