package com.despesa.gastos.domain.execeptions;

public class BadRequestExeception extends RuntimeException {
    public BadRequestExeception(String message) {
        super(message);
    }
}
