package com.petcare.controladores;

import com.petcare.interfaces.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaService categorias;

    public CategoriaController(CategoriaService categorias) { this.categorias = categorias; }

    @GetMapping
    public String pantalla(@RequestParam(required = false) Long editar, Model model) {
        model.addAttribute("registros", categorias.listar());
        if (editar != null) model.addAttribute("registro", categorias.buscar(editar));
        return "categorias";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre, RedirectAttributes redirect) {
        categorias.registrar(nombre);
        redirect.addFlashAttribute("mensaje", "Categoría registrada.");
        return "redirect:/categorias";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam long id, @RequestParam String nombre, RedirectAttributes redirect) {
        categorias.actualizar(id, nombre);
        redirect.addFlashAttribute("mensaje", "Categoría actualizada.");
        return "redirect:/categorias";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam long id, RedirectAttributes redirect) {
        categorias.eliminar(id);
        redirect.addFlashAttribute("mensaje", "Categoría eliminada.");
        return "redirect:/categorias";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String error(IllegalArgumentException e, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", e.getMessage());
        return "redirect:/categorias";
    }
}
