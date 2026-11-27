package com.petcare.interfaces;

import com.petcare.modelos.Mascota;
import java.util.List;

public interface MascotaService {
    List<Mascota> listar();
    Mascota buscar(long id);
    void registrar(String nombre, long clienteId);
    void actualizar(long id, String nombre);
    void desactivar(long id);
}
