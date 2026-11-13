package com.petcare.implementaciones;

import com.petcare.interfaces.CategoriaDAO;
import com.petcare.interfaces.CategoriaService;
import com.petcare.modelos.Categoria;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {
    private final CategoriaDAO categoriaDAO;

    public CategoriaServiceImpl(CategoriaDAO categoriaDAO) {
        this.categoriaDAO = categoriaDAO;
    }

    @Override
    public List<Categoria> listar() {
        return categoriaDAO.listar();
    }

    @Override
    public Categoria buscar(long id) {
        return categoriaDAO.buscar(id);
    }

    @Override
    public void registrar(String nombre) {
        guardar(null, nombre);
    }

    @Override
    public void actualizar(long id, String nombre) {
        guardar(id, nombre);
    }

    @Override
    public void eliminar(long id) {
        try {
            categoriaDAO.eliminar(id);
        } catch (DataIntegrityViolationException error) {
            throw new IllegalArgumentException("La categoría tiene servicios asociados.");
        }
    }

    private void guardar(Long id, String nombre) {
        if (nombre == null || nombre.isBlank() || nombre.trim().length() > 120) {
            throw new IllegalArgumentException("Ingresa un nombre de hasta 120 caracteres.");
        }
        categoriaDAO.guardar(new Categoria(id, nombre.trim()));
    }
}
