package com.petcare.servicios;

import com.petcare.repositorios.ClienteRepository;
import com.petcare.modelos.Cliente;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@Service
public class ClienteService extends ServicioConsulta<Cliente, ClienteRepository> {

    public ClienteService(ClienteRepository clientes) {
        super(clientes);
    }

    public void registrar(String nombre, boolean vip) {
        guardar(null, nombre, vip);
    }

    public void actualizar(long id, String nombre, boolean vip) {
        guardar(id, nombre, vip);
    }

    public void eliminar(long id) {
        try {
            repositorio.eliminar(id);
        } catch (DataIntegrityViolationException error) {
            throw new IllegalArgumentException("El cliente tiene mascotas asociadas.");
        }
    }

    private void guardar(Long id, String nombre, boolean vip) {
        nombre = Validacion.nombre(nombre);
        repositorio.guardar(new Cliente(id, nombre, vip));
    }
}
