package com.restaurante.pagos.microservicio_pagos.pagos.exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
