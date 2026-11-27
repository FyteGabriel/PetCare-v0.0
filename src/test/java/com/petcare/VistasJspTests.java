package com.petcare;

import com.petcare.configuracion.DatosEjemplo;
import com.petcare.interfaces.CitaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.DefaultApplicationArguments;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.jdbc.core.JdbcTemplate;

import java.net.CookieManager;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = {
                "spring.datasource.url=jdbc:mysql://${PETCARE_DB_HOST:127.0.0.1}:${PETCARE_DB_PORT:3306}/petcare_agenda_pruebas",
                "petcare.datos-ejemplo.enabled=false"
        }
)
class VistasJspTests {
    @LocalServerPort
    int puerto;

    @Autowired
    JdbcTemplate jdbc;

    @Autowired
    CitaService citas;

    @Test
    void todasLasVistasJspCompilanYRenderizanCorrectamente() throws Exception {
        for (String tabla : new String[]{"citas", "mascotas", "servicios", "clientes", "categorias"}) {
            jdbc.update("DELETE FROM " + tabla);
        }
        new DatosEjemplo(jdbc).run(new DefaultApplicationArguments());
        long citaId = citas.listar().get(0).id();

        var cliente = HttpClient.newBuilder()
                .cookieHandler(new CookieManager())
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
        String base = "http://127.0.0.1:" + puerto;

        var login = cliente.send(
                HttpRequest.newBuilder(URI.create(base + "/login"))
                        .header("Content-Type", "application/x-www-form-urlencoded")
                        .POST(HttpRequest.BodyPublishers.ofString("usuario=admin&clave=admin"))
                        .build(),
                HttpResponse.BodyHandlers.ofString());
        assertEquals(200, login.statusCode());
        assertTrue(login.body().contains("Resumen de hoy"));

        for (String ruta : new String[]{
                "/login", "/publicidad", "/contacto", "/dashboard", "/dashboard?tablas=true",
                "/categorias", "/servicios", "/clientes", "/mascotas", "/citas", "/atencion", "/atencion?editar=" + citaId
        }) {
            var respuesta = cliente.send(
                    HttpRequest.newBuilder(URI.create(base + ruta)).GET().build(),
                    HttpResponse.BodyHandlers.ofString());
            assertEquals(200, respuesta.statusCode(), "Error HTTP en " + ruta);
            assertFalse(respuesta.body().contains("Whitelabel Error Page"), "Error JSP en " + ruta);
            if ("/dashboard".equals(ruta)) {
                assertTrue(respuesta.body().contains("<polyline"));
                assertTrue(respuesta.body().contains("Categorías"));
            }
            if ("/publicidad".equals(ruta)) {
                assertFalse(respuesta.body().contains("Servicios de la veterinaria"));
            }
            if ("/contacto".equals(ruta)) {
                assertFalse(respuesta.body().contains("El mensaje no se envió"));
            }
        }
    }
}
