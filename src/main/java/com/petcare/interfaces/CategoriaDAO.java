package com.petcare.interfaces;

import com.petcare.modelos.Categoria;
import java.util.List;

public interface CategoriaDAO {
    List<Categoria> listar();
    Categoria buscar(long id);
    void guardar(Categoria registro);
    boolean bloquear(long id);
    void eliminar(long id);
}
