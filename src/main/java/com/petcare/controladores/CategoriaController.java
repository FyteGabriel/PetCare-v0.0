package com.petcare.controladores;

import com.petcare.servicios.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categorias")
public class CategoriaController extends ControladorCatalogo {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        super("categorias", categoriaService);
        this.categoriaService = categoriaService;
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre,
                          RedirectAttributes redirect) {
        categoriaService.registrar(nombre);
        return confirmar(redirect, "Categoría registrada.");
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam long id, @RequestParam String nombre,
                             RedirectAttributes redirect) {
        categoriaService.actualizar(id, nombre);
        return confirmar(redirect, "Categoría actualizada.");
    }

    @PostMapping({"/desactivar", "/eliminar"})
    public String eliminar(@RequestParam long id, RedirectAttributes redirect) {
        categoriaService.eliminar(id);
        return confirmar(redirect, "Categoría desactivada.");
    }
}
