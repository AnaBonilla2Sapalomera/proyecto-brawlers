package com.agatem.proyecto2;

import java.net.http.HttpClient;

import com.agatem.proyecto2.controller.MainController;
import com.agatem.proyecto2.external.ExternalProvider;
import com.agatem.proyecto2.external.provider.ApiUserProvider;
import com.agatem.proyecto2.external.provider.JsonUserProvider;
import com.agatem.proyecto2.persistence.entity.User;
import com.agatem.proyecto2.service.UserService;
import com.agatem.proyecto2.view.MainView;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.jdbc.JdbcPooledConnectionSource;
import com.j256.ormlite.table.TableUtils;

import tools.jackson.databind.ObjectMapper;

public class Main {

    public static void main(String[] args) throws Exception {
        var connectionSource = new JdbcPooledConnectionSource("jdbc:h2:file:./data/database");

        try (connectionSource) {
            // temporal xd
            var provider = ExternalProvider.API;

            var objectMapper = new ObjectMapper();

            var externalProvider = switch (provider) {
                case ExternalProvider.JSON -> new JsonUserProvider(objectMapper);
                case ExternalProvider.API -> {
                    var httpClient = HttpClient.newHttpClient();
                    yield new ApiUserProvider(httpClient, objectMapper);
                }
            };

            var userMetadataDao = DaoManager.createDao(connectionSource, User.class);
            TableUtils.createTableIfNotExists(connectionSource, User.class);

            var userService = new UserService(externalProvider, userMetadataDao);

            var userController = new MainController(new MainView(), userService);
            userController.run();
        }
    }
}
