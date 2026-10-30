package com.petcare.interfaces;

import com.petcare.modelos.Cliente;

import java.util.List;

public interface ClienteService {
    List<Cliente> listar();

    Cliente buscar(Long id);

    Cliente guardar(Cliente cliente);

    long contarActivos();

    void desactivar(Long id);
}
