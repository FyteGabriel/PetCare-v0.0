package com.petcare.modelos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Cita {
    private Long id;
    private LocalDate fecha;
    private String hora;
    private String motivo;
    private String estado = "PROGRAMADA";
    private Mascota mascota;
    private Servicio servicio;
    private String diagnostico = "";
    private BigDecimal montoFinal = new BigDecimal("0.00");

    public Cita() {}

    public Cita(
            Long id,
            LocalDate fecha,
            String hora,
            String motivo,
            String estado,
            Mascota mascota,
            Servicio servicio,
            String diagnostico,
            BigDecimal montoFinal) {
        this.id = id;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.estado = estado;
        this.mascota = mascota;
        this.servicio = servicio;
        this.diagnostico = diagnostico;
        this.montoFinal = montoFinal;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public BigDecimal getMontoFinal() {
        return montoFinal;
    }

    public void setMontoFinal(BigDecimal montoFinal) {
        this.montoFinal = montoFinal;
    }

    public LocalDateTime getFechaHora() {
        return fecha == null || hora == null ? null : fecha.atTime(LocalTime.parse(hora));
    }

    public void setFechaHora(LocalDateTime momento) {
        fecha = momento == null ? null : momento.toLocalDate();
        hora =
                momento == null
                        ? null
                        : momento.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm"));
    }
}
