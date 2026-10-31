package com.petcare;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(
        properties = {
            "spring.datasource.url=jdbc:mysql://127.0.0.1:3306/petcare_simple_verificacion?connectionTimeZone=America/Lima",
            "petcare.datos-ejemplo.enabled=false"
        })
@AutoConfigureMockMvc
class NavegacionTests {
    @Autowired MockMvc mvc;

    private MockHttpSession acceder(String usuario) throws Exception {
        MockHttpSession anterior = new MockHttpSession();
        var result =
                mvc.perform(
                                post("/login")
                                        .session(anterior)
                                        .param("usuario", usuario)
                                        .param("clave", usuario))
                        .andExpect(
                                redirectedUrl(
                                        "admin".equals(usuario) ? "/dashboard" : "/mi-cuenta"))
                        .andReturn();
        assertTrue(anterior.isInvalid());
        return (MockHttpSession) result.getRequest().getSession(false);
    }

    @Test
    void loginEsLaPrimeraPantalla() throws Exception {
        mvc.perform(get("/")).andExpect(redirectedUrl("/login"));
        mvc.perform(get("/inicio")).andExpect(redirectedUrl("/login"));
        mvc.perform(get("/login")).andExpect(status().isOk()).andExpect(view().name("login"));
    }

    @Test
    void paginasYFormulariosRequierenSesion() throws Exception {
        for (String ruta :
                new String[] {
                    "publicidad",
                    "contacto",
                    "dashboard",
                    "categorias",
                    "servicios",
                    "clientes",
                    "mascotas",
                    "citas",
                    "mi-cuenta"
                }) {
            mvc.perform(get("/" + ruta)).andExpect(redirectedUrl("/login"));
        }
        mvc.perform(post("/clientes/desactivar").param("id", "1"))
                .andExpect(redirectedUrl("/login"));
    }

    @Test
    void administradorAccedeALosModulos() throws Exception {
        MockHttpSession session = acceder("admin");
        assertEquals("ADMIN", session.getAttribute("rol"));
        for (String modulo :
                new String[] {
                    "dashboard", "categorias", "servicios", "clientes", "mascotas", "citas"
                }) {
            mvc.perform(get("/" + modulo).session(session))
                    .andExpect(status().isOk())
                    .andExpect(view().name(modulo));
        }
    }

    @Test
    void clienteVeSuCuentaYNoPuedeAdministrar() throws Exception {
        MockHttpSession session = acceder("cliente");
        assertEquals("CLIENTE", session.getAttribute("rol"));
        mvc.perform(get("/mi-cuenta").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("mi-cuenta"))
                .andExpect(model().attributeExists("mascotas", "citas", "servicios"));
        for (String modulo :
                new String[] {
                    "dashboard", "categorias", "servicios", "clientes", "mascotas", "citas"
                }) {
            mvc.perform(get("/" + modulo).session(session)).andExpect(redirectedUrl("/mi-cuenta"));
        }
        mvc.perform(post("/clientes/desactivar").session(session).param("id", "1"))
                .andExpect(redirectedUrl("/mi-cuenta"));
        mvc.perform(post("/citas/guardar").session(session)).andExpect(redirectedUrl("/mi-cuenta"));
    }

    @Test
    void credencialesIncorrectasNoInicianSesion() throws Exception {
        MockHttpSession session = new MockHttpSession();
        mvc.perform(
                        post("/login")
                                .session(session)
                                .param("usuario", "admin")
                                .param("clave", "cliente"))
                .andExpect(redirectedUrl("/login"))
                .andExpect(flash().attributeExists("error"));
        assertNull(session.getAttribute("rol"));
    }

    @Test
    void cerrarSesionRetiraElAcceso() throws Exception {
        MockHttpSession session = acceder("admin");
        mvc.perform(post("/logout").session(session)).andExpect(redirectedUrl("/login"));
        assertTrue(session.isInvalid());
        mvc.perform(get("/dashboard")).andExpect(redirectedUrl("/login"));
    }

    @Test
    void formulariosDelAdministradorConservanLasValidaciones() throws Exception {
        MockHttpSession session = acceder("admin");
        mvc.perform(post("/clientes/desactivar").session(session))
                .andExpect(redirectedUrl("/clientes"))
                .andExpect(flash().attributeExists("error"));
        mvc.perform(post("/citas/guardar").session(session))
                .andExpect(redirectedUrl("/citas"))
                .andExpect(flash().attributeExists("error"));
    }
}
