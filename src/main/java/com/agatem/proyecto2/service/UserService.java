package com.agatem.proyecto2.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.AppException;
import com.agatem.proyecto2.external.dto.UserDto;
import com.agatem.proyecto2.factory.ExternalUserProviderFactory;
import com.agatem.proyecto2.mapper.UserMapper;
import com.agatem.proyecto2.persistence.entity.User;
import com.agatem.proyecto2.view.enums.ExternalSourceType;
import com.j256.ormlite.dao.Dao;

public class UserService {

    private final Dao<User, Long> userDao;
    private final ExternalUserProviderFactory factory;

    public UserService(Dao<User, Long> userDao, ExternalUserProviderFactory factory) {
        this.userDao = userDao;
        this.factory = factory;
    }

    // obtener todos de la api
    public List<UserDto> fetchExternalUsers(ExternalSourceType type) throws AppException {
        return factory.getProvider(type).findAll();
    }

    // obtener uno de la api
    public Optional<UserDto> fetchExternalUser(ExternalSourceType type, Long id) throws AppException {
        return factory.getProvider(type).findById(id);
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
