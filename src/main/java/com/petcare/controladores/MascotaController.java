package com.petcare.controladores;

import com.petcare.interfaces.ClienteService;
import com.petcare.interfaces.MascotaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/mascotas")
public class MascotaController {
    private final MascotaService mascotas;
    private final ClienteService clientes;

    public MascotaController(MascotaService mascotas, ClienteService clientes) {
        this.mascotas = mascotas;
        this.clientes = clientes;
    }

    @GetMapping
    public String pantalla(@RequestParam(required = false) Long editar, Model model) {
        model.addAttribute("registros", mascotas.listar());
        model.addAttribute("clientes", clientes.listar());
        if (editar != null) model.addAttribute("registro", mascotas.buscar(editar));
        return "mascotas";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre, @RequestParam long clienteId, RedirectAttributes redirect) {
        mascotas.registrar(nombre, clienteId);
        redirect.addFlashAttribute("mensaje", "Mascota registrada.");
        return "redirect:/mascotas";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam long id, @RequestParam String nombre, RedirectAttributes redirect) {
        mascotas.actualizar(id, nombre);
        redirect.addFlashAttribute("mensaje", "Mascota actualizada.");
        return "redirect:/mascotas";
    }

    @PostMapping("/desactivar")
    public String desactivar(@RequestParam long id, RedirectAttributes redirect) {
        mascotas.desactivar(id);
        redirect.addFlashAttribute("mensaje", "Mascota desactivada.");
        return "redirect:/mascotas";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String error(IllegalArgumentException e, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", e.getMessage());
        return "redirect:/mascotas";
    }
}
