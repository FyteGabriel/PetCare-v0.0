package com.petcare.interfaces;

import com.petcare.modelos.Cita;

import java.util.List;

public interface CitaService {
    List<Cita> listar();

    Cita buscar(Long id);

    Cita guardar(Cita cita);

    long contarEstado(String estado);

    void atender(Long id, String diagnostico);

    void cancelar(Long id);
}
