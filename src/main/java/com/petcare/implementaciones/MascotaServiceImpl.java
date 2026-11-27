package com.petcare.implementaciones;

import com.petcare.interfaces.MascotaDAO;
import com.petcare.interfaces.ClienteDAO;
import com.petcare.interfaces.CitaDAO;
import com.petcare.interfaces.MascotaService;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MascotaServiceImpl implements MascotaService {
    private final MascotaDAO mascotaDAO;
    private final ClienteDAO clienteDAO;
    private final CitaDAO citaDAO;

    public MascotaServiceImpl(MascotaDAO mascotaDAO, ClienteDAO clienteDAO, CitaDAO citaDAO) {
        this.mascotaDAO = mascotaDAO;
        this.clienteDAO = clienteDAO;
        this.citaDAO = citaDAO;
    }

    @Override
    public List<Mascota> listar() {
        return mascotaDAO.listar();
    }

    @Override
    public Mascota buscar(long id) {
        return mascotaDAO.buscar(id);
    }

    @Override
    public void registrar(String nombre, long clienteId) {
        guardar(null, nombre, clienteId);
    }

    @Override
    public void actualizar(long id, String nombre) {
        Mascota mascota = mascotaDAO.buscar(id);
        if (mascota == null) throw new IllegalArgumentException("La mascota ya no existe.");
        guardar(id, nombre, mascota.getCliente().getId());
    }

    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void desactivar(long id) {
        if (!mascotaDAO.bloquear(id)) throw new IllegalArgumentException("La mascota ya no existe.");
        if (citaDAO.tienePendientes(id)) {
            throw new IllegalArgumentException("La mascota tiene citas pendientes. Atiéndelas o cancélalas primero.");
        }
        mascotaDAO.desactivar(id);
    }

    private void guardar(Long id, String nombre, long clienteId) {
        if (nombre == null || nombre.isBlank() || nombre.trim().length() > 120) {
            throw new IllegalArgumentException("Ingresa un nombre de hasta 120 caracteres.");
        }
        Cliente cliente = clienteDAO.buscar(clienteId);
        if (cliente == null) throw new IllegalArgumentException("Elige un cliente registrado.");
        mascotaDAO.guardar(new Mascota(id, nombre.trim(), true, cliente));
    }
}
