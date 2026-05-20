package com.agatem.proyecto2.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.AppException;
import com.agatem.proyecto2.external.dto.BrawlerDto;
import com.agatem.proyecto2.factory.ExternalBrawlerProviderFactory;
import com.agatem.proyecto2.mapper.BrawlerMapper;
import com.agatem.proyecto2.persistence.entity.Brawler;
import com.agatem.proyecto2.view.enums.ExternalSourceType;
import com.j256.ormlite.dao.Dao;

public class BrawlerService {

    private final Dao<Brawler, Long> brawlerDao;
    private final ExternalBrawlerProviderFactory factory;

    public BrawlerService(Dao<Brawler, Long> brawlerDao, ExternalBrawlerProviderFactory factory) {
        this.brawlerDao = brawlerDao;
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

    // actualizar o crear en la db
    public void createOrUpdate(BrawlerDto dto) throws SQLException {
        var brawler = BrawlerMapper.INSTANCE.toEntity(dto);
        brawlerDao.createOrUpdate(brawler);
    }

    // crear en la db
    public void createIfNotExists(BrawlerDto dto) throws SQLException {
        var brawler = BrawlerMapper.INSTANCE.toEntity(dto);
        brawlerDao.createIfNotExists(brawler);
    }
}
