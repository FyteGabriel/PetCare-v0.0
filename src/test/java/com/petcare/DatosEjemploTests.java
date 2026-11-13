package com.petcare;

import com.petcare.configuracion.DatosEjemplo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.DefaultApplicationArguments;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:mysql://${PETCARE_DB_HOST:127.0.0.1}:${PETCARE_DB_PORT:3306}/petcare_agenda_pruebas",
        "petcare.datos-ejemplo.enabled=false"
})
class DatosEjemploTests {
    @Autowired JdbcTemplate jdbc;

    @Test
    @Transactional
    void laCargaEsCompletaYNoSeRepite() {
        for (String tabla : new String[]{"citas", "mascotas", "servicios", "clientes", "categorias"}) {
            jdbc.update("DELETE FROM " + tabla);
        }
        var datos = new DatosEjemplo(jdbc);
        var argumentos = new DefaultApplicationArguments();
        datos.run(argumentos);
        datos.run(argumentos);

        for (String tabla : new String[]{"mascotas", "servicios", "clientes", "categorias"}) {
            assertEquals(5L, jdbc.queryForObject("SELECT COUNT(*) FROM " + tabla, Long.class));
        }
        assertTrue(jdbc.queryForObject("SELECT COUNT(*) FROM citas", Long.class) >= 5);
        assertEquals(3L, jdbc.queryForObject("SELECT COUNT(DISTINCT estado) FROM citas", Long.class));
    }
}
