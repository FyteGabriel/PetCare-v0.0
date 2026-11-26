package com.petcare.interfaces;

import com.petcare.modelos.Categoria;
import java.util.List;

public interface CategoriaDAO {
    List<Categoria> listar();
    Categoria buscar(long id);
    void guardar(Categoria categoria);
    void eliminar(long id);
}
