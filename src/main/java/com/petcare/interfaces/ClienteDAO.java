package com.petcare.interfaces;

import com.petcare.modelos.Cliente;

import java.util.List;

public interface ClienteDAO {
    List<Cliente> listar();

    Cliente buscar(Long id);

    Cliente guardar(Cliente objeto);

    long contar();

    long contarActivos();

    boolean existeCorreo(String correo, Long otroId);
}
