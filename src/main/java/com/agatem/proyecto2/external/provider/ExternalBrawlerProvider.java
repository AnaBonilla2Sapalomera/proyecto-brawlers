package com.agatem.proyecto2.external.provider;

import java.util.List;
import java.util.Optional;

import com.agatem.proyecto2.exception.AppException;
import com.agatem.proyecto2.external.dto.BrawlerDto;

public interface ExternalBrawlerProvider {
    List<BrawlerDto> findAll() throws AppException;

    Optional<BrawlerDto> findById(Long id) throws AppException;
}
