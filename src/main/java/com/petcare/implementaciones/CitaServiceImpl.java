package com.petcare.implementaciones;

import com.petcare.interfaces.CatalogoService;
import com.petcare.interfaces.CitaDAO;
import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.MascotaService;
import com.petcare.modelos.Cita;
import com.petcare.modelos.Mascota;
import com.petcare.modelos.Servicio;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CitaServiceImpl implements CitaService {
    private final CitaDAO citaDAO;
    private final MascotaService mascotaService;
    private final CatalogoService catalogoService;
    private static final ZoneId ZONA = ZoneId.of("America/Lima");

    public CitaServiceImpl(
            CitaDAO citaDAO, MascotaService mascotaService, CatalogoService catalogoService) {
        this.citaDAO = citaDAO;
        this.mascotaService = mascotaService;
        this.catalogoService = catalogoService;
    }

    @Override
    public List<Cita> listar() {
        return citaDAO.listar();
    }

    @Override
    public Cita buscar(Long id) {
        return citaDAO.buscar(id);
    }

    @Override
    public long contarEstado(String estado) {
        return citaDAO.contarEstado(estado);
    }

    @Override
    @Transactional
    public Cita guardar(Cita cita) {
        if (cita == null) {
            throw new IllegalArgumentException("No se recibieron datos de la cita.");
        }
        if (cita.getId() != null) {
            throw new IllegalArgumentException("Una cita registrada no se edita libremente.");
        }
        LocalDate hoy = LocalDate.now(ZONA);
        if (cita.getFecha() == null || cita.getFecha().isBefore(hoy)) {
            throw new IllegalArgumentException("Indica una fecha de hoy o posterior.");
        }
        if (cita.getFecha().isAfter(hoy.plusDays(90))) {
            throw new IllegalArgumentException(
                    "La agenda permite reservar hasta 90 días por adelantado.");
        }

        String hora = validarTexto(cita.getHora(), 5, "la hora");
        LocalTime turno;
        try {
            turno = LocalTime.parse(hora);
        } catch (DateTimeParseException error) {
            throw new IllegalArgumentException("La hora debe tener formato HH:mm.");
        }
        if (!hora.matches("[0-9]{2}:[0-9]{2}")) {
            throw new IllegalArgumentException("La hora debe tener formato HH:mm.");
        }
        if (!cita.getFecha().atTime(turno).isAfter(LocalDateTime.now(ZONA))) {
            throw new IllegalArgumentException(
                    "La fecha y hora deben ser posteriores al momento actual.");
        }
        if (turno.isBefore(LocalTime.of(8, 0))
                || !turno.isBefore(LocalTime.of(18, 0))
                || turno.getMinute() % 30 != 0) {
            throw new IllegalArgumentException(
                    "Elige un turno de 30 minutos entre las 08:00 y las 17:30.");
        }

        if (cita.getMascota() == null || cita.getServicio() == null) {
            throw new IllegalArgumentException("Selecciona una mascota y un servicio.");
        }
        Mascota mascota = mascotaService.buscar(cita.getMascota().getId());
        Servicio servicio = catalogoService.buscar(cita.getServicio().getId());
        if (mascota == null
                || servicio == null
                || !mascota.isActivo()
                || !servicio.isActivo()
                || !mascota.getCliente().isActivo()
                || !servicio.getCategoria().isActivo()) {
            throw new IllegalArgumentException(
                    "La mascota, su propietario, el servicio y su categoría deben estar activos.");
        }
        if (citaDAO.horarioOcupado(cita.getFecha(), hora)) {
            throw new IllegalArgumentException("Ya existe una cita agendada en ese horario.");
        }

        BigDecimal descuento = BigDecimal.ZERO;
        DayOfWeek dia = cita.getFecha().getDayOfWeek();
        if (mascota.getCliente().isVip()) {
            descuento = new BigDecimal("15");
        } else if (dia == DayOfWeek.SATURDAY || dia == DayOfWeek.SUNDAY) {
            descuento = new BigDecimal("10");
        }
        BigDecimal factor = BigDecimal.ONE.subtract(descuento.movePointLeft(2));
        BigDecimal monto = servicio.getPrecio().multiply(factor).setScale(2, RoundingMode.HALF_UP);

        cita.setHora(hora);
        cita.setMotivo(validarTexto(cita.getMotivo(), 300, "el motivo"));
        cita.setMascota(mascota);
        cita.setServicio(servicio);
        cita.setEstado("PROGRAMADA");
        cita.setDescuentoPct(descuento);
        cita.setMontoFinal(monto);
        cita.setFechaRegistro(hoy);
        try {
            return citaDAO.guardar(cita);
        } catch (DataIntegrityViolationException error) {
            throw new IllegalArgumentException("Ya existe una cita agendada en ese horario.");
        }
    }

    @Override
    @Transactional
    public void atender(Long id, String diagnostico) {
        String texto = validarTexto(diagnostico, 1000, "el diagnóstico");
        if (texto.length() < 10) {
            throw new IllegalArgumentException(
                    "Describe el diagnóstico con al menos 10 caracteres.");
        }
        Cita cita = citaDAO.buscar(id);
        if (cita == null || !"PROGRAMADA".equals(cita.getEstado())) {
            throw new IllegalArgumentException("La cita no existe o ya fue atendida o cancelada.");
        }
        LocalDateTime ahora = LocalDateTime.now(ZONA);
        if (cita.getFechaHora().isAfter(ahora)) {
            throw new IllegalArgumentException(
                    "No se puede atender una cita antes de su fecha y hora.");
        }
        if (citaDAO.atender(id, texto, ahora) != 1) {
            throw new IllegalArgumentException("La cita ya fue procesada. Actualiza el listado.");
        }
    }

    @Override
    @Transactional
    public void cancelar(Long id) {
        if (id == null || citaDAO.cancelar(id, LocalDateTime.now(ZONA)) != 1) {
            throw new IllegalArgumentException("La cita no existe o ya fue atendida o cancelada.");
        }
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
