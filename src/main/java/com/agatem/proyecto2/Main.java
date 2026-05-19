package com.agatem.proyecto2;

import java.net.http.HttpClient;

import com.agatem.proyecto2.controller.MainController;
import com.agatem.proyecto2.factory.ExternalUserProviderFactory;
import com.agatem.proyecto2.persistence.entity.User;
import com.agatem.proyecto2.service.UserService;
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
            Dao<User, Long> userMetadataDao = DaoManager.createDao(connectionSource, User.class);
            TableUtils.createTableIfNotExists(connectionSource, User.class);

            // external api
            var httpClient = HttpClient.newHttpClient();
            var objectMapper = new ObjectMapper();

            var factory = new ExternalUserProviderFactory(httpClient, objectMapper);

            var userService = new UserService(userMetadataDao, factory);

            // controller
            var userController = new MainController(new MainView(), userService);
            userController.run();
        }
    }
}
