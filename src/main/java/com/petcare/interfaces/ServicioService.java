package com.petcare.interfaces;

import com.petcare.modelos.Servicio;
import java.math.BigDecimal;
import java.util.List;

public interface ServicioService {
    List<Servicio> listar();
    Servicio buscar(long id);
    void registrar(String nombre, BigDecimal precio, long categoriaId);
    void actualizar(long id, String nombre, BigDecimal precio, long categoriaId);
    void desactivar(long id);
    void reactivar(long id);
}
