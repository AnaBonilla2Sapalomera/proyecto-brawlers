package com.agatem.proyecto2.view;

import java.io.Console;
import java.util.Collection;
import java.util.List;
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

public class MainView {

    private Console console;

    public MainView() {
        this.console = System.console();
    }

    public MainMenu readMainMenuOption() {
        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Listar brawlers");
            System.out.println("2. Mostrar datos externos");
            System.out.println("3. Actualizar brawler");
            System.out.println("4. Sincronizar datos");
            System.out.println("5. Salir");

            var input = console.readLine("Elige una opción: ");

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

    public ExternalSourceType readExternalSourceType() {
        while (true) {
            System.out.println("\n=== FUENTE EXTERNA ===");
            System.out.println("1. JSON (Local)");
            System.out.println("2. API (Remoto)");

            var input = console.readLine("Elige una fuente: ");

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

    public SyncType readSynchronizationType() {
        while (true) {
            System.out.println("\n=== TIPO DE SINCRONIZACIÓN ===");
            System.out.println("1. Parcial");
            System.out.println("2. Completa");

            var input = console.readLine("Elige un tipo: ");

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

    public Long readBrawlerId() {
        while (true) {
            var input = console.readLine("Introduce el ID del brawler: ");
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("ID inválido. Debe ser un número.");
            }
        }
    }

    public boolean confirmAction(String message) {
        while (true) {
            var input = console.readLine(message + " (s/n): ");
            if (input.equalsIgnoreCase("s")) {
                return true;
            }
            if (input.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Opción inválida. Prueba de nuevo.");
        }
    }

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

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayError(String error) {
        System.err.println("ERROR: " + error);
    }

    private Ansi withForeground(String color, String name) {
        // TODO: fix color
        return Ansi.ansi()
                .fgRgb(color.substring(0, 7))
                .a(name)
                .reset();
    }
}
