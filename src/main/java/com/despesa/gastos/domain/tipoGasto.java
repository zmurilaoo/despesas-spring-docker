package com.despesa.gastos.domain;

public enum tipoGasto {
    COMIDA("comida"),
    COMBUSTIVEL("combustivel");


    private String enumGasto;

    tipoGasto(String enumGasto){
        this.enumGasto = enumGasto;
    }

    public String getEnumGasto() {
        return enumGasto;
    }
}
