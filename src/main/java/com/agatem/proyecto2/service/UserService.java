package com.agatem.proyecto2.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.external.dto.UserDto;
import com.agatem.proyecto2.external.provider.ExternalUserProvider;
import com.agatem.proyecto2.mapper.UserMapper;
import com.agatem.proyecto2.persistence.entity.User;
import com.j256.ormlite.dao.Dao;

public class UserService {

    private final ExternalUserProvider externalUserProvider;
    private final Dao<User, ?> userDao;

    public UserService(
            ExternalUserProvider externalUserProvider,
            Dao<User, ?> userDao) {
        this.externalUserProvider = externalUserProvider;
        this.userDao = userDao;
    }

    // obtener todos de la api
    public List<UserDto> fetchExternalUsers() {
        return externalUserProvider.findAll();
    }

    // obtener uno de la api
    public Optional<UserDto> fetchExternalUser(Long id) {
        return externalUserProvider.findById(id);
    }

    // get all db users
    public List<User> getAll() throws SQLException {
        return userDao.queryForAll();
    }

    // actualizar o crear en la db
    public void createOrUpdate(UserDto dto) throws SQLException {
        var user = UserMapper.toEntity(dto);
        userDao.createOrUpdate(user);
    }

    // crear en la db
    public void createIfNotExists(UserDto dto) throws SQLException {
        var user = UserMapper.toEntity(dto);
        userDao.createIfNotExists(user);
    }
}
