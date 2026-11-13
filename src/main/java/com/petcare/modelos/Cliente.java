package com.petcare.modelos;

public class Cliente {
    private final Long id;
    private final String nombre;
    private final boolean vip;

    public Cliente(Long id, String nombre, boolean vip) {
        this.id = id;
        this.nombre = nombre;
        this.vip = vip;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isVip() {
        return vip;
    }
}
