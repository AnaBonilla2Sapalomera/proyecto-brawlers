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

/**
 * Clase principal de la aplicación que se encarga de iniciar el sistema,
 * configurar la conexión a la base de datos y arrancar el controlador
 * principal.
 */
public class Main {

    /**
     * Punto de entrada de la aplicación.
     *
     * @param args Argumentos de la línea de comandos.
     * @throws Exception Si ocurre algún error durante la inicialización o
     *                   ejecución.
     */
    public static void main(String[] args) throws Exception {
        try (var connectionSource = createConnection()) {
            initDatabase(connectionSource);
            buildController(connectionSource).run();
        }
    }

    /**
     * Crea una fuente de conexión a la base de datos local H2.
     *
     * @return ConnectionSource Configurada para la base de datos H2.
     * @throws SQLException Si hay un error al establecer la conexión.
     */
    private static ConnectionSource createConnection() throws SQLException {
        return new JdbcPooledConnectionSource("jdbc:h2:file:./data/database");
    }

    /**
     * Inicializa las tablas necesarias en la base de datos si no existen
     * previamente.
     *
     * @param cs La fuente de conexión a la base de datos.
     * @throws SQLException Si ocurre un error al crear las tablas.
     */
    private static void initDatabase(ConnectionSource cs) throws SQLException {
        TableUtils.createTableIfNotExists(cs, BrawlerClass.class);
        TableUtils.createTableIfNotExists(cs, BrawlerRarity.class);
        TableUtils.createTableIfNotExists(cs, Brawler.class);
        TableUtils.createTableIfNotExists(cs, BrawlerStarPower.class);
        TableUtils.createTableIfNotExists(cs, BrawlerGadget.class);
    }

    /**
     * Construye e instancia el controlador principal de la aplicación.
     *
     * @param cs La fuente de conexión a la base de datos.
     * @return MainController Instancia del controlador principal.
     * @throws SQLException Si ocurre un error al crear los DAO necesarios.
     */
    private static MainController buildController(ConnectionSource cs) throws SQLException {
        var service = buildService(cs);
        return new MainController(new MainView(), service);
    }

    /**
     * Configura y construye el servicio de Brawlers con sus dependencias.
     *
     * @param cs La fuente de conexión a la base de datos.
     * @return BrawlerService Instancia del servicio configurada.
     * @throws SQLException Si ocurre un error al inicializar los DAO.
     */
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
