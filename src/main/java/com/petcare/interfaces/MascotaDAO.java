package com.petcare.interfaces;

import com.petcare.modelos.Mascota;

import java.util.List;

public interface MascotaDAO {
    List<Mascota> listar();

    Mascota buscar(Long id);

    Mascota guardar(Mascota objeto);

    long contar();

    long contarActivos();
}
