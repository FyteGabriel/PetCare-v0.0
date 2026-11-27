package com.petcare.implementaciones;

import com.petcare.interfaces.ClienteDAO;
import com.petcare.interfaces.ClienteService;
import com.petcare.modelos.Cliente;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {
    private final ClienteDAO clienteDAO;

    public ClienteServiceImpl(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    @Override
    public List<Cliente> listar() {
        return clienteDAO.listar();
    }

    @Override
    public Cliente buscar(long id) {
        return clienteDAO.buscar(id);
    }

    @Override
    public void registrar(String nombre, boolean vip) {
        guardar(null, nombre, vip);
    }

    @Override
    public void actualizar(long id, String nombre, boolean vip) {
        guardar(id, nombre, vip);
    }

    @Override
    public void eliminar(long id) {
        try {
            clienteDAO.eliminar(id);
        } catch (DataIntegrityViolationException error) {
            throw new IllegalArgumentException("El cliente tiene mascotas asociadas.");
        }
    }

    private void guardar(Long id, String nombre, boolean vip) {
        if (nombre == null || nombre.isBlank() || nombre.trim().length() > 120) {
            throw new IllegalArgumentException("Ingresa un nombre de hasta 120 caracteres.");
        }
        clienteDAO.guardar(new Cliente(id, nombre.trim(), vip));
    }
}
