package com.petcare.interfaces;

import com.petcare.modelos.Mascota;

import java.util.List;

public interface MascotaService {
    List<Mascota> listar();

    Mascota buscar(Long id);

    Mascota guardar(Mascota mascota);

    long contarActivos();

    void desactivar(Long id);
}
