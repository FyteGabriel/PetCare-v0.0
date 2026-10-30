package com.petcare.controladores;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class InicioController {

    @GetMapping({"/", "/inicio"})
    public String inicio() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("paginaActiva", "/login");
        return "login";
    }

    @GetMapping("/publicidad")
    public String publicidad(Model model) {
        model.addAttribute("paginaActiva", "/publicidad");
        return "publicidad";
    }

    @GetMapping("/contacto")
    public String contacto(Model model) {
        model.addAttribute("paginaActiva", "/contacto");
        return "contacto";
    }

    @PostMapping("/login")
    public String ingresar(
            @RequestParam String usuario,
            @RequestParam String clave,
            HttpServletRequest request,
            RedirectAttributes redirect) {
        String nombre = usuario.trim();
        String rol;
        if ("admin".equals(nombre) && "admin".equals(clave)) {
            rol = "ADMIN";
        } else if ("cliente".equals(nombre) && "cliente".equals(clave)) {
            rol = "CLIENTE";
        } else {
            redirect.addFlashAttribute("error", "Usuario o contraseña incorrectos.");
            return "redirect:/login";
        }
        request.getSession().invalidate();
        var session = request.getSession(true);
        session.setAttribute("usuario", nombre);
        session.setAttribute("rol", rol);
        redirect.addFlashAttribute("mensaje", "Sesión iniciada.");
        return "ADMIN".equals(rol) ? "redirect:/dashboard" : "redirect:/mi-cuenta";
    }

    @PostMapping("/logout")
    public String salir(HttpServletRequest request) {
        request.getSession().invalidate();
        return "redirect:/login";
    }

    @ExceptionHandler({
        IllegalArgumentException.class,
        DataAccessException.class,
        MissingServletRequestParameterException.class,
        MethodArgumentTypeMismatchException.class
    })
    public String errorFormulario(Exception error, RedirectAttributes redirect) {
        String mensaje = "Revisa los campos del formulario y vuelve a intentarlo.";
        if (error instanceof DataAccessException) {
            mensaje = "No se pudo guardar el registro. Revisa sus datos e intenta nuevamente.";
        } else if (error instanceof IllegalArgumentException
                && !(error instanceof MethodArgumentTypeMismatchException)) {
            mensaje = error.getMessage();
        }
        redirect.addFlashAttribute("error", mensaje);
        return "redirect:/login";
    }
}
