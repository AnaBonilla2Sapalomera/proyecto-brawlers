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
            var option = mainView.showMenu();
            switch (option) {
                case 1 -> {
                    mainView.showUsers(userService.getAll());
                }
                case 2 -> {
                    System.out.println("ultra menu de mostrar todos o por id");
                    break;
                }
                case 3 -> {
                    System.out.println("ultra prompt para elegir id y preguntar si actualizar");
                    break;
                }
                case 4 -> {
                    System.out.println("ultra menu de SINCRONIZAR TODO");
                    break;
                }
                case 0 -> {
                    return;
                }
            }
        }
    }
}
