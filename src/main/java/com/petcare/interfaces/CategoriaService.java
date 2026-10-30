package com.petcare.interfaces;

import com.petcare.modelos.Categoria;

import java.util.List;

public interface CategoriaService {
    List<Categoria> listar();

    Categoria buscar(Long id);

    Categoria guardar(Categoria categoria);

    long contarActivos();

    void desactivar(Long id);
}
