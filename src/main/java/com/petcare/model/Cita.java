package com.petcare.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Cita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCita;
    private LocalDateTime fechaHora;
    private String motivo;
    private String estado;
    private double descuentoPct;
    private double montoFinal;

    @ManyToOne
    private Mascota mascota;

    @ManyToOne
    private Servicio servicio;

    // Getters y Setters
    public Long getIdCita() { return idCita; }
    public void setIdCita(Long id) { this.idCita = id; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fh) { this.fechaHora = fh; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String m) { this.motivo = m; }
    public String getEstado() { return estado; }
    public void setEstado(String e) { this.estado = e; }
    public double getDescuentoPct() { return descuentoPct; }
    public void setDescuentoPct(double d) { this.descuentoPct = d; }
    public double getMontoFinal() { return montoFinal; }
    public void setMontoFinal(double mf) { this.montoFinal = mf; }
    public Mascota getMascota() { return mascota; }
    public void setMascota(Mascota m) { this.mascota = m; }
    public Servicio getServicio() { return servicio; }
    public void setServicio(Servicio s) { this.servicio = s; }
}
