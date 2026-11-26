package com.petcare.interfaces;

import com.petcare.modelos.Servicio;
import java.util.List;

public interface ServicioDAO {
    List<Servicio> listar();
    Servicio buscar(long id);
    void guardar(Servicio servicio);
    void desactivar(long id);
}
