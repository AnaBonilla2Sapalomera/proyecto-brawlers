package com.agatem.proyecto2.service;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;

import com.agatem.proyecto2.dto.ApiUserDTO;
import com.agatem.proyecto2.entity.UserMetadata;
import com.j256.ormlite.dao.Dao;

import tools.jackson.databind.ObjectMapper;

public class UserService {

    private final URI BASE_URL = URI.create("http://127.0.0.1:8000");
    private final Path PASE_PATH = Path.of("data", "users");

    private final ApiService apiService;
    private final FileService fileService;
    private final Dao<UserMetadata, ?> userMetadataDao;
    private final ObjectMapper objectMapper;

    public UserService(
            ApiService apiService,
            FileService fileService,
            Dao<UserMetadata, ?> userMetadataDao,
            ObjectMapper objectMapper) throws IOException {
        this.apiService = apiService;
        this.fileService = fileService;
        this.userMetadataDao = userMetadataDao;
        this.objectMapper = objectMapper;

        Files.createDirectories(PASE_PATH);
    }

    public ApiUserDTO fetchUserFromApi(Long id) throws IOException, InterruptedException {
        var url = BASE_URL.resolve("/api/user/" + id);
        var json = apiService.get(url);
        return objectMapper.readValue(json, ApiUserDTO.class);
    }

    public ApiUserDTO loadUserFromFile(UserMetadata user) throws IOException {
        var json = fileService.read(user.getFilePath());
        return objectMapper.readValue(json, ApiUserDTO.class);
    }

    public void createOrUpdate(ApiUserDTO dto) throws SQLException, IOException {
        var user = buildUserMetadata(dto);

        var json = objectMapper.writeValueAsString(dto);
        fileService.write(user.getFilePath(), json);

        userMetadataDao.createOrUpdate(user);
    }

    public void createIfNotExists(ApiUserDTO dto) throws SQLException, IOException {
        var user = buildUserMetadata(dto);
        if (fileService.exists(user.getFilePath())) {
            return;
        }

        var json = objectMapper.writeValueAsString(dto);
        fileService.write(user.getFilePath(), json);

        userMetadataDao.createIfNotExists(user);
    }

    private UserMetadata buildUserMetadata(ApiUserDTO dto) {
        var user = new UserMetadata();
        var path = PASE_PATH.resolve(dto.getId() + ".json");

        user.setId(dto.getId());
        user.setFilePath(path);

        return user;
    }
}
