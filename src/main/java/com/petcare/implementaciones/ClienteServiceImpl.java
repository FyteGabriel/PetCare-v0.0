package com.petcare.implementaciones;

import com.petcare.interfaces.ClienteDAO;
import com.petcare.interfaces.ClienteService;
import com.petcare.modelos.Cliente;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {
    private final ClienteDAO clientes;

    public ClienteServiceImpl(ClienteDAO clientes) {
        this.clientes = clientes;
    }

    @Override
    public List<Cliente> listar() { return clientes.listar(); }

    @Override
    public Cliente buscar(long id) { return clientes.buscar(id); }

    @Override
    public void registrar(String nombre, boolean vip) {
        clientes.guardar(new Cliente(null, Validacion.nombre(nombre), vip));
    }

    @Override
    public void actualizar(long id, String nombre, boolean vip) {
        clientes.guardar(new Cliente(id, Validacion.nombre(nombre), vip));
    }

    @Override
    public void eliminar(long id) {
        try {
            clientes.eliminar(id);
        } catch (DataIntegrityViolationException error) {
            throw new IllegalArgumentException("El cliente tiene mascotas asociadas.");
        }
    }
}
