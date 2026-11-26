package com.petcare.controladores;

import com.petcare.servicios.ServicioService;
import com.petcare.servicios.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/servicios")
public class ServicioController extends ControladorCatalogo {
    private final ServicioService servicioService;
    private final CategoriaService categorias;

    public ServicioController(ServicioService servicioService, CategoriaService categorias) {
        super("servicios", servicioService);
        this.servicioService = servicioService;
        this.categorias = categorias;
    }

    @Override
    protected void cargarOpciones(Model model) {
        model.addAttribute("categorias", categorias.listar().stream().filter(c -> c.activa()).toList());
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre, @RequestParam BigDecimal precio, @RequestParam long categoriaId,
                          RedirectAttributes redirect) {
        servicioService.registrar(nombre, precio, categoriaId);
        return confirmar(redirect, "Servicio registrado.");
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam long id, @RequestParam String nombre, @RequestParam BigDecimal precio, @RequestParam long categoriaId,
                             RedirectAttributes redirect) {
        servicioService.actualizar(id, nombre, precio, categoriaId);
        return confirmar(redirect, "Servicio actualizado.");
    }

    @PostMapping("/desactivar")
    public String desactivar(@RequestParam long id, RedirectAttributes redirect) {
        servicioService.desactivar(id);
        return confirmar(redirect, "Servicio desactivado.");
    }
}
