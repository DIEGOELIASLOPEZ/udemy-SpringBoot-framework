package com.elias.springboot.ordenes_servicio.exceptions;

public class NoFoundOrder extends RuntimeException {

    public NoFoundOrder(String message) {
        super(message);
    }

}
