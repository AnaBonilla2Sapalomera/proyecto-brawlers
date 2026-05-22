package com.agatem.proyecto2.persistence.entity;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

import lombok.Data;

/**
 * Entidad que representa un Gadget, una habilidad desbloqueable de un Brawler.
 */
@DatabaseTable(tableName = "brawler_gadgets")
@Data
public class BrawlerGadget {

    @DatabaseField(id = true)
    private Long id;

    @DatabaseField(canBeNull = false)
    private String name;

    @DatabaseField(canBeNull = false, width = 512)
    private String description;

    @DatabaseField(foreign = true, foreignAutoRefresh = true)
    private Brawler brawler;
}
