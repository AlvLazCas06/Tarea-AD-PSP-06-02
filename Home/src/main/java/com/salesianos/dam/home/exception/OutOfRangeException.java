package com.salesianos.dam.home.exception;

public class OutOfRangeException extends RuntimeException {
    public OutOfRangeException(String message) {
        super(message);
    }

    public OutOfRangeException() {
        super("Ha superado el valor permitido");
    }

}
