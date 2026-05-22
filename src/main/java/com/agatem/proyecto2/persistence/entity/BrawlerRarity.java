package com.agatem.proyecto2.persistence.entity;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

import lombok.Data;

/**
 * Entidad que representa la rareza de un Brawler (ej. Especial, Legendario).
 * Incluye un color representativo en formato hexadecimal.
 */
@DatabaseTable(tableName = "brawler_rarities")
@Data
public class BrawlerRarity {

    @DatabaseField(id = true)
    private Long id;

    @DatabaseField(canBeNull = false)
    private String name;

    @DatabaseField(canBeNull = false)
    private String color;
}
