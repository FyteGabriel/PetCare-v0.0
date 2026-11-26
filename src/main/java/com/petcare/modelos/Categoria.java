package com.petcare.modelos;

public class Categoria {
    private final Long id;
    private final String nombre;

    private final boolean activa;

    public boolean isActiva() { return activa; }

    public Categoria(Long id, String nombre) {
        this(id, nombre, true);
    }

    public Categoria(Long id, String nombre, boolean activa) {
        this.activa = activa;
        this.id = id;
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
}
