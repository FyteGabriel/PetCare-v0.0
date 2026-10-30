package com.petcare.modelos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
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
    private BigDecimal descuentoPct = BigDecimal.ZERO;
    private BigDecimal montoFinal = BigDecimal.ZERO;
    private LocalDate fechaRegistro = LocalDate.now(ZoneId.of("America/Lima"));
    private LocalDateTime fechaAtencion;
    private LocalDateTime fechaCancelacion;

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
            BigDecimal descuentoPct,
            BigDecimal montoFinal,
            LocalDate fechaRegistro,
            LocalDateTime fechaAtencion,
            LocalDateTime fechaCancelacion) {
        this.id = id;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.estado = estado;
        this.mascota = mascota;
        this.servicio = servicio;
        this.diagnostico = diagnostico;
        this.descuentoPct = descuentoPct;
        this.montoFinal = montoFinal;
        this.fechaRegistro = fechaRegistro;
        this.fechaAtencion = fechaAtencion;
        this.fechaCancelacion = fechaCancelacion;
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

    public BigDecimal getDescuentoPct() {
        return descuentoPct;
    }

    public void setDescuentoPct(BigDecimal descuentoPct) {
        this.descuentoPct = descuentoPct;
    }

    public BigDecimal getMontoFinal() {
        return montoFinal;
    }

    public void setMontoFinal(BigDecimal montoFinal) {
        this.montoFinal = montoFinal;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public LocalDateTime getFechaAtencion() {
        return fechaAtencion;
    }

    public void setFechaAtencion(LocalDateTime fechaAtencion) {
        this.fechaAtencion = fechaAtencion;
    }

    public LocalDateTime getFechaCancelacion() {
        return fechaCancelacion;
    }

    public void setFechaCancelacion(LocalDateTime fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion;
    }

    public LocalDateTime getFechaHora() {
        if (fecha == null || hora == null) return null;
        return fecha.atTime(LocalTime.parse(hora));
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        if (fechaHora == null) {
            fecha = null;
            hora = null;
        } else {
            fecha = fechaHora.toLocalDate();
            hora = fechaHora.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm"));
        }
    }
}
