package com.petcare.interfaces;

import com.petcare.modelos.Servicio;

import java.util.List;

public interface ServicioDAO {
    List<Servicio> listar();

    Servicio buscar(Long id);

    Servicio guardar(Servicio objeto);

    long contar();

    long contarActivos();
}
