package com.petcare.implementaciones;

import com.petcare.interfaces.ClienteDAO;
import com.petcare.interfaces.ClienteService;
import com.petcare.modelos.Cliente;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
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
    public Cliente buscar(Long id) {
        return id == null ? null : clienteDAO.buscar(id);
    }

    @Override
    public long contarActivos() {
        return clienteDAO.contarActivos();
    }

    @Override
    @Transactional
    public Cliente guardar(Cliente objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("No se recibieron datos.");
        }
        objeto.setApellidos(validarTexto(objeto.getApellidos(), 120, "los apellidos"));
        objeto.setNombre(validarTexto(objeto.getNombre(), 120, "el nombre"));
        objeto.setTelefono(validarTexto(objeto.getTelefono(), 30, "el teléfono"));
        objeto.setCorreo(validarCorreo(objeto.getCorreo()).toLowerCase(java.util.Locale.ROOT));
        if (!objeto.getTelefono().matches("9[0-9]{8}")) {
            throw new IllegalArgumentException(
                    "El celular debe tener nueve dígitos y empezar con 9.");
        }
        if (clienteDAO.existeCorreo(
                objeto.getCorreo(), objeto.getId() == null ? -1L : objeto.getId())) {
            throw new IllegalArgumentException("Ya existe un cliente con ese correo.");
        }
        if (objeto.getId() != null) {
            Cliente existente = buscar(objeto.getId());
            if (existente == null) {
                throw new IllegalArgumentException("El registro ya no existe.");
            }
            objeto.setActivo(existente.isActivo());
            objeto.setFechaRegistro(existente.getFechaRegistro());
        }
        return clienteDAO.guardar(objeto);
    }

    @Override
    @Transactional
    public void desactivar(Long id) {
        Cliente objeto = buscar(id);
        if (objeto == null) {
            throw new IllegalArgumentException("El registro ya no existe.");
        }
        objeto.setActivo(false);
        clienteDAO.guardar(objeto);
    }

    private String validarTexto(String valor, int maximo, String campo) {
        if (valor == null || valor.isBlank() || valor.trim().length() > maximo) {
            throw new IllegalArgumentException(
                    "Revisa "
                            + campo
                            + ": es obligatorio y admite hasta "
                            + maximo
                            + " caracteres.");
        }
        return valor.trim();
    }

    private String validarCorreo(String valor) {
        String correo = validarTexto(valor, 180, "el correo");
        if (!correo.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("Ingresa un correo válido.");
        }
        return correo;
    }
}
