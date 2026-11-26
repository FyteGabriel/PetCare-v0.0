package com.petcare.controladores;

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

@Controller
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String pantalla(@RequestParam(required = false) Long editar, Model model) {
        model.addAttribute("registros", categoriaService.listar());
        if (editar != null) model.addAttribute("registro", categoriaService.buscar(editar));
        return "categorias";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre,
                          RedirectAttributes redirect) {
        categoriaService.registrar(nombre);
        redirect.addFlashAttribute("mensaje", "Categoría registrada.");
        return "redirect:/categorias";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam long id, @RequestParam String nombre,
                             RedirectAttributes redirect) {
        categoriaService.actualizar(id, nombre);
        redirect.addFlashAttribute("mensaje", "Categoría actualizada.");
        return "redirect:/categorias";
    }

    @PostMapping({"/desactivar", "/eliminar"})
    public String eliminar(@RequestParam long id, RedirectAttributes redirect) {
        categoriaService.eliminar(id);
        redirect.addFlashAttribute("mensaje", "Categoría desactivada.");
        return "redirect:/categorias";
    }

    @ExceptionHandler({IllegalArgumentException.class, DataIntegrityViolationException.class})
    public String error(RuntimeException error, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", error instanceof IllegalArgumentException
                ? error.getMessage() : "El registro relacionado ya no está disponible.");
        return "redirect:/categorias";
    }
}
