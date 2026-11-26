package com.petcare.controladores;

import com.petcare.interfaces.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService clientes;

    public ClienteController(ClienteService clientes) { this.clientes = clientes; }

    @GetMapping
    public String pantalla(@RequestParam(required = false) Long editar, Model model) {
        model.addAttribute("registros", clientes.listar());
        if (editar != null) model.addAttribute("registro", clientes.buscar(editar));
        return "clientes";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre, @RequestParam(defaultValue = "false") boolean vip,
                          RedirectAttributes redirect) {
        clientes.registrar(nombre, vip);
        redirect.addFlashAttribute("mensaje", "Cliente registrado.");
        return "redirect:/clientes";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam long id, @RequestParam String nombre,
                             @RequestParam(defaultValue = "false") boolean vip, RedirectAttributes redirect) {
        clientes.actualizar(id, nombre, vip);
        redirect.addFlashAttribute("mensaje", "Cliente actualizado.");
        return "redirect:/clientes";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam long id, RedirectAttributes redirect) {
        clientes.eliminar(id);
        redirect.addFlashAttribute("mensaje", "Cliente eliminado.");
        return "redirect:/clientes";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String error(IllegalArgumentException e, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", e.getMessage());
        return "redirect:/clientes";
    }
}
