package com.agatem.proyecto2;

import java.net.http.HttpClient;
import java.sql.SQLException;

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
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;

import tools.jackson.databind.ObjectMapper;

public class Main {

    public static void main(String[] args) throws Exception {
        try (var connectionSource = createConnection()) {
            initDatabase(connectionSource);
            buildController(connectionSource).run();
        }
    }

    private static ConnectionSource createConnection() throws SQLException {
        return new JdbcPooledConnectionSource("jdbc:h2:file:./data/database");
    }

    private static void initDatabase(ConnectionSource cs) throws SQLException {
        TableUtils.createTableIfNotExists(cs, BrawlerClass.class);
        TableUtils.createTableIfNotExists(cs, BrawlerRarity.class);
        TableUtils.createTableIfNotExists(cs, Brawler.class);
        TableUtils.createTableIfNotExists(cs, BrawlerStarPower.class);
        TableUtils.createTableIfNotExists(cs, BrawlerGadget.class);
    }

    private static MainController buildController(ConnectionSource cs) throws SQLException {
        var service = buildService(cs);
        return new MainController(new MainView(), service);
    }

    private static BrawlerService buildService(ConnectionSource cs) throws SQLException {
        Dao<Brawler, Long> brawlerDao = DaoManager.createDao(cs, Brawler.class);
        Dao<BrawlerClass, Long> classDao = DaoManager.createDao(cs, BrawlerClass.class);
        Dao<BrawlerRarity, Long> rarityDao = DaoManager.createDao(cs, BrawlerRarity.class);
        Dao<BrawlerStarPower, Long> starPowerDao = DaoManager.createDao(cs, BrawlerStarPower.class);
        Dao<BrawlerGadget, Long> gadgetDao = DaoManager.createDao(cs, BrawlerGadget.class);

        var httpClient = HttpClient.newHttpClient();
        var objectMapper = new ObjectMapper();
        var factory = new ExternalBrawlerProviderFactory(httpClient, objectMapper);

        return new BrawlerService(
                brawlerDao,
                classDao,
                rarityDao,
                starPowerDao,
                gadgetDao,
                factory);
    }
}
