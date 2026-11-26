package com.petcare.interfaces;

import com.petcare.modelos.Mascota;
import java.util.List;

public interface MascotaDAO {
    List<Mascota> listar();
    Mascota buscar(long id);
    void guardar(Mascota mascota);
    void desactivar(long id);
    boolean bloquear(long id);
}
