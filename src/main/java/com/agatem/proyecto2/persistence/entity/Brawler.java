package com.agatem.proyecto2.persistence.entity;

import java.sql.Timestamp;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

import lombok.Data;

@DatabaseTable(tableName = "brawlers")
@Data
public class Brawler {

    @DatabaseField(id = true)
    private Long id;

    @DatabaseField(canBeNull = false)
    private String name;

    @DatabaseField(canBeNull = false, width = 512)
    private String description;

    @DatabaseField(canBeNull = false)
    private Timestamp updatedAt = new Timestamp(System.currentTimeMillis());
}
