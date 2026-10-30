package com.petcare;

import static org.junit.jupiter.api.Assertions.*;

import com.petcare.interfaces.CatalogoService;
import com.petcare.interfaces.CategoriaService;
import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.ClienteService;
import com.petcare.interfaces.MascotaService;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Cita;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;
import com.petcare.modelos.Servicio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.*;

@SpringBootTest(
        properties = {
            "spring.datasource.url=jdbc:mysql://127.0.0.1:3306/petcare_verificacion?connectionTimeZone=America/Lima",
            "petcare.datos-ejemplo.enabled=false"
        })
class JdbcFlujosTests {
    @Autowired ClienteService clientes;
    @Autowired CategoriaService categorias;
    @Autowired MascotaService mascotas;
    @Autowired CatalogoService servicios;
    @Autowired CitaService citas;
    @Autowired JdbcTemplate jdbc;
    @Autowired com.petcare.interfaces.CitaDAO citaRepository;
    private Mascota mascota;
    private Servicio servicio;

    @BeforeEach
    void preparar() {
        for (String tabla : List.of("citas", "mascotas", "servicios", "clientes", "categorias"))
            jdbc.update("DELETE FROM " + tabla);
        Cliente cliente = new Cliente();
        cliente.setNombre(" Ana ");
        cliente.setApellidos("Prueba");
        cliente.setTelefono("999111222");
        cliente.setCorreo("ana@example.test");
        cliente.setVip(true);
        clientes.guardar(cliente);
        Categoria categoria = new Categoria();
        categoria.setNombre("Consulta");
        categoria.setDescripcion("Control general");
        categorias.guardar(categoria);
        mascota = new Mascota();
        mascota.setFechaNacimiento(
                LocalDate.now(java.time.ZoneId.of("America/Lima")).minusYears(2));
        mascota.setNombre("Luna");
        mascota.setEspecie("Gato");
        mascota.setRaza("Mestizo");
        mascota.setCliente(cliente);
        mascotas.guardar(mascota);
        servicio = new Servicio();
        servicio.setDescripcion("Control general");
        servicio.setNombre("Consulta general");
        servicio.setPrecio(new BigDecimal("50.25"));
        servicio.setCategoria(categoria);
        servicios.guardar(servicio);
    }

    private Cita nueva(String hora) {
        Cita c = new Cita();
        c.setFecha(LocalDate.now(java.time.ZoneId.of("America/Lima")).plusDays(1));
        c.setHora(hora);
        c.setMotivo("Control");
        c.setMascota(mascota);
        c.setServicio(servicio);
        return c;
    }

    private void pasada(Cita cita) {
        cita.setFecha(LocalDate.now(java.time.ZoneId.of("America/Lima")).minusDays(1));
        citaRepository.guardar(cita);
    }

    @Test
    void jdbcRecuperaRelacionesYActualizaSinDuplicar() {
        var lectura = mascotas.buscar(mascota.getId());
        assertEquals("Ana", lectura.getCliente().getNombre());
        assertTrue(lectura.getCliente().isVip());
        assertEquals("Consulta", servicios.buscar(servicio.getId()).getCategoria().getNombre());
        lectura.setNombre("Luna editada");
        mascotas.guardar(lectura);
        assertEquals(1, mascotas.listar().size());
        assertEquals("Luna editada", mascotas.buscar(lectura.getId()).getNombre());
        assertEquals(new BigDecimal("50.25"), servicios.buscar(servicio.getId()).getPrecio());
    }

    @Test
    void desactivarConservaHistorialYRechazaNuevasRelaciones() {
        Cita historica = citas.guardar(nueva("16:00"));
        clientes.desactivar(mascota.getCliente().getId());
        assertFalse(mascotas.buscar(mascota.getId()).getCliente().isActivo());
        assertEquals(0, clientes.contarActivos());
        assertEquals(1, clientes.listar().size());
        assertEquals(historica.getId(), citas.buscar(historica.getId()).getId());
        assertFalse(citas.buscar(historica.getId()).getMascota().getCliente().isActivo());
        assertThrows(IllegalArgumentException.class, () -> mascotas.guardar(mascota));
        categorias.desactivar(servicio.getCategoria().getId());
        assertThrows(IllegalArgumentException.class, () -> servicios.guardar(servicio));
    }

    @Test
    void horarioDuplicadoRevierteTodaLaTransaccion() {
        citas.guardar(nueva("10:00"));
        assertThrows(IllegalArgumentException.class, () -> citas.guardar(nueva("10:00")));
        assertEquals(1, citas.listar().size());
        assertEquals(1, citas.contarEstado("PROGRAMADA"));
        assertEquals(
                1,
                jdbc.queryForObject(
                        "SELECT COUNT(*) FROM citas WHERE horario_reservado IS NOT NULL",
                        Integer.class));
    }

    @Test
    void cambioDeEstadoLiberaHorarioYRechazaTransicionesInvalidas() {
        Cita cita = citas.guardar(nueva("10:00"));
        pasada(cita);
        citas.atender(cita.getId(), "Evaluación general realizada");
        assertEquals("ATENDIDA", citas.buscar(cita.getId()).getEstado());
        assertThrows(IllegalArgumentException.class, () -> citas.cancelar(cita.getId()));
        Cita segunda = citas.guardar(nueva("10:00"));
        citas.cancelar(segunda.getId());
        assertEquals(1, citas.contarEstado("ATENDIDA"));
        assertEquals(1, citas.contarEstado("CANCELADA"));
        assertEquals(0, citas.contarEstado("PROGRAMADA"));
        assertThrows(IllegalArgumentException.class, () -> citas.atender(99999L, "Evaluación"));
    }

    @Test
    void validacionesProtegenServiciosSinPasarPorControladores() {
        servicio.setPrecio(new BigDecimal("0"));
        assertThrows(IllegalArgumentException.class, () -> servicios.guardar(servicio));
        servicio.setPrecio(new BigDecimal("10.001"));
        assertThrows(IllegalArgumentException.class, () -> servicios.guardar(servicio));
        var cliente = clientes.buscar(mascota.getCliente().getId());
        cliente.setCorreo("incorrecto@");
        assertThrows(IllegalArgumentException.class, () -> clientes.guardar(cliente));
        Cita cita = nueva("25:00");
        assertThrows(IllegalArgumentException.class, () -> citas.guardar(cita));
        cita.setHora("09:00");
        cita.setFecha(LocalDate.now(java.time.ZoneId.of("America/Lima")).minusDays(1));
        assertThrows(IllegalArgumentException.class, () -> citas.guardar(cita));
    }

    @Test
    void consultasParametrizadasTratanTextoComoDato() {
        var cliente = clientes.buscar(mascota.getCliente().getId());
        cliente.setNombre("O'Connor <script>alert(1)</script>");
        clientes.guardar(cliente);
        assertEquals(cliente.getNombre(), clientes.buscar(cliente.getId()).getNombre());
        assertEquals(1, clientes.contarActivos());
        assertNull(clientes.buscar(null));
        assertNull(clientes.buscar(99999L));
    }

    @Test
    void citasConservanReferenciasYRechazanEntidadesInactivas() {
        var cita = citas.guardar(nueva("11:00"));
        assertEquals("Ana", citas.buscar(cita.getId()).getMascota().getCliente().getNombre());
        assertEquals(
                "Consulta", citas.buscar(cita.getId()).getServicio().getCategoria().getNombre());
        mascotas.desactivar(mascota.getId());
        assertThrows(IllegalArgumentException.class, () -> citas.guardar(nueva("12:00")));
        assertEquals(1, citas.listar().size());
    }

    @Test
    void solicitudesSimultaneasSoloReservanUnaCita() throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        CountDownLatch inicio = new CountDownLatch(1);
        Callable<Boolean> guardar =
                () -> {
                    inicio.await();
                    try {
                        citas.guardar(nueva("13:00"));
                        return true;
                    } catch (IllegalArgumentException error) {
                        return false;
                    }
                };
        try {
            Future<Boolean> a = pool.submit(guardar), b = pool.submit(guardar);
            inicio.countDown();
            int exitos =
                    (a.get(10, TimeUnit.SECONDS) ? 1 : 0) + (b.get(10, TimeUnit.SECONDS) ? 1 : 0);
            assertEquals(1, exitos);
            assertEquals(1, citas.listar().size());
        } finally {
            pool.shutdownNow();
        }
    }

    @Test
    void descuentoVipNoSeAcumulaConFinDeSemana() {
        servicio.setPrecio(new BigDecimal("100.00"));
        servicios.guardar(servicio);
        Cita cita = nueva("10:00");
        cita.setFecha(
                LocalDate.now(java.time.ZoneId.of("America/Lima"))
                        .plusDays(1)
                        .with(
                                java.time.temporal.TemporalAdjusters.nextOrSame(
                                        java.time.DayOfWeek.SATURDAY)));
        citas.guardar(cita);
        assertEquals(new BigDecimal("15.00"), citas.buscar(cita.getId()).getDescuentoPct());
        assertEquals(new BigDecimal("85.00"), citas.buscar(cita.getId()).getMontoFinal());
    }

    @Test
    void promocionRegularDeFinDeSemanaYDiaLaborable() {
        Cliente cliente = clientes.buscar(mascota.getCliente().getId());
        cliente.setVip(false);
        clientes.guardar(cliente);
        servicio.setPrecio(new BigDecimal("100.00"));
        servicios.guardar(servicio);
        Cita fin = nueva("10:00");
        fin.setFecha(
                LocalDate.now(java.time.ZoneId.of("America/Lima"))
                        .plusDays(1)
                        .with(
                                java.time.temporal.TemporalAdjusters.nextOrSame(
                                        java.time.DayOfWeek.SATURDAY)));
        citas.guardar(fin);
        assertEquals(new BigDecimal("90.00"), citas.buscar(fin.getId()).getMontoFinal());
        Cita laboral = nueva("11:00");
        laboral.setFecha(fin.getFecha().plusDays(2));
        citas.guardar(laboral);
        assertEquals(new BigDecimal("100.00"), citas.buscar(laboral.getId()).getMontoFinal());
    }

    @Test
    void diagnosticoVacioConservaCitaProgramada() {
        Cita cita = citas.guardar(nueva("14:00"));
        assertThrows(IllegalArgumentException.class, () -> citas.atender(cita.getId(), "   "));
        assertEquals("PROGRAMADA", citas.buscar(cita.getId()).getEstado());
        pasada(cita);
        citas.atender(cita.getId(), "Control completado");
        assertEquals("Control completado", citas.buscar(cita.getId()).getDiagnostico());
    }

    @Test
    void horaPasadaDelDiaActualSeRechaza() {
        Cita cita = nueva("00:00");
        cita.setFecha(LocalDate.now(java.time.ZoneId.of("America/Lima")));
        assertThrows(IllegalArgumentException.class, () -> citas.guardar(cita));
    }

    @Test
    void noSeReescribeUnaCitaRegistradaNiSeAceptanRelacionesVacias() {
        Cita cita = citas.guardar(nueva("15:00"));
        cita.setMotivo("Intento de edición libre");
        assertThrows(IllegalArgumentException.class, () -> citas.guardar(cita));
        assertEquals("Control", citas.buscar(cita.getId()).getMotivo());
        Cita sinMascota = nueva("15:30");
        sinMascota.setMascota(null);
        assertThrows(IllegalArgumentException.class, () -> citas.guardar(sinMascota));
        assertEquals(1, citas.listar().size());
    }

    @Test
    void agendaRespetaTurnosDeMediaHoraYLimiteDeNoventaDias() {
        for (String hora : List.of("07:30", "10:15", "18:00"))
            assertThrows(IllegalArgumentException.class, () -> citas.guardar(nueva(hora)));
        Cita lejana = nueva("10:00");
        lejana.setFecha(LocalDate.now(java.time.ZoneId.of("America/Lima")).plusDays(91));
        assertThrows(IllegalArgumentException.class, () -> citas.guardar(lejana));
        citas.guardar(nueva("08:00"));
        citas.guardar(nueva("17:30"));
        assertEquals(2, citas.listar().size());
    }

    @Test
    void propietarioOCategoriaInactivosImpidenReservarAunqueMascotaYServicioSiganActivos() {
        clientes.desactivar(mascota.getCliente().getId());
        assertThrows(IllegalArgumentException.class, () -> citas.guardar(nueva("10:00")));
        assertTrue(mascotas.buscar(mascota.getId()).isActivo());
        assertTrue(servicios.buscar(servicio.getId()).isActivo());
    }

    @Test
    void categoriaInactivaImpideReservarServiciosDeEsaCategoria() {
        categorias.desactivar(servicio.getCategoria().getId());
        assertThrows(IllegalArgumentException.class, () -> citas.guardar(nueva("10:00")));
        assertEquals(0, citas.listar().size());
    }

    @Test
    void atencionNoSeAdelantaYExigeDiagnosticoDescriptivo() {
        Cita cita = citas.guardar(nueva("10:00"));
        assertThrows(
                IllegalArgumentException.class,
                () -> citas.atender(cita.getId(), "Evaluación veterinaria realizada"));
        pasada(cita);
        assertThrows(IllegalArgumentException.class, () -> citas.atender(cita.getId(), "ok"));
        citas.atender(cita.getId(), "Revisión general sin observaciones");
        var guardada = citas.buscar(cita.getId());
        assertNotNull(guardada.getFechaAtencion());
        assertEquals(
                LocalDate.now(java.time.ZoneId.of("America/Lima")),
                guardada.getFechaAtencion().toLocalDate());
        assertNull(guardada.getFechaCancelacion());
    }

    @Test
    void clientesRechazanCorreoDuplicadoYCelularInvalido() {
        Cliente copia = new Cliente();
        copia.setNombre("Otro");
        copia.setApellidos("Cliente");
        copia.setCorreo(" ANA@EXAMPLE.TEST ");
        copia.setTelefono("987654321");
        assertThrows(IllegalArgumentException.class, () -> clientes.guardar(copia));
        copia.setCorreo("otro@example.test");
        copia.setTelefono("123");
        assertThrows(IllegalArgumentException.class, () -> clientes.guardar(copia));
        copia.setTelefono("987654321");
        clientes.guardar(copia);
        assertEquals("otro@example.test", copia.getCorreo());
    }

    @Test
    void graficasUsanDiaDeAtencionYCancelacionReal() {
        Cita atendida = citas.guardar(nueva("10:00"));
        pasada(atendida);
        citas.atender(atendida.getId(), "Control general realizado");
        Cita cancelada = citas.guardar(nueva("11:00"));
        citas.cancelar(cancelada.getId());
        var controller = new com.petcare.controladores.DashboardController(clientes, citas);
        var model = new org.springframework.ui.ExtendedModelMap();
        controller.dashboard(14, model);
        assertEquals(1L, model.get("atendidasHoy"));
        assertEquals(1L, model.get("canceladasHoy"));
        assertEquals(new BigDecimal("42.71"), model.get("ingresosHoy"));
        @SuppressWarnings("unchecked")
        var serie = (List<java.util.Map<String, Object>>) model.get("serie");
        assertEquals(14, serie.size());
        assertEquals(1L, serie.get(13).get("atendidas"));
        assertEquals(1L, serie.get(13).get("canceladas"));
        assertNotNull(citas.buscar(cancelada.getId()).getFechaCancelacion());
        assertThrows(IllegalArgumentException.class, () -> controller.dashboard(365, model));
    }
}
