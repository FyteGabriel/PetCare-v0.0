package com.petcare.implementaciones;

import com.petcare.interfaces.CitaDAO;
import com.petcare.interfaces.ClienteDAO;
import com.petcare.interfaces.MascotaDAO;
import com.petcare.interfaces.MascotaService;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MascotaServiceImpl implements MascotaService {
    private final MascotaDAO mascotas;
    private final ClienteDAO clientes;
    private final CitaDAO citas;

    public MascotaServiceImpl(MascotaDAO mascotas, ClienteDAO clientes, CitaDAO citas) {
        this.mascotas = mascotas;
        this.clientes = clientes;
        this.citas = citas;
    }

    @Override
    public List<Mascota> listar() { return mascotas.listar(); }

    @Override
    public Mascota buscar(long id) { return mascotas.buscar(id); }

    @Override
    public void registrar(String nombre, long clienteId) {
        Cliente cliente = clientes.buscar(clienteId);
        if (cliente == null) throw new IllegalArgumentException("Elige un cliente registrado.");
        mascotas.guardar(new Mascota(null, Validacion.nombre(nombre), true, cliente));
    }

    @Override
    public void actualizar(long id, String nombre) {
        Mascota actual = mascotas.buscar(id);
        if (actual == null) throw new IllegalArgumentException("La mascota ya no existe.");
        mascotas.guardar(new Mascota(id, Validacion.nombre(nombre), actual.activo(), actual.cliente()));
    }

    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void desactivar(long id) {
        if (!mascotas.bloquear(id)) throw new IllegalArgumentException("La mascota ya no existe.");
        if (citas.tienePendientes(id)) {
            throw new IllegalArgumentException("La mascota tiene citas pendientes. Atiéndelas o cancélalas primero.");
        }
        mascotas.desactivar(id);
    }
}
