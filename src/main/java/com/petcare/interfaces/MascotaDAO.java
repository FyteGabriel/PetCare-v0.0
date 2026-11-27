package com.petcare.interfaces;

import com.petcare.modelos.Mascota;
import java.util.List;

public interface MascotaDAO {
    List<Mascota> listar();
    Mascota buscar(long id);
    void guardar(Mascota registro);
    long contarActivas(long clienteId);
    boolean bloquear(long id);
    void desactivar(long id);
}
