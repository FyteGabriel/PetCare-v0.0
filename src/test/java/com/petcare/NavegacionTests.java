package com.petcare;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:mysql://${PETCARE_DB_HOST:127.0.0.1}:${PETCARE_DB_PORT:3306}/petcare_agenda_pruebas",
        "petcare.datos-ejemplo.enabled=false"
})
@AutoConfigureMockMvc
class NavegacionTests {
    @Autowired MockMvc mvc;

    @Test
    void visitanteConsultaPaginasPublicasPeroNoPuedeAdministrar() throws Exception {
        mvc.perform(get("/")).andExpect(redirectedUrl("/login"));
        for (String ruta : new String[]{"login", "publicidad", "contacto"}) {
            mvc.perform(get("/" + ruta)).andExpect(status().isOk()).andExpect(view().name(ruta));
        }
        for (String ruta : new String[]{"dashboard", "categorias", "servicios", "clientes", "mascotas", "citas", "atencion"}) {
            mvc.perform(get("/" + ruta)).andExpect(redirectedUrl("/login"));
        }
        mvc.perform(post("/clientes/guardar").param("nombre", "Sin sesión"))
                .andExpect(redirectedUrl("/login"));
    }

    @Test
    void elPersonalEntraAlDashboardYPuedeCerrarSesion() throws Exception {
        mvc.perform(post("/login").param("usuario", "admin").param("clave", "incorrecta"))
                .andExpect(redirectedUrl("/login")).andExpect(flash().attributeExists("error"));
        var respuesta = mvc.perform(post("/login").param("usuario", "admin").param("clave", "admin"))
                .andExpect(redirectedUrl("/dashboard")).andReturn();
        var sesion = (MockHttpSession) respuesta.getRequest().getSession(false);
        for (String ruta : new String[]{"dashboard", "categorias", "servicios", "clientes", "mascotas", "citas", "atencion"}) {
            mvc.perform(get("/" + ruta).session(sesion)).andExpect(status().isOk()).andExpect(view().name(ruta));
        }
        mvc.perform(post("/logout").session(sesion)).andExpect(redirectedUrl("/login"));
        mvc.perform(get("/dashboard")).andExpect(redirectedUrl("/login"));
    }
}
