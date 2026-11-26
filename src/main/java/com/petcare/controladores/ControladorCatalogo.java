package com.petcare.controladores;

import com.petcare.servicios.ServicioConsulta;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

abstract class ControladorCatalogo {
    private final String vista;
    private final ServicioConsulta<?, ?> consultas;

    protected ControladorCatalogo(String vista, ServicioConsulta<?, ?> consultas) {
        this.vista = vista;
        this.consultas = consultas;
    }

    @GetMapping
    public String pantalla(@RequestParam(required = false) Long editar, Model model) {
        model.addAttribute("registros", consultas.listar());
        if (editar != null) model.addAttribute("registro", consultas.buscar(editar));
        cargarOpciones(model);
        return vista;
    }

    protected void cargarOpciones(Model model) {}

    protected String confirmar(RedirectAttributes redirect, String mensaje) {
        redirect.addFlashAttribute("mensaje", mensaje);
        return "redirect:/" + vista;
    }

    @ExceptionHandler({IllegalArgumentException.class, DataIntegrityViolationException.class})
    public String error(RuntimeException error, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", error instanceof IllegalArgumentException
                ? error.getMessage() : "El registro relacionado ya no está disponible.");
        return "redirect:/" + vista;
    }
}
