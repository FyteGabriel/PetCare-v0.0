package com.petcare.modelos;

import java.math.BigDecimal;

public class Servicio {
    private Long id;
    private String nombre;
    private BigDecimal precio;
    private boolean activo = true;
    private Categoria categoria;

    public Servicio() {}

    public Servicio(
            Long id, String nombre, BigDecimal precio, boolean activo, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.activo = activo;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
