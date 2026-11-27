package com.petcare.interfaces;

import com.petcare.modelos.Cita;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface CitaDAO {
    List<Cita> listar();
    Cita buscar(long id);
    void guardar(Cita cita);
    boolean turnoOcupado(LocalDateTime turno);
    boolean tienePendientes(long mascotaId);
    boolean tienePendiente(long mascotaId, long servicioId);
    boolean tieneReservasVigentes(long clienteId);
    long contarAtencionesConCosto(long clienteId);
    long contarControlesBonificados(long clienteId);
    int atender(long id, String diagnostico);
    int cancelar(long id);
    List<Map<String, Object>> resumenDiario(LocalDate desde, LocalDate hasta);
}
