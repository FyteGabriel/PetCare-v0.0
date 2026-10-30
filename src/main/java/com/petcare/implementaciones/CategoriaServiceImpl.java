package com.petcare.implementaciones;

import com.petcare.interfaces.CategoriaDAO;
import com.petcare.interfaces.CategoriaService;
import com.petcare.modelos.Categoria;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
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
    public Categoria buscar(Long id) {
        return id == null ? null : categoriaDAO.buscar(id);
    }

    @Override
    public long contarActivos() {
        return categoriaDAO.contarActivos();
    }

    @Override
    @Transactional
    public Categoria guardar(Categoria objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("No se recibieron datos.");
        }
        objeto.setNombre(validarTexto(objeto.getNombre(), 120, "el nombre"));
        objeto.setDescripcion(validarTexto(objeto.getDescripcion(), 500, "la descripción"));
        if (objeto.getId() != null) {
            Categoria existente = buscar(objeto.getId());
            if (existente == null) {
                throw new IllegalArgumentException("El registro ya no existe.");
            }
            objeto.setActivo(existente.isActivo());
        }
        return categoriaDAO.guardar(objeto);
    }

    @Override
    @Transactional
    public void desactivar(Long id) {
        Categoria objeto = buscar(id);
        if (objeto == null) {
            throw new IllegalArgumentException("El registro ya no existe.");
        }
        objeto.setActivo(false);
        categoriaDAO.guardar(objeto);
    }

    private String validarTexto(String valor, int maximo, String campo) {
        if (valor == null || valor.isBlank() || valor.trim().length() > maximo) {
            throw new IllegalArgumentException(
                    "Revisa "
                            + campo
                            + ": es obligatorio y admite hasta "
                            + maximo
                            + " caracteres.");
        }
        return valor.trim();
    }
}
