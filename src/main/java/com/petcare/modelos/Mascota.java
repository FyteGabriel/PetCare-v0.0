package com.petcare.modelos;

public class Mascota {
    private final Long id;
    private final String nombre;
    private final boolean activo;
    private final Cliente cliente;

    public Mascota(Long id, String nombre, boolean activo, Cliente cliente) {
        this.id = id;
        this.nombre = nombre;
        this.activo = activo;
        this.cliente = cliente;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isActivo() {
        return activo;
    }

    public Cliente getCliente() {
        return cliente;
    }
}
