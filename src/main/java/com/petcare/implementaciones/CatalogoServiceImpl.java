package com.petcare.implementaciones;

import com.petcare.interfaces.CatalogoService;
import com.petcare.interfaces.CategoriaDAO;
import com.petcare.interfaces.ServicioDAO;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Servicio;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CatalogoServiceImpl implements CatalogoService {
    private final ServicioDAO servicios;
    private final CategoriaDAO categorias;

    public CatalogoServiceImpl(ServicioDAO servicios, CategoriaDAO categorias) {
        this.servicios = servicios;
        this.categorias = categorias;
    }

    @Override
    public List<Servicio> listar() { return servicios.listar(); }

    @Override
    public Servicio buscar(long id) { return servicios.buscar(id); }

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
        servicios.desactivar(id);
    }

    private void guardar(Long id, String nombre, BigDecimal precio, long categoriaId) {
        nombre = Validacion.nombre(nombre);
        Categoria categoria = categorias.buscar(categoriaId);
        if (categoria == null) throw new IllegalArgumentException("Elige una categoría registrada.");
        if (precio == null || precio.signum() <= 0 || precio.scale() > 2
                || precio.compareTo(new BigDecimal("9999999999.99")) > 0) {
            throw new IllegalArgumentException("Ingresa un precio positivo con hasta dos decimales.");
        }
        servicios.guardar(new Servicio(id, nombre, precio, true, categoria));
    }
}
