package com.petcare.interfaces;

import com.petcare.modelos.Categoria;

import java.util.List;

public interface CategoriaDAO {
    List<Categoria> listar();

    Categoria buscar(Long id);

    Categoria guardar(Categoria objeto);

    long contar();

    long contarActivos();
}
