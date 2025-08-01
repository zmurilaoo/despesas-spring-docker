package com.despesa.gastos.domain.execeptions;

public class ValidationUserExeception extends RuntimeException {
    public ValidationUserExeception(String message) {
        super(message);
    }
}
