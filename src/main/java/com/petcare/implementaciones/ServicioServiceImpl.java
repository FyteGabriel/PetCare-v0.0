package com.petcare.implementaciones;

import com.petcare.interfaces.ServicioDAO;
import com.petcare.interfaces.CategoriaDAO;
import com.petcare.interfaces.ServicioService;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Servicio;
import org.springframework.stereotype.Service;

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
    public void registrar(String nombre, BigDecimal precio, long categoriaId) {
        guardar(null, nombre, precio, categoriaId);
    }

    @Override
    public void actualizar(long id, String nombre, BigDecimal precio, long categoriaId) {
        guardar(id, nombre, precio, categoriaId);
    }

    @Override
    public void desactivar(long id) {
        servicioDAO.desactivar(id);
    }

    @Override
    public void reactivar(long id) {
        servicioDAO.reactivar(id);
    }

    private void guardar(Long id, String nombre, BigDecimal precio, long categoriaId) {
        if (nombre == null || nombre.isBlank() || nombre.trim().length() > 120) {
            throw new IllegalArgumentException("Ingresa un nombre de hasta 120 caracteres.");
        }
        Categoria categoria = categoriaDAO.buscar(categoriaId);
        if (categoria == null) throw new IllegalArgumentException("Elige una categoría registrada.");
        if (precio == null || precio.signum() <= 0 || precio.scale() > 2
                || precio.compareTo(new BigDecimal("9999999999.99")) > 0) {
            throw new IllegalArgumentException("Ingresa un precio positivo con hasta dos decimales.");
        }
        servicioDAO.guardar(new Servicio(id, nombre.trim(), precio, true, categoria));
    }
}
