package com.salesianos.dam.home.exception;

public class ViviendaNotFoundException extends RuntimeException {
    public ViviendaNotFoundException(String message) {
        super(message);
    }

    public ViviendaNotFoundException() {
        super("No se han encontrado viviendas.");
    }

}
