package com.petcare.controller;

import com.petcare.model.Categoria;
import com.petcare.model.Servicio;
import com.petcare.service.ICategoriaService;
import com.petcare.service.IServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/servicios")
public class ServicioController {

    private final IServicioService service;
    private final ICategoriaService categoriaService;

    public ServicioController(IServicioService service, ICategoriaService categoriaService) {
        this.service = service;
        this.categoriaService = categoriaService;
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre, @RequestParam Double precio,
                          @RequestParam Long categoriaId, RedirectAttributes redirect) {
        Categoria c = categoriaService.buscar(categoriaId);
        if (nombre.isBlank() || precio <= 0 || c == null || !c.isActivo()) {   // validación
            redirect.addFlashAttribute("error", "Revisa nombre, precio y categoría activa.");
            return "redirect:/create#registrar-servicio";
        }
        Servicio s = new Servicio();
        s.setNombre(nombre.trim());
        s.setPrecio(precio);
        s.setCategoria(c);
        service.guardar(s);
        redirect.addFlashAttribute("mensaje", "Servicio registrado.");
        return "redirect:/create#registrar-servicio";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam Long id, @RequestParam String nombre,
                             @RequestParam Double precio, @RequestParam Long categoriaId) {
        Servicio s = service.buscar(id);
        Categoria c = categoriaService.buscar(categoriaId);
        if (s == null || c == null || !c.isActivo() || nombre.isBlank() || precio <= 0) {
            return "redirect:/read";
        }
        s.setNombre(nombre.trim());
        s.setPrecio(precio);
        s.setCategoria(c);
        service.guardar(s);
        return "redirect:/read";
    }

    @PostMapping("/desactivar")
    public String desactivar(@RequestParam Long id) {
        service.desactivar(id);
        return "redirect:/read";
    }
}