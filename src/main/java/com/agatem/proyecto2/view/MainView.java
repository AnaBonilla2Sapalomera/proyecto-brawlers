package com.agatem.proyecto2.view;

import java.io.Console;
import java.util.List;

import com.agatem.proyecto2.persistence.entity.User;

public class MainView {

    private Console console;

    public MainView() {
        this.console = System.console();
    }

    public int showMenu() {
        System.out.println("1. Listar usuarios");
        System.out.println("2. Mostrar usuarios externos");
        System.out.println("3. Actualizar usuario");
        System.out.println("4. Sincronizar usuarios");
        System.out.println("0. Salir");
        return Integer.parseInt(console.readLine());
    }

    public void showUsers(List<User> users) {
        for (var user : users) {
            System.out.println(user);
        }
        System.out.flush();
    }
}
