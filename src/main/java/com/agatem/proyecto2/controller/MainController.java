package com.agatem.proyecto2.controller;

import java.sql.SQLException;

import com.agatem.proyecto2.exception.AppException;
import com.agatem.proyecto2.service.BrawlerService;
import com.agatem.proyecto2.view.MainView;

/**
 * Controlador principal de la aplicación.
 */
public class MainController {

    private final MainView mainView;
    private final BrawlerService brawlerService;

    /**
     * Constructor del controlador principal.
     *
     * @param mainView       La vista principal para la interacción con el usuario.
     * @param brawlerService El servicio que gestiona la lógica de los brawlers.
     */
    public MainController(MainView mainView, BrawlerService brawlerService) {
        this.mainView = mainView;
        this.brawlerService = brawlerService;
    }

    /**
     * Inicia el bucle principal de la aplicación.
     * Muestra el menú y ejecuta las acciones correspondientes a la opción
     * seleccionada.
     */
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

    /**
     * Obtiene y muestra la lista de todos los brawlers almacenados localmente.
     */
    private void listCharacters() {
        try {
            var brawlers = brawlerService.getAll();
            mainView.displayBrawlers(brawlers);
        } catch (SQLException e) {
            mainView.displayError(e.getMessage());
        }
    }

    /**
     * Solicita una fuente externa y muestra los brawlers obtenidos de dicha fuente.
     */
    private void showExternalData() {
        var sourceType = mainView.readExternalSourceType();
        try {
            var brawlers = brawlerService.fetchExternalBrawlers(sourceType);
            mainView.displayExternalBrawlers(brawlers);
        } catch (AppException e) {
            mainView.displayError(e.getMessage());
        }
    }

    /**
     * Gestiona el proceso de actualización de un brawler específico.
     * Permite buscar un brawler por ID, mostrar sus datos locales y externos,
     * y confirmar la actualización en la base de datos.
     */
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

    /**
     * Sincroniza masivamente los datos desde una fuente externa hacia la base de
     * datos local.
     * Soporta sincronización parcial (solo nuevos) o completa (actualiza
     * existentes).
     */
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
