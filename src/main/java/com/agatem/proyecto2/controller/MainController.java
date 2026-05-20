package com.agatem.proyecto2.controller;

import java.sql.SQLException;

import com.agatem.proyecto2.AppException;
import com.agatem.proyecto2.service.BrawlerService;
import com.agatem.proyecto2.view.MainView;

public class MainController {

    private final MainView mainView;
    private final BrawlerService brawlerService;

    public MainController(MainView mainView, BrawlerService brawlerService) {
        this.mainView = mainView;
        this.brawlerService = brawlerService;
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
            var brawlers = brawlerService.getAll();

            // TODO: Move to a view class
            for (var brawler : brawlers) {
                System.out.println(brawler);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showExternalData() {
        var sourceType = mainView.readExternalSourceType();
        try {
            var brawlers = brawlerService.fetchExternalBrawlers(sourceType);
            // TODO: Move to a view class
            for (var brawler : brawlers) {
                System.out.println(brawler);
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
            var brawlers = brawlerService.fetchExternalBrawlers(sourceType);
            var syncType = mainView.readSynchronizationType();

            switch (syncType) {
                case PARTIAL_COPY -> {
                    for (var brawler : brawlers) {
                        brawlerService.createIfNotExists(brawler);
                    }
                }
                case FULL_COPY -> {
                    for (var brawler : brawlers) {
                        brawlerService.createOrUpdate(brawler);
                    }
                }
            }

            System.out.println("Data synchronization completed.");
        } catch (SQLException | AppException e) {
            System.out.println(e.getMessage());
        }
    }
}
