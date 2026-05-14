package com.agatem.proyecto2.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileService {
    public void write(Path path, String content) throws IOException {
        Files.createDirectories(path.getParent());
        Files.writeString(path, content);
    }

    public String read(Path path) throws IOException {
        return Files.readString(path);
    }

    public boolean exists(Path path)   {
        return Files.exists(path);
    }
}
