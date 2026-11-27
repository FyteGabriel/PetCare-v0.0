package com.petcare.interfaces;

import com.petcare.modelos.Cliente;
import java.util.List;

public interface ClienteDAO {
    List<Cliente> listar();
    Cliente buscar(long id);
    void guardar(Cliente registro);
    boolean bloquear(long id);
    void eliminar(long id);
}
