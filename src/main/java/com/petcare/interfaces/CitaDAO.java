package com.petcare.interfaces;

import com.petcare.modelos.Cita;

import java.util.List;

public interface CitaDAO {
    List<Cita> listar();

    Cita buscar(Long id);

    Cita guardar(Cita objeto);

    long contar();

    long contarEstado(String estado);

    boolean horarioOcupado(java.time.LocalDate fecha, String hora);

    int atender(Long id, String diagnostico, java.time.LocalDateTime momento);

    int cancelar(Long id, java.time.LocalDateTime momento);
}
