package com.petcare.modelos;

import java.math.BigDecimal;

public class Servicio {
    private final Long id;
    private final String nombre;
    private final BigDecimal precio;
    private final boolean activo;
    private final Categoria categoria;

    public Servicio(Long id, String nombre, BigDecimal precio, boolean activo, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.activo = activo;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public boolean isActivo() {
        return activo;
    }

    public Categoria getCategoria() {
        return categoria;
    }
}
