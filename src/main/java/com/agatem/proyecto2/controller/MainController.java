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
        try {
            var id = mainView.readBrawlerId();
            var brawlerOpt = brawlerService.getById(id);

            if (brawlerOpt.isEmpty()) {
                mainView.displayError("No existe ningún brawler con ID " + id + " en la base de datos.");
                return;
            }

            mainView.displayBrawler(brawlerOpt.orElseThrow());

            var sourceType = mainView.readExternalSourceType();
            var externalBrawlerOpt = brawlerService.fetchExternalBrawler(sourceType, id);

            if (externalBrawlerOpt.isEmpty()) {
                mainView.displayError("No se ha encontrado el brawler con ID " + id + " en la fuente externa.");
                return;
            }

            var externalBrawler = externalBrawlerOpt.orElseThrow();
            mainView.displayExternalBrawler(externalBrawler);

            if (mainView.confirmAction("Actualizar el brawler en la base de datos?")) {
                brawlerService.createOrUpdate(externalBrawler);
                mainView.displayMessage("Brawler actualizado correctamente.");
            } else {
                mainView.displayMessage("Actualización cancelada.");
            }

        } catch (SQLException | AppException e) {
            mainView.displayError(e.getMessage());
        }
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
