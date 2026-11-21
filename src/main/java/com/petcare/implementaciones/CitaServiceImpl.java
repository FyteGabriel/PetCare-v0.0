package com.petcare.implementaciones;

import com.petcare.interfaces.CitaDAO;
import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.MascotaDAO;
import com.petcare.interfaces.ServicioDAO;
import com.petcare.modelos.Cita;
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

    private final CitaDAO citas;
    private final MascotaDAO mascotas;
    private final ServicioDAO servicios;

    public CitaServiceImpl(CitaDAO citas, MascotaDAO mascotas, ServicioDAO servicios) {
        this.citas = citas;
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

        if (citas.contarPendientes(mascotaId) >= 2) {
            throw new IllegalArgumentException("La mascota puede tener como máximo dos citas programadas. Atiende o cancela una antes de reservar otra.");
        }

        BigDecimal monto = calcularMonto(servicio.getPrecio(), mascota.getCliente().isVip());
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

    private BigDecimal calcularMonto(BigDecimal precio, boolean vip) {
        return (vip ? precio.multiply(TARIFA_VIP) : precio).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public void atender(long id, String diagnostico) {
        if (diagnostico == null || diagnostico.isBlank() || diagnostico.trim().length() > 1000) {
            throw new IllegalArgumentException("Ingresa un diagnóstico de hasta 1000 caracteres.");
        }
        if (citas.atender(id, diagnostico.trim()) == 0) {
            throw new IllegalArgumentException("Solo se puede atender una cita programada.");
        }
    }

    @Override
    public void cancelar(long id) {
        if (citas.cancelar(id) == 0) {
            throw new IllegalArgumentException("Solo se puede cancelar una cita programada.");
        }
    }
}
