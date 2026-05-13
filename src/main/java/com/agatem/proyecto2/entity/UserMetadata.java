package com.agatem.proyecto2.entity;

import java.nio.file.Path;

import com.agatem.proyecto2.persistence.PathPersister;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

import lombok.Data;

@DatabaseTable
@Data
public class UserMetadata {
    @DatabaseField(generatedId = true)
    private Long id;

    @DatabaseField(canBeNull = false, persisterClass = PathPersister.class, width = 255)
    private Path filePath;
}
