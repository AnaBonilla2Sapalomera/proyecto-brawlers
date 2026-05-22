package com.agatem.proyecto2.persistence.entity;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

import lombok.Data;

/**
 * Entidad que representa la clase de un Brawler (ej. Destructor, Tanque).
 */
@DatabaseTable(tableName = "brawler_classes")
@Data
public class BrawlerClass {

    @DatabaseField(id = true)
    private Long id;

    @DatabaseField(canBeNull = false)
    private String name;
}
