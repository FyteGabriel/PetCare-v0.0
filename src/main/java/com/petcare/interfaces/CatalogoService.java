package com.petcare.interfaces;

import com.petcare.modelos.Servicio;

import java.util.List;

public interface CatalogoService {
    List<Servicio> listar();

    Servicio buscar(Long id);

    Servicio guardar(Servicio servicio);

    long contarActivos();

    void desactivar(Long id);
}
