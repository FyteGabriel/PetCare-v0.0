package com.petcare.servicios;

import com.petcare.repositorios.RepositorioJdbc;
import java.util.List;

public abstract class ServicioConsulta<T, R extends RepositorioJdbc<T>> {
    protected final R repositorio;

    protected ServicioConsulta(R repositorio) {
        this.repositorio = repositorio;
    }

    public List<T> listar() {
        return repositorio.listar();
    }

    public T buscar(long id) {
        return repositorio.buscar(id);
    }
}
