package com.petcare.controller;

import com.petcare.model.Servicio;
import com.petcare.service.IServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/servicios")
public class ServicioController {

    @Autowired
    private IServicioService servicioService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("servicios", servicioService.listar());
        return "read";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("servicio", new Servicio());
        return "create";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Servicio servicio) {
        servicioService.guardar(servicio);
        return "redirect:/servicios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("servicio", servicioService.buscarPorId(id));
        return "update";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Servicio servicio) {
        servicioService.guardar(servicio);
        return "redirect:/servicios";
    }

    @GetMapping("/desactivar/{id}")
    public String confirmarDesactivar(@PathVariable Long id, Model model) {
        model.addAttribute("servicio", servicioService.buscarPorId(id));
        return "delete";
    }

    @PostMapping("/desactivar")
    public String desactivar(@RequestParam Long id) {
        servicioService.desactivar(id);
        return "redirect:/servicios";
    }
}
