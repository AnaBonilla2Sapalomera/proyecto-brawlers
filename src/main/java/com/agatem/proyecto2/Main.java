package com.agatem.proyecto2;

import java.net.http.HttpClient;

import com.agatem.proyecto2.controller.MainController;
import com.agatem.proyecto2.factory.ExternalBrawlerProviderFactory;
import com.agatem.proyecto2.persistence.entity.Brawler;
import com.agatem.proyecto2.persistence.entity.BrawlerClass;
import com.agatem.proyecto2.persistence.entity.BrawlerGadget;
import com.agatem.proyecto2.persistence.entity.BrawlerRarity;
import com.agatem.proyecto2.persistence.entity.BrawlerStarPower;
import com.agatem.proyecto2.service.BrawlerService;
import com.agatem.proyecto2.view.MainView;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.jdbc.JdbcPooledConnectionSource;
import com.j256.ormlite.table.TableUtils;

import tools.jackson.databind.ObjectMapper;

public class Main {

    public static void main(String[] args) throws Exception {
        var connectionSource = new JdbcPooledConnectionSource("jdbc:h2:file:./data/database");

        try (connectionSource) {
            // database
            TableUtils.createTableIfNotExists(connectionSource, BrawlerClass.class);
            TableUtils.createTableIfNotExists(connectionSource, BrawlerRarity.class);
            TableUtils.createTableIfNotExists(connectionSource, Brawler.class);
            TableUtils.createTableIfNotExists(connectionSource, BrawlerStarPower.class);
            TableUtils.createTableIfNotExists(connectionSource, BrawlerGadget.class);

            Dao<Brawler, Long> brawlerDao = DaoManager.createDao(connectionSource, Brawler.class);
            Dao<BrawlerClass, Long> classDao = DaoManager.createDao(connectionSource, BrawlerClass.class);
            Dao<BrawlerRarity, Long> rarityDao = DaoManager.createDao(connectionSource, BrawlerRarity.class);
            Dao<BrawlerStarPower, Long> starPowerDao = DaoManager.createDao(connectionSource, BrawlerStarPower.class);
            Dao<BrawlerGadget, Long> gadgetDao = DaoManager.createDao(connectionSource, BrawlerGadget.class);

            // external api
            var httpClient = HttpClient.newHttpClient();
            var objectMapper = new ObjectMapper();

            var factory = new ExternalBrawlerProviderFactory(httpClient, objectMapper);

            var brawlerService = new BrawlerService(
                    brawlerDao,
                    classDao,
                    rarityDao,
                    starPowerDao,
                    gadgetDao,
                    factory);

            // controller
            var brawlerController = new MainController(new MainView(), brawlerService);
            brawlerController.run();
        }
    }
}
