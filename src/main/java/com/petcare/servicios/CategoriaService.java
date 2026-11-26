package com.petcare.servicios;

import com.petcare.repositorios.CategoriaRepository;
import com.petcare.modelos.Categoria;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService extends ServicioConsulta<Categoria, CategoriaRepository> {

    public CategoriaService(CategoriaRepository categorias) {
        super(categorias);
    }

    public void registrar(String nombre) {
        guardar(null, nombre);
    }

    public void actualizar(long id, String nombre) {
        guardar(id, nombre);
    }

    public void eliminar(long id) {
        repositorio.eliminar(id);
    }

    private void guardar(Long id, String nombre) {
        nombre = Validacion.nombre(nombre);
        repositorio.guardar(new Categoria(id, nombre));
    }
}
