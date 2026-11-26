package com.petcare;

import com.petcare.interfaces.CategoriaService;
import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.ClienteService;
import com.petcare.interfaces.MascotaService;
import com.petcare.interfaces.ServicioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:mysql://${PETCARE_DB_HOST:127.0.0.1}:${PETCARE_DB_PORT:3306}/petcare_agenda_pruebas",
        "petcare.datos-ejemplo.enabled=false"
})
@AutoConfigureMockMvc
class JdbcFlujosTests {
    @Autowired MockMvc mvc;
    @Autowired ClienteService clientes;
    @Autowired CategoriaService categorias;
    @Autowired MascotaService mascotas;
    @Autowired ServicioService servicios;
    @Autowired CitaService citas;
    @Autowired JdbcTemplate jdbc;

    private long luna;
    private long max;
    private long consulta;
    private long vacuna;
    private LocalDateTime turno;

    @BeforeEach
    void preparar() {
        for (String tabla : new String[]{"citas", "mascotas", "servicios", "clientes", "categorias"}) {
            jdbc.update("DELETE FROM " + tabla);
        }
        clientes.registrar("Ana", true);
        clientes.registrar("Bruno", false);
        categorias.registrar("General");
        long categoria = categorias.listar().get(0).getId();
        mascotas.registrar("Luna", clientes.listar().get(0).getId());
        mascotas.registrar("Max", clientes.listar().get(1).getId());
        luna = mascotas.listar().get(0).getId();
        max = mascotas.listar().get(1).getId();
        servicios.registrar("Consulta", new BigDecimal("100.00"), categoria);
        servicios.registrar("Vacunación", new BigDecimal("80.00"), categoria);
        consulta = servicios.listar().get(0).getId();
        vacuna = servicios.listar().get(1).getId();
        turno = LocalDate.now(ZoneId.of("America/Lima")).with(TemporalAdjusters.next(DayOfWeek.SATURDAY)).atTime(10, 30);
    }

    @Test
    void cancelarDesdeAtencionDevuelveElMismoTurnoAlPanel() throws Exception {
        var sesion = new MockHttpSession();
        sesion.setAttribute("usuario", "admin");
        var horario = turno.plusWeeks(1);
        String panel = "/citas?fecha=" + horario.toLocalDate();
        citas.agendar(luna, consulta, horario);
        mvc.perform(get(panel).session(sesion))
                .andExpect(model().attribute("horarios", not(hasItem(horario))));
        mvc.perform(post("/atencion/cancelar").session(sesion)
                        .param("id", citaDe(luna).getId().toString()))
                .andExpect(redirectedUrl(panel));
        mvc.perform(get(panel).session(sesion)).andExpect(model().attribute("horarios", hasItem(horario)));
        mvc.perform(get("/citas").session(sesion)).andExpect(model().attribute("horarios", hasItem(horario)));
        citas.agendar(max, vacuna, horario);
        mvc.perform(get(panel).session(sesion)).andExpect(model().attribute("horarios", not(hasItem(horario))));
    }

    @Test
    void rn1AplicaElDescuentoSoloAlPropietarioVip() {
        assertEquals(new BigDecimal("85.00"), citas.agendar(luna, consulta, turno));
        assertEquals(new BigDecimal("100.00"), citas.agendar(max, consulta, turno.plusMinutes(30)));
        assertEquals(new BigDecimal("85.00"), citaDe(luna).getMontoFinal());
        assertEquals(new BigDecimal("100.00"), citaDe(max).getMontoFinal());
    }

    @Test
    void validaBloquesYLiberaSoloAlCancelar() {
        assertThrows(IllegalArgumentException.class, () -> citas.agendar(luna, consulta, turno.minusMinutes(15)));
        assertThrows(IllegalArgumentException.class, () -> citas.agendar(luna, consulta, turno.plusSeconds(1)));
        assertThrows(IllegalArgumentException.class, () -> citas.agendar(luna, consulta, turno.minusWeeks(2)));
        citas.agendar(luna, consulta, turno);
        assertThrows(IllegalArgumentException.class, () -> citas.agendar(max, vacuna, turno));
        citas.cancelar(citaDe(luna).getId());
        citas.agendar(max, vacuna, turno);
        citas.atender(citaDe(max).getId(), "Control normal.");
        assertThrows(IllegalArgumentException.class, () -> citas.agendar(luna, vacuna, turno));
    }

    @Test
    void rechazaLaMismaCombinacionHastaCerrarLaPendiente() {
        citas.agendar(luna, vacuna, turno);
        citas.agendar(luna, consulta, turno.plusMinutes(30));
        assertThrows(IllegalArgumentException.class, () -> citas.agendar(luna, vacuna, turno.plusHours(1)));
        var pendiente = citas.listar().stream().filter(cita -> cita.getServicio().getId() == vacuna).findFirst().orElseThrow();
        citas.cancelar(pendiente.getId());
        citas.agendar(luna, vacuna, turno.plusHours(1));
    }

    @Test
    void desactivaSoloTrasResolverLasCitasYConservaElHistorial() {
        citas.agendar(luna, vacuna, turno);
        assertThrows(IllegalArgumentException.class, () -> mascotas.desactivar(luna));
        assertTrue(mascotas.buscar(luna).isActivo());
        citas.cancelar(citaDe(luna).getId());
        mascotas.desactivar(luna);
        assertFalse(mascotas.buscar(luna).isActivo());
        assertEquals("CANCELADA", citaDe(luna).getEstado());
        assertThrows(IllegalArgumentException.class, () -> citas.agendar(luna, consulta, turno.plusHours(1)));
    }

    @Test
    void conservaEstadoYDiagnosticoDeUnaCitaCerrada() {
        citas.agendar(luna, consulta, turno);
        long id = citaDe(luna).getId();
        assertThrows(IllegalArgumentException.class, () -> citas.atender(id, " "));
        citas.atender(id, "Control normal.");
        assertThrows(IllegalArgumentException.class, () -> citas.cancelar(id));
        assertThrows(IllegalArgumentException.class, () -> citas.atender(id, "Otro diagnóstico"));
        assertEquals("ATENDIDA", citas.buscar(id).getEstado());
        assertEquals("Control normal.", citas.buscar(id).getDiagnostico());
        citas.agendar(max, consulta, turno.plusMinutes(30));
        long otra = citaDe(max).getId();
        citas.cancelar(otra);
        assertThrows(IllegalArgumentException.class, () -> citas.atender(otra, "Control normal."));
        assertEquals("CANCELADA", citas.buscar(otra).getEstado());
    }

    @Test
    void protegeClientesYConservaElHistorialAlDesactivarCategorias() {
        assertThrows(IllegalArgumentException.class, () -> clientes.eliminar(mascotas.buscar(luna).getCliente().getId()));
        long usada = servicios.buscar(consulta).getCategoria().getId();
        citas.agendar(luna, consulta, turno);
        categorias.eliminar(usada);
        assertFalse(categorias.buscar(usada).isActiva());
        assertTrue(citas.listar().stream().anyMatch(c -> c.getServicio().getId() == consulta));
        assertThrows(IllegalArgumentException.class, () -> citas.agendar(max, consulta, turno.plusMinutes(30)));
        assertThrows(IllegalArgumentException.class, () -> servicios.registrar("Nuevo", BigDecimal.TEN, usada));
        clientes.registrar("Sin mascota", false);
        long cliente = clientes.listar().get(2).getId();
        clientes.eliminar(cliente);
        assertNull(clientes.buscar(cliente));
        categorias.registrar("Sin servicio");
        long categoria = categorias.listar().get(1).getId();
        categorias.eliminar(categoria);
        assertFalse(categorias.buscar(categoria).isActiva());
    }

    @Test
    void noDuplicaElTurnoConSolicitudesSimultaneas() throws Exception {
        assertEquals(1, reservasSimultaneas(max, turno));
    }

    @Test
    void noDuplicaLaReservaPendienteConSolicitudesSimultaneas() throws Exception {
        assertEquals(1, reservasSimultaneas(luna, turno.plusMinutes(30)));
    }

    @Test
    void rn2RecargaUrgenciasAntesDeAplicarUnDescuento() {
        long urgente = servicioEn("Urgencias", "Atención inmediata", "100.00");
        assertEquals(new BigDecimal("102.00"), citas.agendar(luna, urgente, turno));
        assertEquals(new BigDecimal("120.00"), citas.agendar(max, urgente, turno.plusMinutes(30)));
        citas.atender(citaDe(max).getId(), "Atención.");
        assertEquals(new BigDecimal("120.00"), citas.agendar(max, urgente, turno.plusHours(1)));
    }

    @Test
    void laTarifaRegularSeConservaConVariasMascotasYAtenciones() {
        mascotas.registrar("Nube", mascotas.buscar(max).getCliente().getId());
        long control = servicioEn("Control", "Revisión", "40.00");
        for (int i = 0; i < 5; i++) {
            assertEquals(new BigDecimal("100.00"), citas.agendar(max, consulta, turno.plusHours(i)));
            citas.atender(citaDe(max).getId(), "Atención registrada.");
        }
        assertEquals(new BigDecimal("40.00"), citas.agendar(max, control, turno.plusDays(1)));
    }

    @Test
    void sustituyeElMinimoYCupoAnterioresSinRestringirNombres() {
        long categoria = servicios.buscar(consulta).getCategoria().getId();
        servicios.registrar("Consulta", new BigDecimal("5.00"), categoria);
        servicios.registrar("Control", new BigDecimal("5.00"), categoria);
        citas.agendar(luna, consulta, turno);
        citas.agendar(luna, vacuna, turno.plusMinutes(30));
        long tercero = servicios.listar().get(2).getId();
        assertEquals(new BigDecimal("4.25"), citas.agendar(luna, tercero, turno.plusHours(1)));
    }

    @Test
    void elRecargoNoDesbordaLaColumnaDelMonto() {
        long urgente = servicioEn("Urgencias", "Atención", "9999999999.99");
        assertThrows(IllegalArgumentException.class, () -> citas.agendar(max, urgente, turno));
        assertTrue(citas.listar().isEmpty());
    }

    private long servicioEn(String categoria, String nombre, String precio) {
        categorias.registrar(categoria);
        long categoriaId = categorias.listar().get(categorias.listar().size() - 1).getId();
        servicios.registrar(nombre, new BigDecimal(precio), categoriaId);
        return servicios.listar().get(servicios.listar().size() - 1).getId();
    }

    private int reservasSimultaneas(long segundaMascota, LocalDateTime segundoTurno) throws Exception {
        var inicio = new CountDownLatch(1);
        var hilos = Executors.newFixedThreadPool(2);
        try {
            var primera = hilos.submit(() -> reservar(inicio, luna, turno));
            var segunda = hilos.submit(() -> reservar(inicio, segundaMascota, segundoTurno));
            inicio.countDown();
            int aceptadas = primera.get(10, TimeUnit.SECONDS) + segunda.get(10, TimeUnit.SECONDS);
            assertEquals(aceptadas, citas.listar().size());
            return aceptadas;
        } finally {
            hilos.shutdownNow();
        }
    }

    private int reservar(CountDownLatch inicio, long mascota, LocalDateTime fechaHora) throws InterruptedException {
        inicio.await();
        try {
            citas.agendar(mascota, consulta, fechaHora);
            return 1;
        } catch (IllegalArgumentException error) {
            return 0;
        }
    }

    private com.petcare.modelos.Cita citaDe(long mascotaId) {
        return citas.listar().stream().filter(cita -> cita.getMascota().getId() == mascotaId).findFirst().orElseThrow();
    }
}
