package com.agatem.proyecto2.view;

import java.util.Collection;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import org.jline.jansi.Ansi;

import com.agatem.proyecto2.enums.ExternalSourceType;
import com.agatem.proyecto2.enums.MainMenu;
import com.agatem.proyecto2.enums.SyncType;
import com.agatem.proyecto2.external.dto.BrawlerDto;
import com.agatem.proyecto2.external.dto.BrawlerGadgetDto;
import com.agatem.proyecto2.external.dto.BrawlerRarityDto;
import com.agatem.proyecto2.external.dto.BrawlerStarPowerDto;
import com.agatem.proyecto2.persistence.entity.Brawler;
import com.agatem.proyecto2.persistence.entity.BrawlerGadget;
import com.agatem.proyecto2.persistence.entity.BrawlerRarity;
import com.agatem.proyecto2.persistence.entity.BrawlerStarPower;

/**
 * Vista principal de la aplicación que gestiona la interacción con el usuario a
 * través de la consola.
 */
public class MainView {

    private final Scanner scanner;

    /**
     * Inicializa la vista obteniendo la instancia de la consola del sistema.
     */
    public MainView() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Muestra el menú principal y lee la opción seleccionada por el usuario.
     *
     * @return El tipo de menú {@link MainMenu} seleccionado.
     */
    public MainMenu readMainMenuOption() {
        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Listar brawlers");
            System.out.println("2. Mostrar datos externos");
            System.out.println("3. Actualizar brawler");
            System.out.println("4. Sincronizar datos");
            System.out.println("5. Salir");

            var input = readLine("Elige una opción: ");

            switch (input) {
                case "1":
                    return MainMenu.LIST_CHARACTERS;
                case "2":
                    return MainMenu.SHOW_EXTERNAL_DATA;
                case "3":
                    return MainMenu.UPDATE_CHARACTER;
                case "4":
                    return MainMenu.SYNCHRONIZE_DATA;
                case "5":
                    return MainMenu.EXIT;
                default:
                    System.out.println("Opción inválida. Prueba de nuevo.");
            }
        }
    }

    /**
     * Solicita al usuario que elija una fuente de datos externa.
     *
     * @return El tipo de fuente externa {@link ExternalSourceType}.
     */
    public ExternalSourceType readExternalSourceType() {
        while (true) {
            System.out.println("\n=== FUENTE EXTERNA ===");
            System.out.println("1. JSON (Local)");
            System.out.println("2. API (Remoto)");

            var input = readLine("Elige una fuente: ");

            switch (input) {
                case "1":
                    return ExternalSourceType.JSON;
                case "2":
                    return ExternalSourceType.API;
                default:
                    System.out.println("Opción inválida. Prueba de nuevo.");
            }
        }
    }

    /**
     * Solicita al usuario que elija el tipo de sincronización de datos.
     *
     * @return El tipo de sincronización {@link SyncType}.
     */
    public SyncType readSynchronizationType() {
        while (true) {
            System.out.println("\n=== TIPO DE SINCRONIZACIÓN ===");
            System.out.println("1. Parcial");
            System.out.println("2. Completa");

            var input = readLine("Elige un tipo: ");

            switch (input) {
                case "1":
                    return SyncType.PARTIAL_COPY;
                case "2":
                    return SyncType.FULL_COPY;
                default:
                    System.out.println("Opción inválida. Prueba de nuevo.");
            }
        }
    }

    /**
     * Lee un identificador de brawler desde la consola.
     *
     * @return El ID del brawler introducido.
     */
    public Long readBrawlerId() {
        while (true) {
            var input = readLine("Introduce el ID del brawler: ");
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("ID inválido. Debe ser un número.");
            }
        }
    }

    /**
     * Solicita una confirmación de tipo sí/no al usuario.
     *
     * @param message El mensaje de confirmación a mostrar.
     * @return true si el usuario responde 's', false si responde 'n'.
     */
    public boolean confirmAction(String message) {
        while (true) {
            var input = readLine(message + " (s/n): ");
            if (input.equalsIgnoreCase("s")) {
                return true;
            }
            if (input.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Opción inválida. Prueba de nuevo.");
        }
    }

    /**
     * Muestra en formato tabla la lista de brawlers persistidos.
     *
     * @param brawlers Lista de brawlers a mostrar.
     */
    public void displayBrawlers(List<Brawler> brawlers) {
        System.out.println("\n=== LISTA DE BRAWLERS ===");
        if (brawlers.isEmpty()) {
            System.out.println("No hay brawlers disponibles.");
            return;
        }
        printBrawlerHeader();
        for (var brawler : brawlers) {
            printBrawlerLine(
                    brawler.getId(),
                    brawler.getName(),
                    brawler.getBrawlerClass().getName(),
                    withForeground(brawler.getRarity().getColor(), brawler.getRarity().getName()));
        }
    }

    /**
     * Muestra en formato tabla la lista de brawlers obtenidos de una fuente
     * externa.
     *
     * @param brawlers Lista de brawlers externos a mostrar.
     */
    public void displayExternalBrawlers(List<BrawlerDto> brawlers) {
        System.out.println("\n=== LISTA DE BRAWLERS EXTERNOS ===");
        if (brawlers.isEmpty()) {
            System.out.println("No hay brawlers disponibles.");
            return;
        }
        printBrawlerHeader();
        for (var brawler : brawlers) {
            printBrawlerLine(brawler.getId(),
                    brawler.getName(),
                    brawler.getBrawlerClass().getName(),
                    withForeground(brawler.getRarity().getColor(), brawler.getRarity().getName()));
        }
    }

    private void printBrawlerHeader() {
        System.out.format("%-8s | %-15s | %-15s | %s%n",
                "ID", "Nombre", "Clase", "Rareza");
    }

    private void printBrawlerLine(Long id, String name, String brawlerClass, Ansi rarity) {
        System.out.format("%-8d | %-15s | %-15s | %s%n",
                id, name, brawlerClass, rarity);
    }

    /**
     * Muestra los detalles completos de un brawler persistido.
     *
     * @param brawler El brawler a mostrar.
     */
    public void displayBrawler(Brawler brawler) {
        System.out.println("\n=== DETALLES DEL BRAWLER ===");
        printBrawlerDetails(
                brawler.getId(),
                brawler.getName(),
                brawler.getDescription(),
                brawler.getBrawlerClass().getName(),
                brawler.getRarity(),
                brawler.getStarPowers(),
                brawler.getGadgets());
    }

    /**
     * Muestra los detalles completos de un brawler externo.
     *
     * @param brawler El DTO del brawler externo a mostrar.
     */
    public void displayExternalBrawler(BrawlerDto brawler) {
        System.out.println("\n=== DETALLES DEL BRAWLER EXTERNO ===");
        printBrawlerDetails(
                brawler.getId(),
                brawler.getName(),
                brawler.getDescription(),
                brawler.getBrawlerClass().getName(),
                brawler.getRarity(),
                brawler.getStarPowers(),
                brawler.getGadgets());
    }

    private void printBrawlerDetails(
            Long id,
            String name,
            String description,
            String brawlerClass,
            BrawlerRarity rarity,
            Collection<BrawlerStarPower> starPowers,
            Collection<BrawlerGadget> gadgets) {
        System.out.format("ID: %d%n", id);
        System.out.format("Nombre: %s%n", name);
        System.out.format("Clase: %s%n", brawlerClass);
        System.out.format("Rareza: %s%n", withForeground(rarity.getColor(), rarity.getName()));
        System.out.format("Descripción: %s%n", description);
        System.out.format("Poderes estelares: %s%n",
                starPowers.stream().map(BrawlerStarPower::getName).collect(Collectors.joining((", "))));
        System.out.format("Gadgets: %s%n",
                gadgets.stream().map(BrawlerGadget::getName).collect(Collectors.joining((", "))));
    }

    private void printBrawlerDetails(
            Long id,
            String name,
            String description,
            String brawlerClass,
            BrawlerRarityDto rarity,
            List<BrawlerStarPowerDto> starPowers,
            List<BrawlerGadgetDto> gadgets) {
        System.out.format("ID: %d%n", id);
        System.out.format("Nombre: %s%n", name);
        System.out.format("Clase: %s%n", brawlerClass);
        System.out.format("Rareza: %s%n", withForeground(rarity.getColor(), rarity.getName()));
        System.out.format("Descripción: %s%n", description);
        System.out.format("Poderes estelares: %s%n",
                starPowers.stream().map(BrawlerStarPowerDto::getName).collect(Collectors.joining((", "))));
        System.out.format("Gadgets: %s%n",
                gadgets.stream().map(BrawlerGadgetDto::getName).collect(Collectors.joining((", "))));
    }

    /**
     * Muestra un mensaje informativo al usuario.
     *
     * @param message El mensaje a mostrar.
     */
    public void displayMessage(String message) {
        System.out.println(message);
    }

    /**
     * Muestra un mensaje de error por la salida de errores.
     *
     * @param error El mensaje de error.
     */
    public void displayError(String error) {
        System.err.println("ERROR: " + error);
    }

    /**
     * Aplica un color de primer plano al texto utilizando códigos ANSI.
     *
     * @param color El color en formato hexadecimal.
     * @param text  El texto al que aplicar el color.
     * @return Un objeto {@link Ansi} con el texto coloreado.
     */
    private Ansi withForeground(String color, String text) {
        return Ansi.ansi().fgRgb(color).a(text).reset();
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
