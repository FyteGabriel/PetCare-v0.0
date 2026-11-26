package com.petcare.controladores;

import com.petcare.interfaces.CatalogoService;
import com.petcare.interfaces.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/servicios")
public class ServicioController {
    private final CatalogoService catalogo;
    private final CategoriaService categorias;

    public ServicioController(CatalogoService catalogo, CategoriaService categorias) {
        this.catalogo = catalogo;
        this.categorias = categorias;
    }

    @GetMapping
    public String pantalla(@RequestParam(required = false) Long editar, Model model) {
        model.addAttribute("registros", catalogo.listar());
        model.addAttribute("categorias", categorias.listar());
        if (editar != null) model.addAttribute("registro", catalogo.buscar(editar));
        return "servicios";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre, @RequestParam BigDecimal precio,
                          @RequestParam long categoriaId, RedirectAttributes redirect) {
        catalogo.registrar(nombre, precio, categoriaId);
        redirect.addFlashAttribute("mensaje", "Servicio registrado.");
        return "redirect:/servicios";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam long id, @RequestParam String nombre, @RequestParam BigDecimal precio,
                             @RequestParam long categoriaId, RedirectAttributes redirect) {
        catalogo.actualizar(id, nombre, precio, categoriaId);
        redirect.addFlashAttribute("mensaje", "Servicio actualizado.");
        return "redirect:/servicios";
    }

    @PostMapping("/desactivar")
    public String desactivar(@RequestParam long id, RedirectAttributes redirect) {
        catalogo.desactivar(id);
        redirect.addFlashAttribute("mensaje", "Servicio desactivado.");
        return "redirect:/servicios";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String error(IllegalArgumentException e, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", e.getMessage());
        return "redirect:/servicios";
    }
}
