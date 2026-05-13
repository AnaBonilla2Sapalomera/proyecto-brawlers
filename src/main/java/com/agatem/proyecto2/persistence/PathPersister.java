package com.agatem.proyecto2.persistence;

import java.nio.file.Path;
import java.sql.SQLException;

import com.j256.ormlite.field.FieldType;
import com.j256.ormlite.field.SqlType;
import com.j256.ormlite.field.types.BaseDataType;
import com.j256.ormlite.support.DatabaseResults;

public class PathPersister extends BaseDataType {

    private static final PathPersister singleTon = new PathPersister();

    public PathPersister() {
        super(SqlType.STRING, new Class<?>[] { Path.class });
    }

    public static PathPersister getSingleton() {
        return singleTon;
    }

    @Override
    public Object parseDefaultString(FieldType fieldType, String defaultStr) {
        return Path.of(defaultStr);
    }

    @Override
    public Object javaToSqlArg(FieldType fieldType, Object javaObject) {
        return ((Path) javaObject).toString();
    }

    @Override
    public Object resultToSqlArg(FieldType fieldType, DatabaseResults results, int columnPos)
            throws SQLException {
        return results.getString(columnPos);
    }

    @Override
    public Object sqlArgToJava(FieldType fieldType, Object sqlArg, int columnPos) {
        return Path.of((String) sqlArg);
    }
}
