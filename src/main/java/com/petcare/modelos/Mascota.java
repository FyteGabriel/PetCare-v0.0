package com.petcare.modelos;

public class Mascota {
    private Long id;
    private String nombre;
    private String especie;
    private boolean activo = true;
    private Cliente cliente;

    public Mascota() {}

    public Mascota(Long id, String nombre, String especie, boolean activo, Cliente cliente) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.activo = activo;
        this.cliente = cliente;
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

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
