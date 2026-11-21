package com.petcare.interfaces;

import com.petcare.modelos.Servicio;
import java.util.List;

public interface ServicioDAO {
    List<Servicio> listar();
    Servicio buscar(long id);
    void guardar(Servicio registro);
    boolean nombreOcupado(String nombre, long categoriaId, Long excluirId);
    boolean bloquear(long id);
    void desactivar(long id);
}
