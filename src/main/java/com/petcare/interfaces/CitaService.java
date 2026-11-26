package com.petcare.interfaces;

import com.petcare.modelos.Cita;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface CitaService {
    List<Cita> listar();
    Cita buscar(long id);
    List<LocalDateTime> horariosDisponibles(LocalDate fecha, LocalDateTime ahora);
    BigDecimal agendar(long mascotaId, long servicioId, LocalDateTime turno);
    void atender(long id, String diagnostico);
    LocalDate cancelar(long id);
    List<Map<String, Object>> resumenDiario(LocalDate desde, LocalDate hasta);
}
