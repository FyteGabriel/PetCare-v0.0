package com.petcare.modelos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record Cita(Long id, LocalDateTime fechaHora, String estado, String diagnostico,
                   BigDecimal montoFinal, Mascota mascota, Servicio servicio) {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public String turno() {
        return fechaHora.format(FORMATO);
    }
}
