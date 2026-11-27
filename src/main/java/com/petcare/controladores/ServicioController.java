package com.petcare.controladores;

import com.petcare.interfaces.ServicioService;
import com.petcare.interfaces.CategoriaService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/servicios")
public class ServicioController {
    private final ServicioService servicioService;
    private final CategoriaService categorias;

    public ServicioController(ServicioService servicioService, CategoriaService categorias) {
        this.servicioService = servicioService;
        this.categorias = categorias;
    }

    @GetMapping
    public String pantalla(@RequestParam(required = false) Long editar, Model model) {
        model.addAttribute("registros", servicioService.listar());
        if (editar != null) model.addAttribute("registro", servicioService.buscar(editar));
        model.addAttribute("categorias", categorias.listar());
        return "servicios";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre, @RequestParam BigDecimal precio, @RequestParam long categoriaId,
                          RedirectAttributes redirect) {
        servicioService.registrar(nombre, precio, categoriaId);
        redirect.addFlashAttribute("mensaje", "Servicio registrado.");
        return "redirect:/servicios";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam long id, @RequestParam String nombre, @RequestParam BigDecimal precio, @RequestParam long categoriaId,
                             RedirectAttributes redirect) {
        servicioService.actualizar(id, nombre, precio, categoriaId);
        redirect.addFlashAttribute("mensaje", "Servicio actualizado.");
        return "redirect:/servicios";
    }

    @PostMapping("/desactivar")
    public String desactivar(@RequestParam long id, RedirectAttributes redirect) {
        servicioService.desactivar(id);
        redirect.addFlashAttribute("mensaje", "Servicio desactivado.");
        return "redirect:/servicios";
    }

    @PostMapping("/reactivar")
    public String reactivar(@RequestParam long id,
                            RedirectAttributes redirect) {

        servicioService.reactivar(id);

        redirect.addFlashAttribute(
                "mensaje",
                "Servicio reactivado correctamente."
        );

        return "redirect:/servicios";
    }

    @ExceptionHandler({IllegalArgumentException.class, DataIntegrityViolationException.class})
    public String error(RuntimeException error, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", error instanceof IllegalArgumentException
                ? error.getMessage() : "El registro relacionado ya no está disponible.");
        return "redirect:/servicios";
    }
}
