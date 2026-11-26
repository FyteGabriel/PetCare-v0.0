package com.petcare.modelos;

public record Categoria(Long id, String nombre, boolean activa) {
    public Categoria(Long id, String nombre) {
        this(id, nombre, true);
    }
}
