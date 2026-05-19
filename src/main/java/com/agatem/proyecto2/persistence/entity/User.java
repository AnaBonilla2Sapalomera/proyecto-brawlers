package com.agatem.proyecto2.persistence.entity;

import java.sql.Timestamp;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

import lombok.Data;

@DatabaseTable(tableName = "users")
@Data
public class User {

    @DatabaseField(id = true)
    private Long id;

    @DatabaseField(canBeNull = false)
    private String username;

    @DatabaseField(canBeNull = false)
    private String email;

    @DatabaseField(canBeNull = false)
    private Timestamp updatedAt = new Timestamp(System.currentTimeMillis());
}
