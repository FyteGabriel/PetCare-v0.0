package com.petcare.servicios;

import com.petcare.repositorios.ServicioRepository;
import com.petcare.repositorios.CategoriaRepository;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Servicio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class ServicioService extends ServicioConsulta<Servicio, ServicioRepository> {
    private final CategoriaRepository categorias;

    public ServicioService(ServicioRepository servicios, CategoriaRepository categorias) {
        super(servicios);
        this.categorias = categorias;
    }

    @Transactional
    public void registrar(String nombre, BigDecimal precio, long categoriaId) {
        guardar(null, nombre, precio, categoriaId);
    }

    @Transactional
    public void actualizar(long id, String nombre, BigDecimal precio, long categoriaId) {
        guardar(id, nombre, precio, categoriaId);
    }

    public void desactivar(long id) {
        repositorio.desactivar(id);
    }

    private void guardar(Long id, String nombre, BigDecimal precio, long categoriaId) {
        nombre = Validacion.nombre(nombre);
        if (!categorias.bloquearActiva(categoriaId)) throw new IllegalArgumentException("Elige una categoría activa.");
        Categoria categoria = categorias.buscar(categoriaId);
        if (precio == null || precio.signum() <= 0 || precio.scale() > 2
                || precio.compareTo(new BigDecimal("9999999999.99")) > 0) {
            throw new IllegalArgumentException("Ingresa un precio positivo con hasta dos decimales.");
        }
        repositorio.guardar(new Servicio(id, nombre, precio, true, categoria));
    }
}
