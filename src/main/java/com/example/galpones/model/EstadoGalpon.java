package com.example.galpones.model;

public enum EstadoGalpon {
    NORMAL,
    ADVERTENCIA,
    CRITICO;

    public static final double UMBRAL_ADVERTENCIA = 28.0; // °C
    public static final double UMBRAL_CRITICO = 32.0;     // °C

    public static EstadoGalpon desdeTemperatura(double temperatura) {
        if (temperatura >= UMBRAL_CRITICO) {
            return CRITICO;
        } else if (temperatura >= UMBRAL_ADVERTENCIA) {
            return ADVERTENCIA;
        }
        return NORMAL;
    }
}

