package com.petcare.interfaces;

import com.petcare.modelos.Categoria;
import java.util.List;

public interface CategoriaService {
    List<Categoria> listar();
    Categoria buscar(long id);
    void registrar(String nombre);
    void actualizar(long id, String nombre);
    void eliminar(long id);
}
