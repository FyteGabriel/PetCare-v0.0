package com.petcare.implementaciones;

import com.petcare.interfaces.CitaDAO;
import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.ClienteDAO;
import com.petcare.interfaces.MascotaDAO;
import com.petcare.interfaces.ServicioDAO;
import com.petcare.modelos.Cita;
import com.petcare.modelos.Servicio;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;

@Service
public class CitaServiceImpl implements CitaService {
    private static final ZoneId LIMA = ZoneId.of("America/Lima");
    private static final BigDecimal TARIFA_VIP = new BigDecimal("0.85");
    private static final BigDecimal TARIFA_BIENVENIDA = new BigDecimal("0.90");
    private static final BigDecimal TARIFA_FAMILIAR = new BigDecimal("0.95");
    private static final BigDecimal RECARGO_URGENCIAS = new BigDecimal("1.20");

    private final CitaDAO citas;
    private final ClienteDAO clientes;
    private final MascotaDAO mascotas;
    private final ServicioDAO servicios;

    public CitaServiceImpl(CitaDAO citas, MascotaDAO mascotas, ServicioDAO servicios, ClienteDAO clientes) {
        this.citas = citas;
        this.clientes = clientes;
        this.mascotas = mascotas;
        this.servicios = servicios;
    }

    @Override
    public List<Cita> listar() {
        return citas.listar();
    }

    @Override
    public Cita buscar(long id) {
        return citas.buscar(id);
    }

    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public BigDecimal agendar(long mascotaId, long servicioId, LocalDateTime turno) {
        if (turno == null || !turno.isAfter(LocalDateTime.now(LIMA))) {
            throw new IllegalArgumentException("El turno debe ser futuro.");
        }
        if (turno.getMinute() % 30 != 0 || turno.getSecond() != 0 || turno.getNano() != 0) {
            throw new IllegalArgumentException("Elige un turno a la hora en punto o a la media hora.");
        }

        var ficha = mascotas.buscar(mascotaId);
        if (ficha == null || !clientes.bloquear(ficha.getCliente().getId())) {
            throw new IllegalArgumentException("Elige una mascota registrada.");
        }
        if (!mascotas.bloquear(mascotaId) || !servicios.bloquear(servicioId)) {
            throw new IllegalArgumentException("Elige una mascota y un servicio registrados.");
        }
        var mascota = mascotas.buscar(mascotaId);
        var servicio = servicios.buscar(servicioId);
        if (!mascota.isActivo() || !servicio.isActivo()) {
            throw new IllegalArgumentException("La mascota y el servicio deben estar activos.");
        }
        if (citas.turnoOcupado(turno)) {
            throw new IllegalArgumentException("El turno ya está ocupado.");
        }
        if (citas.tienePendiente(mascotaId, servicioId)) {
            throw new IllegalArgumentException("La mascota ya tiene una cita pendiente para ese servicio.");
        }

        BigDecimal monto = calcularMonto(servicio, mascota.getCliente().getId());
        try {
            citas.guardar(new Cita(null, turno, "PROGRAMADA", null, monto, mascota, servicio));
        } catch (DuplicateKeyException error) {
            throw new IllegalArgumentException("El turno ya está ocupado.");
        }
        return monto;
    }

    @Override
    public List<Map<String, Object>> resumenDiario(LocalDate desde, LocalDate hasta) {
        return citas.resumenDiario(desde, hasta);
    }

    private BigDecimal calcularMonto(Servicio servicio, long clienteId) {
        String categoria = servicio.getCategoria().getNombre().trim();
        long atencionesConCosto = citas.contarAtencionesConCosto(clienteId);
        long controlesUsados = citas.contarControlesBonificados(clienteId);
        if ("Control".equalsIgnoreCase(categoria) && atencionesConCosto / 5 > controlesUsados) {
            return new BigDecimal("0.00");
        }

        BigDecimal tarifa = servicio.getPrecio();
        if ("Urgencias".equalsIgnoreCase(categoria)) {
            tarifa = tarifa.multiply(RECARGO_URGENCIAS);
        }

        BigDecimal factor = BigDecimal.ONE;
        if (clientes.buscar(clienteId).isVip()) {
            factor = TARIFA_VIP;
        } else if (!citas.tieneReservasVigentes(clienteId)) {
            factor = TARIFA_BIENVENIDA;
        } else if (mascotas.contarActivas(clienteId) >= 2) {
            factor = TARIFA_FAMILIAR;
        }
        BigDecimal monto = tarifa.multiply(factor).setScale(2, RoundingMode.HALF_UP);
        if (monto.compareTo(new BigDecimal("9999999999.99")) > 0) {
            throw new IllegalArgumentException("El monto final excede el máximo admitido. Revisa la tarifa del servicio.");
        }
        return monto;
    }

    private void bloquearPropietario(long citaId) {
        var cita = citas.buscar(citaId);
        if (cita == null || !clientes.bloquear(cita.getMascota().getCliente().getId())) {
            throw new IllegalArgumentException("La cita ya no existe.");
        }
    }

    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void atender(long id, String diagnostico) {
        if (diagnostico == null || diagnostico.isBlank() || diagnostico.trim().length() > 1000) {
            throw new IllegalArgumentException("Ingresa un diagnóstico de hasta 1000 caracteres.");
        }
        bloquearPropietario(id);
        if (citas.atender(id, diagnostico.trim()) == 0) {
            throw new IllegalArgumentException("Solo se puede atender una cita programada.");
        }
    }

    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void cancelar(long id) {
        bloquearPropietario(id);
        if (citas.cancelar(id) == 0) {
            throw new IllegalArgumentException("Solo se puede cancelar una cita programada.");
        }
    }
}
