package com.petcare.implementaciones;

import com.petcare.interfaces.ClienteService;
import com.petcare.interfaces.MascotaDAO;
import com.petcare.interfaces.MascotaService;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class MascotaServiceImpl implements MascotaService {
    private final MascotaDAO mascotaDAO;
    private final ClienteService clienteService;

    public MascotaServiceImpl(MascotaDAO mascotaDAO, ClienteService clienteService) {
        this.mascotaDAO = mascotaDAO;
        this.clienteService = clienteService;
    }

    @Override
    public List<Mascota> listar() {
        return mascotaDAO.listar();
    }

    @Override
    public Mascota buscar(Long id) {
        return id == null ? null : mascotaDAO.buscar(id);
    }

    @Override
    public long contarActivos() {
        return mascotaDAO.contarActivos();
    }

    @Override
    @Transactional
    public Mascota guardar(Mascota objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("No se recibieron datos.");
        }
        objeto.setNombre(validarTexto(objeto.getNombre(), 120, "el nombre"));
        if ((objeto.getFechaNacimiento() == null
                || objeto.getFechaNacimiento()
                        .isAfter(java.time.LocalDate.now(java.time.ZoneId.of("America/Lima"))))) {
            throw new IllegalArgumentException("Indica una fecha de nacimiento válida.");
        }
        objeto.setEspecie(validarTexto(objeto.getEspecie(), 80, "la especie"));
        objeto.setRaza(validarTexto(objeto.getRaza(), 100, "la raza"));
        Long relacionadoId = objeto.getCliente() == null ? null : objeto.getCliente().getId();
        Cliente cliente = relacionadoId == null ? null : clienteService.buscar(relacionadoId);
        if (cliente == null || !cliente.isActivo()) {
            throw new IllegalArgumentException("Selecciona un dueño activo.");
        }
        objeto.setCliente(cliente);
        if (objeto.getId() != null) {
            Mascota existente = buscar(objeto.getId());
            if (existente == null) {
                throw new IllegalArgumentException("El registro ya no existe.");
            }
            objeto.setActivo(existente.isActivo());
        }
        return mascotaDAO.guardar(objeto);
    }

    @Override
    @Transactional
    public void desactivar(Long id) {
        Mascota objeto = buscar(id);
        if (objeto == null) {
            throw new IllegalArgumentException("El registro ya no existe.");
        }
        objeto.setActivo(false);
        mascotaDAO.guardar(objeto);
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
}
