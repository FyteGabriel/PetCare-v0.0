package com.petcare.implementaciones;

final class Validacion {
    private Validacion() {}

    static String nombre(String nombre) {
        if (nombre == null || nombre.isBlank() || nombre.trim().length() > 120) {
            throw new IllegalArgumentException("Ingresa un nombre de hasta 120 caracteres.");
        }
        return nombre.trim();
    }
}
