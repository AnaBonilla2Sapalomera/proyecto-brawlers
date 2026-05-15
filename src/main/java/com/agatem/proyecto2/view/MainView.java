package com.agatem.proyecto2.view;

import java.io.Console;

import com.agatem.proyecto2.view.enums.MainMenu;

public class MainView {

    private Console console;

    public MainView() {
        this.console = System.console();
    }

    public MainMenu readMainMenuOption() {
        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Listar usuarios");
            System.out.println("2. Mostrar datos externos");
            System.out.println("3. Actualizar usuario");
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
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
