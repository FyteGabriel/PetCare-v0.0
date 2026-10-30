package com.petcare.implementaciones;

import com.petcare.interfaces.CatalogoService;
import com.petcare.interfaces.CategoriaService;
import com.petcare.interfaces.ServicioDAO;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Servicio;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CatalogoServiceImpl implements CatalogoService {
    private final ServicioDAO servicioDAO;
    private final CategoriaService categoriaService;

    public CatalogoServiceImpl(ServicioDAO servicioDAO, CategoriaService categoriaService) {
        this.servicioDAO = servicioDAO;
        this.categoriaService = categoriaService;
    }

    @Override
    public List<Servicio> listar() {
        return servicioDAO.listar();
    }

    @Override
    public Servicio buscar(Long id) {
        return id == null ? null : servicioDAO.buscar(id);
    }

    @Override
    public long contarActivos() {
        return servicioDAO.contarActivos();
    }

    @Override
    @Transactional
    public Servicio guardar(Servicio objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("No se recibieron datos.");
        }
        objeto.setNombre(validarTexto(objeto.getNombre(), 120, "el nombre"));
        objeto.setDescripcion(validarTexto(objeto.getDescripcion(), 500, "la descripción"));
        objeto.setPrecio(validarPrecio(objeto.getPrecio()));
        Long relacionadoId = objeto.getCategoria() == null ? null : objeto.getCategoria().getId();
        Categoria categoria = relacionadoId == null ? null : categoriaService.buscar(relacionadoId);
        if (categoria == null || !categoria.isActivo()) {
            throw new IllegalArgumentException("Selecciona una categoría activa.");
        }
        objeto.setCategoria(categoria);
        if (objeto.getId() != null) {
            Servicio existente = buscar(objeto.getId());
            if (existente == null) {
                throw new IllegalArgumentException("El registro ya no existe.");
            }
            objeto.setActivo(existente.isActivo());
        }
        return servicioDAO.guardar(objeto);
    }

    @Override
    @Transactional
    public void desactivar(Long id) {
        Servicio objeto = buscar(id);
        if (objeto == null) {
            throw new IllegalArgumentException("El registro ya no existe.");
        }
        objeto.setActivo(false);
        servicioDAO.guardar(objeto);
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

    private java.math.BigDecimal validarPrecio(java.math.BigDecimal precio) {
        if (precio == null
                || precio.signum() <= 0
                || precio.scale() > 2
                || precio.compareTo(new java.math.BigDecimal("9999999999.99")) > 0) {
            throw new IllegalArgumentException(
                    "El precio debe ser positivo y tener como máximo dos decimales.");
        }
        return precio.setScale(2);
    }
}
