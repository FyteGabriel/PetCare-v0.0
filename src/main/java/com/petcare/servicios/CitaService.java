package com.petcare.servicios;

import com.petcare.repositorios.CitaRepository;
import com.petcare.repositorios.CategoriaRepository;
import com.petcare.repositorios.ClienteRepository;
import com.petcare.repositorios.MascotaRepository;
import com.petcare.repositorios.ServicioRepository;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class CitaService extends ServicioConsulta<Cita, CitaRepository> {
    private static final int APERTURA = 8, CIERRE = 18, MINUTOS_POR_TURNO = 30;
    private static final ZoneId LIMA = ZoneId.of("America/Lima");
    private static final BigDecimal TARIFA_VIP = new BigDecimal("0.85");
    private static final BigDecimal RECARGO_URGENCIAS = new BigDecimal("1.20");

    private final CategoriaRepository categorias;
    private final ClienteRepository clientes;
    private final MascotaRepository mascotas;
    private final ServicioRepository servicios;

    public CitaService(CitaRepository citas, MascotaRepository mascotas, ServicioRepository servicios, ClienteRepository clientes, CategoriaRepository categorias) {
        super(citas);
        this.categorias = categorias;
        this.clientes = clientes;
        this.mascotas = mascotas;
        this.servicios = servicios;
    }

    public List<LocalDateTime> horariosDisponibles(LocalDate fecha, LocalDateTime ahora) {
        var ocupados = repositorio.turnosOcupados(fecha);
        var libres = new ArrayList<LocalDateTime>();
        var cierre = fecha.atTime(CIERRE, 0);
        for (var turno = fecha.atTime(APERTURA, 0); turno.isBefore(cierre); turno = turno.plusMinutes(MINUTOS_POR_TURNO)) {
            if (turno.isAfter(ahora) && !ocupados.contains(turno)) libres.add(turno);
        }
        return libres;
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public BigDecimal agendar(long mascotaId, long servicioId, LocalDateTime turno) {
        if (turno == null || !turno.isAfter(LocalDateTime.now(LIMA))) {
            throw new IllegalArgumentException("El turno debe ser futuro.");
        }
        if (turno.getHour() < APERTURA || turno.getHour() >= CIERRE) {
            throw new IllegalArgumentException("Elige un turno entre las 08:00 y las 17:30.");
        }
        if (turno.getMinute() % MINUTOS_POR_TURNO != 0 || turno.getSecond() != 0 || turno.getNano() != 0) {
            throw new IllegalArgumentException("Elige un turno a la hora en punto o a la media hora.");
        }

        var ficha = mascotas.buscar(mascotaId);
        if (ficha == null || !clientes.bloquear(ficha.cliente().id())) {
            throw new IllegalArgumentException("Elige una mascota registrada.");
        }
        if (!mascotas.bloquear(mascotaId) || !servicios.bloquear(servicioId)) {
            throw new IllegalArgumentException("Elige una mascota y un servicio registrados.");
        }
        var mascota = mascotas.buscar(mascotaId);
        var servicio = servicios.buscar(servicioId);
        if (!categorias.bloquearActiva(servicio.categoria().id())) {
            throw new IllegalArgumentException("La categoría del servicio está inactiva.");
        }
        if (!mascota.activo() || !servicio.activo()) {
            throw new IllegalArgumentException("La mascota y el servicio deben estar activos.");
        }
        if (repositorio.turnoOcupado(turno)) {
            throw new IllegalArgumentException("El turno ya está ocupado.");
        }
        if (repositorio.tienePendiente(mascotaId, servicioId)) {
            throw new IllegalArgumentException("La mascota ya tiene una cita pendiente para ese servicio.");
        }

        BigDecimal monto = calcularMonto(servicio, mascota.cliente().vip());
        try {
            repositorio.guardar(new Cita(null, turno, "PROGRAMADA", null, monto, mascota, servicio));
        } catch (DuplicateKeyException error) {
            throw new IllegalArgumentException("El turno ya está ocupado.");
        }
        return monto;
    }

    public List<Map<String, Object>> resumenDiario(LocalDate desde, LocalDate hasta) {
        return repositorio.resumenDiario(desde, hasta);
    }

    private BigDecimal calcularMonto(Servicio servicio, boolean vip) {
        String categoria = servicio.categoria().nombre().trim();
        BigDecimal tarifa = servicio.precio();
        if ("Urgencias".equalsIgnoreCase(categoria)) {
            tarifa = tarifa.multiply(RECARGO_URGENCIAS);
        }

        if (vip) tarifa = tarifa.multiply(TARIFA_VIP);
        BigDecimal monto = tarifa.setScale(2, RoundingMode.HALF_UP);
        if (monto.compareTo(new BigDecimal("9999999999.99")) > 0) {
            throw new IllegalArgumentException("El monto final excede el máximo admitido. Revisa la tarifa del servicio.");
        }
        return monto;
    }

    private Cita bloquearPropietario(long citaId) {
        var cita = repositorio.buscar(citaId);
        if (cita == null || !clientes.bloquear(cita.mascota().cliente().id())) {
            throw new IllegalArgumentException("La cita ya no existe.");
        }
        return cita;
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void atender(long id, String diagnostico) {
        if (diagnostico == null || diagnostico.isBlank() || diagnostico.trim().length() > 1000) {
            throw new IllegalArgumentException("Ingresa un diagnóstico de hasta 1000 caracteres.");
        }
        bloquearPropietario(id);
        if (repositorio.atender(id, diagnostico.trim()) == 0) {
            throw new IllegalArgumentException("Solo se puede atender una cita programada.");
        }
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public LocalDate cancelar(long id) {
        var cita = bloquearPropietario(id);
        if (repositorio.cancelar(id) == 0) {
            throw new IllegalArgumentException("Solo se puede cancelar una cita programada.");
        }
        return cita.fechaHora().toLocalDate();
    }
}
