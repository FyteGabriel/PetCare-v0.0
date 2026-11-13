package com.petcare.interfaces;

import com.petcare.modelos.Cliente;
import java.util.List;

public interface ClienteService {
    List<Cliente> listar();
    Cliente buscar(long id);
    void registrar(String nombre, boolean vip);
    void actualizar(long id, String nombre, boolean vip);
    void eliminar(long id);
}
