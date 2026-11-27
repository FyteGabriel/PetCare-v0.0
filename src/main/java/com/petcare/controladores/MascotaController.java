package com.petcare.controladores;

import com.petcare.interfaces.MascotaService;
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
@RequestMapping("/mascotas")
public class MascotaController {
    private final MascotaService mascotaService;
    private final ClienteService clientes;

    public MascotaController(MascotaService mascotaService, ClienteService clientes) {
        this.mascotaService = mascotaService;
        this.clientes = clientes;
    }

    @GetMapping
    public String pantalla(@RequestParam(required = false) Long editar, Model model) {
        model.addAttribute("registros", mascotaService.listar());
        if (editar != null) model.addAttribute("registro", mascotaService.buscar(editar));
        model.addAttribute("clientes", clientes.listar());
        return "mascotas";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre, @RequestParam long clienteId,
                          RedirectAttributes redirect) {
        mascotaService.registrar(nombre, clienteId);
        redirect.addFlashAttribute("mensaje", "Mascota registrada.");
        return "redirect:/mascotas";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam long id, @RequestParam String nombre,
                             RedirectAttributes redirect) {
        mascotaService.actualizar(id, nombre);
        redirect.addFlashAttribute("mensaje", "Mascota actualizada.");
        return "redirect:/mascotas";
    }

    @PostMapping("/desactivar")
    public String desactivar(@RequestParam long id, RedirectAttributes redirect) {
        mascotaService.desactivar(id);
        redirect.addFlashAttribute("mensaje", "Mascota desactivada.");
        return "redirect:/mascotas";
    }

    @ExceptionHandler({IllegalArgumentException.class, DataIntegrityViolationException.class})
    public String error(RuntimeException error, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", error instanceof IllegalArgumentException
                ? error.getMessage() : "El registro relacionado ya no está disponible.");
        return "redirect:/mascotas";
    }
}
