package com.agatem.proyecto2.persistence.entity;

import java.sql.Timestamp;

import com.j256.ormlite.dao.ForeignCollection;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.field.ForeignCollectionField;
import com.j256.ormlite.table.DatabaseTable;

import lombok.Data;

/**
 * Entidad que representa a un Brawler en la base de datos.
 * Contiene información básica, su clase, rareza y colecciones de habilidades.
 */
@DatabaseTable(tableName = "brawlers")
@Data
public class Brawler {

    @DatabaseField(id = true)
    private Long id;

    @DatabaseField(canBeNull = false)
    private String name;

    @DatabaseField(canBeNull = false, width = 512)
    private String description;

    @DatabaseField(foreign = true, foreignAutoRefresh = true, columnName = "class_id")
    private BrawlerClass brawlerClass;

    @DatabaseField(foreign = true, foreignAutoRefresh = true)
    private BrawlerRarity rarity;

    @ForeignCollectionField()
    private ForeignCollection<BrawlerStarPower> starPowers;

    @ForeignCollectionField()
    private ForeignCollection<BrawlerGadget> gadgets;

    @DatabaseField(canBeNull = false)
    private Timestamp updatedAt = new Timestamp(System.currentTimeMillis());
}
