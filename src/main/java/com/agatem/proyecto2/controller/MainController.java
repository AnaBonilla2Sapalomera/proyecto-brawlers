package com.agatem.proyecto2.controller;

import java.sql.SQLException;

import com.agatem.proyecto2.exception.AppException;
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
            mainView.displayBrawlers(brawlers);
        } catch (SQLException e) {
            mainView.displayError(e.getMessage());
        }
    }

    private void showExternalData() {
        var sourceType = mainView.readExternalSourceType();
        try {
            var brawlers = brawlerService.fetchExternalBrawlers(sourceType);
            mainView.displayExternalBrawlers(brawlers);
        } catch (AppException e) {
            mainView.displayError(e.getMessage());
        }
    }

    private void updateCharacter() {
        mainView.displayMessage("Actualizando personaje...");
        // TODO: Implement character update logic
    }

    private void synchronizeData() {
        try {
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

            mainView.displayMessage("Sincronización completa.");
        } catch (SQLException | AppException e) {
            mainView.displayError(e.getMessage());
        }
    }
}
