package com.petcare.modelos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Cita {
    private final Long id;
    private final LocalDateTime fechaHora;
    private final String estado;
    private final String diagnostico;
    private final BigDecimal montoFinal;
    private final Mascota mascota;
    private final Servicio servicio;

    public Cita(Long id, LocalDateTime fechaHora, String estado, String diagnostico, BigDecimal montoFinal, Mascota mascota, Servicio servicio) {
        this.id = id;
        this.fechaHora = fechaHora;
        this.estado = estado;
        this.diagnostico = diagnostico;
        this.montoFinal = montoFinal;
        this.mascota = mascota;
        this.servicio = servicio;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getEstado() {
        return estado;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public BigDecimal getMontoFinal() {
        return montoFinal;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public String getTurno() {
        return fechaHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
}
