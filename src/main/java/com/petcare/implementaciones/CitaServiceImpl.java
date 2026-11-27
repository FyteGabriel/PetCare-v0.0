package com.petcare.implementaciones;

import com.petcare.interfaces.*;
import com.petcare.modelos.*;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;
import java.util.*;

@Service
public class CitaServiceImpl implements CitaService {
    private static final ZoneId LIMA = ZoneId.of("America/Lima");
    private static final BigDecimal MAX = new BigDecimal("9999999999.99");

    private final CitaDAO citas;
    private final MascotaDAO mascotas;
    private final ServicioDAO servicios;

    public CitaServiceImpl(CitaDAO citas, MascotaDAO mascotas, ServicioDAO servicios) {
        this.citas = citas;
        this.mascotas = mascotas;
        this.servicios = servicios;
    }

    @Override public List<Cita> listar() { return citas.listar(); }
    @Override public Cita buscar(long id) { return citas.buscar(id); }
    @Override public List<Map<String, Object>> resumenDiario(LocalDate desde, LocalDate hasta) {
        return citas.resumenDiario(desde, hasta);
    }

    @Override
    public List<LocalDateTime> horariosDisponibles(LocalDate fecha, LocalDateTime ahora) {
        List<LocalDateTime> ocupados = citas.turnosOcupados(fecha);
        List<LocalDateTime> libres = new ArrayList<>();
        for (LocalDateTime t = fecha.atTime(8, 0); t.isBefore(fecha.atTime(18, 0)); t = t.plusMinutes(30)) {
            if (t.isAfter(ahora) && !ocupados.contains(t)) libres.add(t);
        }
        return libres;
    }

    @Override
    @Transactional
    public BigDecimal agendar(long mascotaId, long servicioId, LocalDateTime turno) {
        if (turno == null || !turno.isAfter(LocalDateTime.now(LIMA))) {
            throw new IllegalArgumentException("El turno debe ser futuro.");
        }
        if (turno.getHour() < 8 || turno.getHour() >= 18) {
            throw new IllegalArgumentException("Elige un turno entre las 08:00 y las 17:30.");
        }
        if (turno.getMinute() % 30 != 0 || turno.getSecond() != 0 || turno.getNano() != 0) {
            throw new IllegalArgumentException("Elige un turno a la hora en punto o a la media hora.");
        }
        if (!mascotas.bloquear(mascotaId)) throw new IllegalArgumentException("Elige una mascota registrada.");
        Mascota mascota = mascotas.buscar(mascotaId);
        Servicio servicio = servicios.buscar(servicioId);
        if (mascota == null || servicio == null || !mascota.activo() || !servicio.activo()) {
            throw new IllegalArgumentException("La mascota y el servicio deben estar activos.");
        }
        if (citas.turnoOcupado(turno)) throw new IllegalArgumentException("El turno ya está ocupado.");
        if (citas.tienePendiente(mascotaId, servicioId)) {
            throw new IllegalArgumentException("La mascota ya tiene una cita pendiente para ese servicio.");
        }

        BigDecimal tarifa = servicio.precio();
        if ("Urgencias".equalsIgnoreCase(servicio.categoria().nombre().trim())) {
            tarifa = tarifa.multiply(new BigDecimal("1.20"));
        }
        if (mascota.cliente().vip()) tarifa = tarifa.multiply(new BigDecimal("0.85"));
        BigDecimal monto = tarifa.setScale(2, RoundingMode.HALF_UP);
        if (monto.compareTo(MAX) > 0) throw new IllegalArgumentException("El monto final excede el máximo admitido.");

        try {
            citas.guardar(new Cita(null, turno, "PROGRAMADA", null, monto, mascota, servicio));
        } catch (DuplicateKeyException e) {
            throw new IllegalArgumentException("El turno ya está ocupado.");
        }
        return monto;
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
    public LocalDate cancelar(long id) {
        Cita cita = citas.buscar(id);
        if (cita == null) throw new IllegalArgumentException("La cita ya no existe.");
        if (citas.cancelar(id) == 0) throw new IllegalArgumentException("Solo se puede cancelar una cita programada.");
        return cita.fechaHora().toLocalDate();
    }
}
