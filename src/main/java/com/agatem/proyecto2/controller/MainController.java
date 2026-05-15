package com.agatem.proyecto2.controller;

import com.agatem.proyecto2.service.UserService;
import com.agatem.proyecto2.view.MainView;

public class MainController {

    private final MainView mainView;
    private final UserService userService;

    public MainController(MainView mainView, UserService userService) {
        this.mainView = mainView;
        this.userService = userService;
    }

    public void run() throws Exception {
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
        System.out.println("Listing characters...");
        // TODO: Implement character listing logic
    }

    private void showExternalData() {
        System.out.println("Showing external data...");
        // TODO: Implement external data display logic
    }

    private void updateCharacter() {
        System.out.println("Updating character...");
        // TODO: Implement character update logic
    }

    private void synchronizeData() {
        System.out.println("Synchronizing data...");
        // TODO: Implement data synchronization logic
    }
}
