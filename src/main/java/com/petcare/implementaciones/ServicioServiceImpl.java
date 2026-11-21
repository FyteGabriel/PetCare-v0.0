package com.petcare.implementaciones;

import com.petcare.interfaces.ServicioDAO;
import com.petcare.interfaces.CategoriaDAO;
import com.petcare.interfaces.ServicioService;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Servicio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ServicioServiceImpl implements ServicioService {
    private final ServicioDAO servicioDAO;
    private final CategoriaDAO categoriaDAO;

    public ServicioServiceImpl(ServicioDAO servicioDAO, CategoriaDAO categoriaDAO) {
        this.servicioDAO = servicioDAO;
        this.categoriaDAO = categoriaDAO;
    }

    @Override
    public List<Servicio> listar() {
        return servicioDAO.listar();
    }

    @Override
    public Servicio buscar(long id) {
        return servicioDAO.buscar(id);
    }

    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void registrar(String nombre, BigDecimal precio, long categoriaId) {
        guardar(null, nombre, precio, categoriaId);
    }

    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void actualizar(long id, String nombre, BigDecimal precio, long categoriaId) {
        guardar(id, nombre, precio, categoriaId);
    }

    @Override
    public void desactivar(long id) {
        servicioDAO.desactivar(id);
    }

    private void guardar(Long id, String nombre, BigDecimal precio, long categoriaId) {
        if (nombre == null || nombre.isBlank() || nombre.trim().length() > 120) {
            throw new IllegalArgumentException("Ingresa un nombre de hasta 120 caracteres.");
        }
        if (!categoriaDAO.bloquear(categoriaId)) {
            throw new IllegalArgumentException("Elige una categoría registrada.");
        }
        Categoria categoria = categoriaDAO.buscar(categoriaId);
        if (categoria == null) throw new IllegalArgumentException("Elige una categoría registrada.");
        if (precio == null || precio.compareTo(new BigDecimal("10.00")) < 0 || precio.scale() > 2
                || precio.compareTo(new BigDecimal("9999999999.99")) > 0) {
            throw new IllegalArgumentException("La tarifa mínima del servicio es S/ 10.00. Usa como máximo dos decimales.");
        }
        if (servicioDAO.nombreOcupado(nombre, categoriaId, id)) {
            throw new IllegalArgumentException("Ya existe un servicio con ese nombre en la categoría. Edita el registro existente.");
        }
        servicioDAO.guardar(new Servicio(id, nombre.trim(), precio, true, categoria));
    }
}
