package com.agatem.proyecto2;

import java.net.http.HttpClient;

import com.agatem.proyecto2.entity.UserMetadata;
import com.agatem.proyecto2.service.ApiService;
import com.agatem.proyecto2.service.FileService;
import com.agatem.proyecto2.service.UserService;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.jdbc.JdbcPooledConnectionSource;
import com.j256.ormlite.table.TableUtils;

import tools.jackson.databind.ObjectMapper;

public class Main {
    public static void main(String[] args) throws Exception {
        var connectionSource = new JdbcPooledConnectionSource("jdbc:h2:file:./data/database");

        try (connectionSource) {
            // http
            var httpClient = HttpClient.newHttpClient();
            var apiService = new ApiService(httpClient);

            // file
            var fileService = new FileService();

            // db
            var userMetadataDao = DaoManager.createDao(connectionSource, UserMetadata.class);
            TableUtils.createTableIfNotExists(connectionSource, UserMetadata.class);

            // json
            var objectMapper = new ObjectMapper();

            // service
            var userService = new UserService(apiService, fileService, userMetadataDao, objectMapper);

            System.out.println("======== Copia parcial ========");
            for (long i = 1; i <= 5; i++) {
                var apiUser = userService.fetchUserFromApi(i);
                userService.createIfNotExists(apiUser);
            }

            for (var u : userMetadataDao) {
                var user = userService.loadUserFromFile(u);
                System.out.println(user);
            }

            System.out.println("======== Copia completa ========");
            for (long i = 1; i <= 5; i++) {
                var apiUser = userService.fetchUserFromApi(i);
                userService.createOrUpdate(apiUser);
            }

            for (var u : userMetadataDao) {
                var user = userService.loadUserFromFile(u);
                System.out.println(user);
            }
        }
    }
}
