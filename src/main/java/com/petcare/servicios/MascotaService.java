package com.petcare.servicios;

import com.petcare.repositorios.MascotaRepository;
import com.petcare.repositorios.ClienteRepository;
import com.petcare.repositorios.CitaRepository;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;


@Service
public class MascotaService extends ServicioConsulta<Mascota, MascotaRepository> {
    private final ClienteRepository clientes;
    private final CitaRepository citas;

    public MascotaService(MascotaRepository mascotas, ClienteRepository clientes, CitaRepository citas) {
        super(mascotas);
        this.clientes = clientes;
        this.citas = citas;
    }

    public void registrar(String nombre, long clienteId) {
        guardar(null, nombre, clienteId);
    }

    public void actualizar(long id, String nombre) {
        Mascota mascota = repositorio.buscar(id);
        if (mascota == null) throw new IllegalArgumentException("La mascota ya no existe.");
        guardar(id, nombre, mascota.cliente().id());
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void desactivar(long id) {
        if (!repositorio.bloquear(id)) throw new IllegalArgumentException("La mascota ya no existe.");
        if (citas.tienePendientes(id)) {
            throw new IllegalArgumentException("La mascota tiene citas pendientes. Atiéndelas o cancélalas primero.");
        }
        repositorio.desactivar(id);
    }

    private void guardar(Long id, String nombre, long clienteId) {
        nombre = Validacion.nombre(nombre);
        Cliente cliente = clientes.buscar(clienteId);
        if (cliente == null) throw new IllegalArgumentException("Elige un cliente registrado.");
        repositorio.guardar(new Mascota(id, nombre, true, cliente));
    }
}
