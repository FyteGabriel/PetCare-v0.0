package com.petcare.modelos;

import java.time.LocalDate;
import java.time.ZoneId;

public class Cliente {
    private Long id;
    private String nombre;
    private String telefono;
    private String correo;
    private boolean vip;
    private boolean activo = true;
    private String apellidos;
    private LocalDate fechaRegistro = LocalDate.now(ZoneId.of("America/Lima"));

    public Cliente() {}

    public Cliente(
            Long id,
            String nombre,
            String telefono,
            String correo,
            boolean vip,
            boolean activo,
            String apellidos,
            LocalDate fechaRegistro) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.vip = vip;
        this.activo = activo;
        this.apellidos = apellidos;
        this.fechaRegistro = fechaRegistro;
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
