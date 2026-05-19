package com.agatem.proyecto2.controller;

import java.sql.SQLException;

import com.agatem.proyecto2.AppException;
import com.agatem.proyecto2.service.UserService;
import com.agatem.proyecto2.view.MainView;

public class MainController {

    private final MainView mainView;
    private final UserService userService;

    public MainController(MainView mainView, UserService userService) {
        this.mainView = mainView;
        this.userService = userService;
    }

    public void run() {
        while (true) {
            var option = mainView.readMainMenuOption();
            switch (option) {
                case LIST_CHARACTERS -> listCharacters();
                case SHOW_EXTERNAL_DATA -> showExternalData();
                case UPDATE_CHARACTER -> updateCharacter();
                case SYNCHRONIZE_DATA -> synchronizeData();
                case EXIT -> {
                    return;
                }
            }
        }
    }

    private void listCharacters() {
        try {
            var users = userService.getAll();

            // TODO: Move to a view class
            for (var user : users) {
                System.out.println(user);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showExternalData() {
        var sourceType = mainView.readExternalSourceType();
        try {
            var users = userService.fetchExternalUsers(sourceType);
            // TODO: Move to a view class
            for (var user : users) {
                System.out.println(user);
            }
        } catch (AppException e) {
            System.out.println(e.getMessage());
        }
    }

    private void updateCharacter() {
        System.out.println("Updating character...");
        // TODO: Implement character update logic
    }

    private void synchronizeData() {
        try {
            // TODO: Move the things to its classes

            var sourceType = mainView.readExternalSourceType();
            var users = userService.fetchExternalUsers(sourceType);
            var syncType = mainView.readSynchronizationType();

            switch (syncType) {
                case PARTIAL_COPY -> {
                    for (var user : users) {
                        userService.createIfNotExists(user);
                    }
                }
                case FULL_COPY -> {
                    for (var user : users) {
                        userService.createOrUpdate(user);
                    }
                }
            }

            System.out.println("Data synchronization completed.");
        } catch (SQLException | AppException e) {
            System.out.println(e.getMessage());
        }
    }
}
