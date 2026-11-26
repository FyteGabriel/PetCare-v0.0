package com.petcare.implementaciones;

import com.petcare.interfaces.CategoriaDAO;
import com.petcare.interfaces.CategoriaService;
import com.petcare.modelos.Categoria;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {
    private final CategoriaDAO categorias;

    public CategoriaServiceImpl(CategoriaDAO categorias) {
        this.categorias = categorias;
    }

    @Override
    public List<Categoria> listar() { return categorias.listar(); }

    @Override
    public Categoria buscar(long id) { return categorias.buscar(id); }

    @Override
    public void registrar(String nombre) {
        categorias.guardar(new Categoria(null, Validacion.nombre(nombre)));
    }

    @Override
    public void actualizar(long id, String nombre) {
        categorias.guardar(new Categoria(id, Validacion.nombre(nombre)));
    }

    @Override
    public void eliminar(long id) {
        try {
            categorias.eliminar(id);
        } catch (DataIntegrityViolationException error) {
            throw new IllegalArgumentException("La categoría tiene servicios asociados.");
        }
    }
}
