package com.agatem.proyecto2.exception;

/**
 * Excepción personalizada para la aplicación.
 * Se utiliza para envolver y relanzar excepciones específicas del dominio o
 * errores controlados.
 */
public class AppException extends Exception {

    /**
     * Crea una nueva AppException con un mensaje descriptivo y la causa original.
     *
     * @param message Mensaje detallando el error.
     * @param cause   La excepción original que provocó este error.
     */
    public AppException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Crea una nueva AppException solo con un mensaje descriptivo.
     *
     * @param message Mensaje detallando el error.
     */
    public AppException(String message) {
        super(message);
    }
}
