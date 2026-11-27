package com.petcare.controladores;

import com.petcare.interfaces.ClienteService;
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
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public String pantalla(@RequestParam(required = false) Long editar, Model model) {
        model.addAttribute("registros", clienteService.listar());
        if (editar != null) model.addAttribute("registro", clienteService.buscar(editar));
        return "clientes";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre, @RequestParam(defaultValue = "false") boolean vip,
                          RedirectAttributes redirect) {
        clienteService.registrar(nombre, vip);
        redirect.addFlashAttribute("mensaje", "Cliente registrado.");
        return "redirect:/clientes";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam long id, @RequestParam String nombre, @RequestParam(defaultValue = "false") boolean vip,
                             RedirectAttributes redirect) {
        clienteService.actualizar(id, nombre, vip);
        redirect.addFlashAttribute("mensaje", "Cliente actualizado.");
        return "redirect:/clientes";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam long id, RedirectAttributes redirect) {
        clienteService.eliminar(id);
        redirect.addFlashAttribute("mensaje", "Cliente eliminado.");
        return "redirect:/clientes";
    }

    @ExceptionHandler({IllegalArgumentException.class, DataIntegrityViolationException.class})
    public String error(RuntimeException error, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", error instanceof IllegalArgumentException
                ? error.getMessage() : "El registro relacionado ya no está disponible.");
        return "redirect:/clientes";
    }
}
