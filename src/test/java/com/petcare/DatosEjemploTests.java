package com.petcare;

import static org.junit.jupiter.api.Assertions.*;

import com.petcare.configuracion.DatosEjemplo;
import com.petcare.controladores.DashboardController;
import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.ClienteService;
import com.petcare.modelos.Cliente;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.ExtendedModelMap;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@SpringBootTest(
        properties = {
            "spring.datasource.url=jdbc:mysql://${PETCARE_DB_HOST:127.0.0.1}:${PETCARE_DB_PORT:3306}/petcare_simple_verificacion?connectionTimeZone=America/Lima",
            "petcare.datos-ejemplo.enabled=true"
        })
class DatosEjemploTests {
    @Autowired JdbcTemplate jdbc;
    @Autowired DatosEjemplo ejemplos;
    @Autowired DashboardController dashboard;
    @Autowired ClienteService clientes;
    @Autowired CitaService citas;

    @org.junit.jupiter.api.BeforeEach
    void prepararEjemplos() {
        for (String tabla : List.of("citas", "mascotas", "servicios", "clientes", "categorias")) {
            jdbc.update("DELETE FROM " + tabla);
        }
        ejemplos.run(null);
    }

    @Test
    void ejemplosSeCarganUnaSolaVezYConservanRelaciones() {
        ejemplos.run(null);
        for (String tabla : List.of("clientes", "mascotas", "categorias", "servicios", "citas"))
            assertEquals(5, jdbc.queryForObject("SELECT COUNT(*) FROM " + tabla, Integer.class));
        assertEquals(2, citas.contarEstado("PROGRAMADA"));
        assertEquals(2, citas.contarEstado("ATENDIDA"));
        assertEquals(1, citas.contarEstado("CANCELADA"));
        assertEquals(
                2,
                jdbc.queryForObject(
                        "SELECT COUNT(*) FROM citas WHERE horario_reservado IS NOT NULL",
                        Integer.class));
        assertTrue(
                citas.listar().stream()
                        .allMatch(
                                c ->
                                        c.getMascota().getCliente() != null
                                                && c.getServicio().getCategoria() != null));
        var futura =
                citas.listar().stream()
                        .filter(c -> "PROGRAMADA".equals(c.getEstado()))
                        .findFirst()
                        .orElseThrow();
        assertEquals(new BigDecimal("85.00"), futura.getMontoFinal());
    }

    @Test
    void graficosRecibenValoresYFechasRealesDeLosEjemplos() {
        ExtendedModelMap model = new ExtendedModelMap();
        assertEquals("dashboard", dashboard.dashboard(7, model));
        assertEquals(4L, model.get("clientesActivos"));
        @SuppressWarnings("unchecked")
        var graficos = (Map<String, String>) model.get("graficos");
        assertEquals(
                List.of("registradas", "atendidas", "canceladas", "ingresos", "programadas"),
                List.copyOf(graficos.keySet()));
        assertEquals(1L, model.get("atendidasHoy"));
        assertEquals(0L, model.get("programadasHoy"));
        assertTrue(((BigDecimal) model.get("ingresosHoy")).signum() > 0);
        @SuppressWarnings("unchecked")
        var serie = (List<Map<String, Object>>) model.get("serie");
        assertEquals(7, serie.size());
        assertEquals(4L, serie.stream().mapToLong(d -> (Long) d.get("registradas")).sum());
        assertEquals(1L, serie.stream().mapToLong(d -> (Long) d.get("programadas")).sum());
        assertEquals(2L, serie.stream().mapToLong(d -> (Long) d.get("atendidas")).sum());
        assertEquals(1L, serie.stream().mapToLong(d -> (Long) d.get("canceladas")).sum());
    }

    @Test
    @Transactional
    void identidadesGeneradasPermitenAgregarDatosSinColisiones() {
        Cliente c = new Cliente();
        c.setNombre("Prueba nueva");
        c.setCorreo("nuevo@example.test");
        c.setTelefono("999555666");
        clientes.guardar(c);
        assertTrue(c.getId() > 5);
        assertEquals(6, clientes.listar().size());
    }

    @Test
    void modeloSoloCreaLasCincoTablasDelDocumento() {
        var tablas =
                jdbc.queryForList(
                        "SELECT UPPER(TABLE_NAME) FROM INFORMATION_SCHEMA.TABLES WHERE"
                                + " TABLE_SCHEMA=DATABASE() AND TABLE_TYPE='BASE TABLE' ORDER BY"
                                + " TABLE_NAME",
                        String.class);
        assertEquals(List.of("CATEGORIAS", "CITAS", "CLIENTES", "MASCOTAS", "SERVICIOS"), tablas);
        assertTrue(ejemplos.isCargados());
    }
}
