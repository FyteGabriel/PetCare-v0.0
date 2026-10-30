package com.petcare.configuracion;

import com.petcare.interfaces.CategoriaDAO;
import com.petcare.interfaces.CitaDAO;
import com.petcare.interfaces.ClienteDAO;
import com.petcare.interfaces.MascotaDAO;
import com.petcare.interfaces.ServicioDAO;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Cita;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;
import com.petcare.modelos.Servicio;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;

@Component
@ConditionalOnProperty(
        name = "petcare.datos-ejemplo.enabled",
        havingValue = "true",
        matchIfMissing = true)
public class DatosEjemplo implements ApplicationRunner {
    private final ClienteDAO clientes;
    private final CategoriaDAO categorias;
    private final MascotaDAO mascotas;
    private final ServicioDAO servicios;
    private final CitaDAO citas;
    private boolean cargados;

    public DatosEjemplo(
            ClienteDAO clientes,
            CategoriaDAO categorias,
            MascotaDAO mascotas,
            ServicioDAO servicios,
            CitaDAO citas) {
        this.clientes = clientes;
        this.categorias = categorias;
        this.mascotas = mascotas;
        this.servicios = servicios;
        this.citas = citas;
    }

    public boolean isCargados() {
        return cargados;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (clientes.contar()
                        + categorias.contar()
                        + mascotas.contar()
                        + servicios.contar()
                        + citas.contar()
                > 0) return;
        LocalDate hoy = LocalDate.now(ZoneId.of("America/Lima"));
        var ana =
                cliente(
                        "Ana",
                        "Pérez",
                        "999111222",
                        "ana@example.test",
                        true,
                        true,
                        hoy.minusDays(6));
        var bruno =
                cliente(
                        "Bruno",
                        "Rojas",
                        "999222333",
                        "bruno@example.test",
                        false,
                        true,
                        hoy.minusDays(4));
        var carla =
                cliente(
                        "Carla",
                        "Torres",
                        "999333444",
                        "carla@example.test",
                        true,
                        true,
                        hoy.minusDays(2));
        var diego =
                cliente(
                        "Diego",
                        "López",
                        "999444555",
                        "diego@example.test",
                        false,
                        false,
                        hoy.minusDays(1));
        var elena =
                cliente("Elena", "Mendoza", "987654321", "elena@example.test", false, true, hoy);
        var consulta = categoria("Consultas", "Evaluación veterinaria general");
        var vacuna = categoria("Vacunación", "Prevención y control de vacunas");
        var higiene = categoria("Higiene", "Baño y cuidado básico");
        var prevencion = categoria("Prevención", "Control de parásitos");
        var dental = categoria("Odontología", "Revisión y cuidado de dientes");
        var control =
                servicio(
                        "Consulta general", "Evaluación general de la mascota", "100.00", consulta);
        var inmunizacion = servicio("Vacuna anual", "Control y vacuna anual", "80.00", vacuna);
        var bano = servicio("Baño y limpieza", "Baño básico y limpieza", "60.00", higiene);
        var desparasitacion =
                servicio("Desparasitación", "Control antiparasitario", "50.00", prevencion);
        var revision =
                servicio("Revisión dental", "Evaluación preventiva de dientes", "120.00", dental);
        var luna = mascota("Luna", "Gato", "Mestizo", hoy.minusYears(3), ana, true);
        var max = mascota("Max", "Perro", "Labrador", hoy.minusYears(4), bruno, true);
        var milo = mascota("Milo", "Gato", "Siamés", hoy.minusYears(2), carla, true);
        var kira = mascota("Kira", "Perro", "Mestizo", hoy.minusYears(5), diego, false);
        var coco = mascota("Coco", "Perro", "Mestizo", hoy.minusYears(2), elena, true);

        cita(
                hoy.minusDays(1),
                "11:00",
                "Control preventivo",
                "PROGRAMADA",
                "",
                luna,
                control,
                true,
                "100.00",
                hoy.minusDays(2));
        cita(
                hoy,
                "10:00",
                "Vacunación anual",
                "ATENDIDA",
                "Evaluación completada y vacuna aplicada.",
                max,
                inmunizacion,
                false,
                "80.00",
                hoy);
        cita(
                hoy.minusDays(3),
                "09:00",
                "Cuidado de higiene",
                "ATENDIDA",
                "Limpieza y revisión de piel realizadas.",
                milo,
                bano,
                true,
                "60.00",
                hoy.minusDays(4));
        cita(
                hoy.minusDays(1),
                "15:00",
                "Control antiparasitario",
                "CANCELADA",
                "",
                kira,
                desparasitacion,
                false,
                "50.00",
                hoy.minusDays(2));
        cita(
                hoy.plusDays(2),
                "15:30",
                "Revisión dental inicial",
                "PROGRAMADA",
                "",
                coco,
                revision,
                false,
                "120.00",
                hoy.minusDays(1));
        cargados = true;
    }

    private Cliente cliente(
            String nombre,
            String apellidos,
            String telefono,
            String correo,
            boolean vip,
            boolean activo,
            LocalDate fecha) {
        Cliente c = new Cliente();
        c.setNombre(nombre);
        c.setApellidos(apellidos);
        c.setTelefono(telefono);
        c.setCorreo(correo);
        c.setVip(vip);
        c.setActivo(activo);
        c.setFechaRegistro(fecha);
        return clientes.guardar(c);
    }

    private Categoria categoria(String nombre, String descripcion) {
        Categoria c = new Categoria();
        c.setNombre(nombre);
        c.setDescripcion(descripcion);
        return categorias.guardar(c);
    }

    private Servicio servicio(
            String nombre, String descripcion, String precio, Categoria categoria) {
        Servicio s = new Servicio();
        s.setNombre(nombre);
        s.setDescripcion(descripcion);
        s.setPrecio(new BigDecimal(precio));
        s.setCategoria(categoria);
        return servicios.guardar(s);
    }

    private Mascota mascota(
            String nombre,
            String especie,
            String raza,
            LocalDate nacimiento,
            Cliente cliente,
            boolean activo) {
        Mascota m = new Mascota();
        m.setNombre(nombre);
        m.setEspecie(especie);
        m.setRaza(raza);
        m.setFechaNacimiento(nacimiento);
        m.setCliente(cliente);
        m.setActivo(activo);
        return mascotas.guardar(m);
    }

    private void cita(
            LocalDate fecha,
            String hora,
            String motivo,
            String estado,
            String diagnostico,
            Mascota mascota,
            Servicio servicio,
            boolean vip,
            String precio,
            LocalDate registro) {
        boolean finde =
                fecha.getDayOfWeek() == DayOfWeek.SATURDAY
                        || fecha.getDayOfWeek() == DayOfWeek.SUNDAY;
        BigDecimal descuento =
                vip ? new BigDecimal("15") : finde ? new BigDecimal("10") : BigDecimal.ZERO;
        BigDecimal monto =
                new BigDecimal(precio)
                        .multiply(BigDecimal.ONE.subtract(descuento.movePointLeft(2)))
                        .setScale(2, RoundingMode.HALF_UP);
        Cita c = new Cita();
        c.setFecha(fecha);
        c.setHora(hora);
        c.setMotivo(motivo);
        c.setEstado(estado);
        c.setDiagnostico(diagnostico);
        c.setMascota(mascota);
        c.setServicio(servicio);
        c.setDescuentoPct(descuento);
        c.setMontoFinal(monto);
        c.setFechaRegistro(registro);
        if ("ATENDIDA".equals(estado))
            c.setFechaAtencion(fecha.atTime(java.time.LocalTime.parse(hora)).plusMinutes(30));
        if ("CANCELADA".equals(estado))
            c.setFechaCancelacion(fecha.atTime(java.time.LocalTime.parse(hora)).minusHours(1));
        citas.guardar(c);
    }
}
