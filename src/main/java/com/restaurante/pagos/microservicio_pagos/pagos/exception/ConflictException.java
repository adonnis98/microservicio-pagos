package com.restaurante.pagos.microservicio_pagos.pagos.exception;

public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}
